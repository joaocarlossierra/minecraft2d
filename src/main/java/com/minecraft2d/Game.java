package com.minecraft2d;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

import java.nio.IntBuffer;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryStack.stackPush;
import static org.lwjgl.system.MemoryUtil.NULL;

/**
 * Classe principal do jogo
 * Gerencia o loop principal, renderização e atualização
 */
public class Game {
    private static final int WINDOW_WIDTH = 1280;
    private static final int WINDOW_HEIGHT = 720;
    private static final String WINDOW_TITLE = "Minecraft 2D - Beta 1.7.3";
    
    private long window;
    private World world;
    private Player player;
    private Renderer renderer;
    private InputHandler inputHandler;
    private Inventory inventory;
    private DebugScreen debugScreen;
    private boolean showDebug = false;
    
    private double lastTime = 0;
    private int fps = 0;
    private int frameCount = 0;
    
    /**
     * Inicia o jogo
     */
    public void start() {
        init();
        loop();
        cleanup();
    }
    
    /**
     * Inicializa GLFW, OpenGL e componentes do jogo
     */
    private void init() {
        GLFWErrorCallback.createPrint(System.err).set();
        
        if (!glfwInit()) {
            throw new IllegalStateException("Não foi possível inicializar GLFW");
        }
        
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        
        window = glfwCreateWindow(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_TITLE, NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Falha ao criar a janela GLFW");
        }
        
        try (MemoryStack stack = stackPush()) {
            IntBuffer pWidth = stack.mallocInt(1);
            IntBuffer pHeight = stack.mallocInt(1);
            
            glfwGetWindowSize(window, pWidth, pHeight);
            
            var vidmode = glfwGetVideoMode(glfwGetPrimaryMonitor());
            glfwSetWindowPos(
                window,
                (vidmode.width() - pWidth.get(0)) / 2,
                (vidmode.height() - pHeight.get(0)) / 2
            );
        }
        
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1); // VSync
        glfwShowWindow(window);
        
        GL.createCapabilities();
        
        // Configurações OpenGL
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
        glClearColor(0.5f, 0.8f, 1.0f, 1.0f); // Cor do céu
        
        // Inicializa componentes
        TextureManager.getInstance().init();
        world = new World();
        // Posiciona o jogador acima do chão
        // GROUND_LEVEL = 64 blocos = 64 * 16 = 1024 pixels
        // Jogador tem 32 pixels de altura, então começa em 1024 - 32 - 16 = 976 (um pouco acima)
        player = new Player(100, 64 * 16 - 48);
        renderer = new Renderer();
        inputHandler = new InputHandler(window, this);
        inventory = new Inventory();
        debugScreen = new DebugScreen();
        
        // Configura callbacks
        glfwSetKeyCallback(window, (window, key, scancode, action, mods) -> 
            inputHandler.invoke(window, key, scancode, action, mods));
        glfwSetMouseButtonCallback(window, (window, button, action, mods) -> 
            inputHandler.invoke(window, button, action, mods));
        glfwSetCursorPosCallback(window, (window, xpos, ypos) -> 
            inputHandler.invoke(window, xpos, ypos));
    }
    
    /**
     * Loop principal do jogo
     */
    private void loop() {
        lastTime = glfwGetTime();
        
        while (!glfwWindowShouldClose(window)) {
            double currentTime = glfwGetTime();
            double deltaTime = currentTime - lastTime;
            lastTime = currentTime;
            
            // Calcula FPS
            frameCount++;
            if (currentTime - (int)currentTime < deltaTime) {
                fps = frameCount;
                frameCount = 0;
            }
            
            update(deltaTime);
            render();
            
            glfwSwapBuffers(window);
            glfwPollEvents();
        }
    }
    
    /**
     * Atualiza a lógica do jogo
     */
    private void update(double deltaTime) {
        inputHandler.update();
        player.update(deltaTime, world);
        world.update(deltaTime);
    }
    
    /**
     * Renderiza o jogo
     */
    private void render() {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
        
        // Configura viewport e projeção
        int[] width = new int[1];
        int[] height = new int[1];
        glfwGetWindowSize(window, width, height);
        
        glViewport(0, 0, width[0], height[0]);
        glMatrixMode(GL_PROJECTION);
        glLoadIdentity();
        glOrtho(0, width[0], height[0], 0, -1, 1);
        glMatrixMode(GL_MODELVIEW);
        glLoadIdentity();
        
        // Renderiza céu com gradiente
        renderer.renderSky(width[0], height[0], player.getY());
        
        // Renderiza mundo
        renderer.renderWorld(world, player, width[0], height[0]);
        
        // Renderiza jogador
        renderer.renderPlayer(player, width[0], height[0]);
        
        // Renderiza inventário se aberto
        if (inventory.isOpen()) {
            renderer.renderInventory(inventory, width[0], height[0]);
        }
        
        // Renderiza debug screen se F3 pressionado
        if (showDebug) {
            debugScreen.update(player, world, fps);
            renderer.renderDebugScreen(debugScreen, width[0], height[0]);
        }
        
        // Renderiza hotbar
        renderer.renderHotbar(inventory, width[0], height[0]);
    }
    
    /**
     * Limpa recursos
     */
    private void cleanup() {
        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);
        glfwTerminate();
        glfwSetErrorCallback(null).free();
    }
    
    // Getters e setters
    public Player getPlayer() {
        return player;
    }
    
    public World getWorld() {
        return world;
    }
    
    public Inventory getInventory() {
        return inventory;
    }
    
    public void toggleDebug() {
        showDebug = !showDebug;
    }
    
    public boolean isDebugShown() {
        return showDebug;
    }
    
    public long getWindow() {
        return window;
    }
}

