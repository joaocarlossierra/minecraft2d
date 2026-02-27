package com.minecraft2d;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/**
 * Gerencia carregamento e armazenamento de texturas
 */
public class TextureManager {
    private static TextureManager instance;
    private Map<String, Integer> textures;
    private static final int TEXTURE_SIZE = 16; // 16x16 pixels como no Minecraft
    
    /**
     * Construtor privado (Singleton)
     */
    private TextureManager() {
        textures = new HashMap<>();
    }
    
    /**
     * Retorna a instância única do TextureManager
     */
    public static TextureManager getInstance() {
        if (instance == null) {
            instance = new TextureManager();
        }
        return instance;
    }
    
    /**
     * Inicializa o gerenciador de texturas
     */
    public void init() {
        // Gera texturas procedurais para todos os blocos
        for (Block block : Block.values()) {
            if (block != Block.AIR) {
                int textureId = generateTexture(block);
                textures.put(block.getTextureName(), textureId);
            }
        }
    }
    
    /**
     * Gera uma textura procedural para um bloco
     */
    private int generateTexture(Block block) {
        BufferedImage image = new BufferedImage(TEXTURE_SIZE, TEXTURE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        
        Color color = getBlockColor(block);
        
        // Preenche com cor base
        g.setColor(color);
        g.fillRect(0, 0, TEXTURE_SIZE, TEXTURE_SIZE);
        
        // Adiciona detalhes baseado no tipo de bloco
        addBlockDetails(g, block, color);
        
        g.dispose();
        
        // Converte para ByteBuffer e cria textura OpenGL
        return createGLTexture(image);
    }
    
    /**
     * Retorna a cor base do bloco
     */
    private Color getBlockColor(Block block) {
        switch (block) {
            case GRASS:
                return new Color(124, 189, 107); // Verde grama
            case DIRT:
                return new Color(134, 96, 67); // Marrom terra
            case STONE:
                return new Color(125, 125, 125); // Cinza pedra
            case COBBLESTONE:
                return new Color(128, 128, 128); // Cinza pedregulho
            case WOOD:
                return new Color(157, 128, 79); // Marrom madeira
            case PLANKS:
                return new Color(210, 180, 140); // Bege tábuas
            case SAND:
                return new Color(237, 219, 171); // Amarelo areia
            case GRAVEL:
                return new Color(136, 126, 125); // Cinza cascalho
            case BEDROCK:
                return new Color(20, 20, 20); // Preto bedrock
            case WATER:
                return new Color(64, 108, 142); // Azul água
            case LAVA:
                return new Color(207, 83, 52); // Laranja lava
            case GLASS:
                return new Color(208, 214, 220); // Azul claro vidro
            case COAL_ORE:
                return new Color(64, 64, 64); // Preto carvão
            case IRON_ORE:
                return new Color(216, 175, 147); // Bege ferro
            case GOLD_ORE:
                return new Color(249, 198, 40); // Amarelo ouro
            case DIAMOND_ORE:
                return new Color(129, 140, 143); // Azul acinzentado diamante
            default:
                return Color.WHITE;
        }
    }
    
    /**
     * Adiciona detalhes à textura do bloco
     */
    private void addBlockDetails(Graphics2D g, Block block, Color baseColor) {
        switch (block) {
            case GRASS:
                // Adiciona pontos verdes mais escuros
                g.setColor(baseColor.darker());
                for (int i = 0; i < 5; i++) {
                    int x = (int)(Math.random() * TEXTURE_SIZE);
                    int y = (int)(Math.random() * TEXTURE_SIZE);
                    g.fillRect(x, y, 2, 2);
                }
                break;
            case COBBLESTONE:
                // Adiciona linhas de pedra
                g.setColor(baseColor.darker());
                for (int i = 0; i < 3; i++) {
                    int x1 = (int)(Math.random() * TEXTURE_SIZE);
                    int y1 = (int)(Math.random() * TEXTURE_SIZE);
                    int x2 = x1 + (int)(Math.random() * 4) - 2;
                    int y2 = y1 + (int)(Math.random() * 4) - 2;
                    g.drawLine(x1, y1, x2, y2);
                }
                break;
            case WOOD:
                // Adiciona anéis de madeira
                g.setColor(baseColor.darker());
                for (int y = 2; y < TEXTURE_SIZE - 2; y += 4) {
                    g.drawLine(2, y, TEXTURE_SIZE - 2, y);
                }
                break;
            case PLANKS:
                // Adiciona linhas de tábuas
                g.setColor(baseColor.darker());
                for (int y = 0; y < TEXTURE_SIZE; y += 2) {
                    g.drawLine(0, y, TEXTURE_SIZE, y);
                }
                break;
            case STONE:
                // Adiciona pontos aleatórios
                g.setColor(baseColor.brighter());
                for (int i = 0; i < 8; i++) {
                    int x = (int)(Math.random() * TEXTURE_SIZE);
                    int y = (int)(Math.random() * TEXTURE_SIZE);
                    g.fillRect(x, y, 1, 1);
                }
                break;
        }
    }
    
    /**
     * Cria uma textura OpenGL a partir de uma BufferedImage
     */
    private int createGLTexture(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        
        int[] pixels = new int[width * height];
        image.getRGB(0, 0, width, height, pixels, 0, width);
        
        ByteBuffer buffer = BufferUtils.createByteBuffer(width * height * 4);
        
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = pixels[y * width + x];
                buffer.put((byte) ((pixel >> 16) & 0xFF)); // R
                buffer.put((byte) ((pixel >> 8) & 0xFF));  // G
                buffer.put((byte) (pixel & 0xFF));         // B
                buffer.put((byte) ((pixel >> 24) & 0xFF)); // A
            }
        }
        
        buffer.flip();
        
        int textureId = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
        
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, width, height, 0, 
                          GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
        
        return textureId;
    }
    
    /**
     * Retorna o ID da textura OpenGL para um bloco
     */
    public int getTexture(Block block) {
        if (block == Block.AIR) {
            return 0;
        }
        return textures.getOrDefault(block.getTextureName(), 0);
    }
}

