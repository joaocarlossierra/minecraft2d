package com.minecraft2d;

import org.lwjgl.glfw.GLFW;

import static org.lwjgl.glfw.GLFW.*;

/**
 * Gerencia entrada do teclado e mouse
 */
public class InputHandler {
    
    private long window;
    private Game game;
    private boolean[] keys = new boolean[1024];
    private boolean[] mouseButtons = new boolean[8];
    private double mouseX, mouseY;
    
    /**
     * Construtor do handler de input
     */
    public InputHandler(long window, Game game) {
        this.window = window;
        this.game = game;
    }
    
    /**
     * Atualiza o input e processa ações
     */
    public void update() {
        Player player = game.getPlayer();
        World world = game.getWorld();
        
        // Movimento
        if (keys[GLFW_KEY_A] || keys[GLFW_KEY_LEFT]) {
            player.moveLeft();
        }
        if (keys[GLFW_KEY_D] || keys[GLFW_KEY_RIGHT]) {
            player.moveRight();
        }
        if (keys[GLFW_KEY_SPACE]) {
            player.jump();
        }
        
        // Inventário
        if (keys[GLFW_KEY_E]) {
            game.getInventory().toggle();
            keys[GLFW_KEY_E] = false; // Evita toggle múltiplo
        }
        
        // Debug screen
        if (keys[GLFW_KEY_F3]) {
            game.toggleDebug();
            keys[GLFW_KEY_F3] = false;
        }
        
        // Seleção de slots (1-9)
        for (int i = 0; i < 9; i++) {
            if (keys[GLFW_KEY_1 + i]) {
                game.getInventory().selectSlot(i + 1);
                keys[GLFW_KEY_1 + i] = false;
            }
        }
    }
    
    public void invoke(long window, int key, int scancode, int action, int mods) {
        if (key >= 0 && key < keys.length) {
            if (action == GLFW_PRESS) {
                keys[key] = true;
            } else if (action == GLFW_RELEASE) {
                keys[key] = false;
            }
        }
        
        if (key == GLFW_KEY_ESCAPE && action == GLFW_PRESS) {
            glfwSetWindowShouldClose(window, true);
        }
    }
    
    public void invoke(long window, int button, int action, int mods) {
        if (button >= 0 && button < mouseButtons.length) {
            mouseButtons[button] = action == GLFW_PRESS;
            
            if (action == GLFW_PRESS) {
                handleMouseClick(button);
            }
        }
    }
    
    /**
     * Processa cliques do mouse
     */
    private void handleMouseClick(int button) {
        if (game.getInventory().isOpen()) {
            // Se inventário aberto, não processa cliques no mundo
            return;
        }
        
        Player player = game.getPlayer();
        World world = game.getWorld();
        
        // Converte coordenadas do mouse para coordenadas do mundo
        int[] width = new int[1];
        int[] height = new int[1];
        glfwGetWindowSize(window, width, height);
        
        float cameraX = player.getX() - width[0] / 2.0f;
        float cameraY = player.getY() - height[0] / 2.0f;
        
        int worldX = (int)((mouseX + cameraX) / 16);
        int worldY = (int)((mouseY + cameraY) / 16);
        
        if (button == GLFW_MOUSE_BUTTON_LEFT) {
            // Quebra bloco
            Block block = world.getBlock(worldX, worldY);
            if (block != null && block.isBreakable() && block != Block.AIR) {
                world.removeBlock(worldX, worldY);
            }
        } else if (button == GLFW_MOUSE_BUTTON_RIGHT) {
            // Coloca bloco
            Block selectedBlock = game.getInventory().getSelectedBlock();
            if (selectedBlock != null && selectedBlock != Block.AIR) {
                Block existingBlock = world.getBlock(worldX, worldY);
                if (existingBlock == Block.AIR) {
                    // Verifica se não está colidindo com o jogador
                    float px = player.getX();
                    float py = player.getY();
                    int blockPixelX = worldX * 16;
                    int blockPixelY = worldY * 16;
                    
                    if (!(px < blockPixelX + 16 && px + player.getWidth() > blockPixelX &&
                          py < blockPixelY + 16 && py + player.getHeight() > blockPixelY)) {
                        world.setBlock(worldX, worldY, selectedBlock);
                    }
                }
            }
        }
    }
    
    public void invoke(long window, double xpos, double ypos) {
        this.mouseX = (float)xpos;
        this.mouseY = (float)ypos;
    }
}

