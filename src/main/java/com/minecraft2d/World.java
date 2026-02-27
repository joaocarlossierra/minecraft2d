package com.minecraft2d;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Gerencia o mundo do jogo
 * Armazena e gerencia os blocos
 */
public class World {
    private static final int WORLD_WIDTH = 1000;
    private static final int WORLD_HEIGHT = 256;
    private static final int GROUND_LEVEL = 64;
    
    private Map<String, Block> blocks;
    private Random random;
    
    /**
     * Construtor do mundo
     * Gera o terreno inicial
     */
    public World() {
        blocks = new HashMap<>();
        random = new Random(12345); // Seed fixa para terreno consistente
        
        generateTerrain();
    }
    
    /**
     * Gera o terreno inicial
     */
    private void generateTerrain() {
        // Gera terreno básico
        for (int x = 0; x < WORLD_WIDTH; x++) {
            int height = GROUND_LEVEL + (int)(Math.sin(x * 0.1) * 5) + random.nextInt(3) - 1;
            
            for (int y = 0; y < WORLD_HEIGHT; y++) {
                if (y == 0) {
                    setBlock(x, y, Block.BEDROCK);
                } else if (y < height - 3) {
                    setBlock(x, y, Block.STONE);
                } else if (y < height - 1) {
                    setBlock(x, y, Block.DIRT);
                } else if (y < height) {
                    setBlock(x, y, Block.GRASS);
                } else if (y < 60) {
                    setBlock(x, y, Block.WATER);
                }
            }
        }
        
        // Adiciona algumas árvores
        for (int i = 0; i < 50; i++) {
            int x = random.nextInt(WORLD_WIDTH);
            int y = getTopBlockY(x);
            if (y > 0 && getBlock(x, y) == Block.GRASS) {
                generateTree(x, y + 1);
            }
        }
        
        // Adiciona minérios
        generateOres();
    }
    
    /**
     * Gera uma árvore na posição especificada
     */
    private void generateTree(int x, int y) {
        // Tronco
        for (int i = 0; i < 4; i++) {
            if (y + i < WORLD_HEIGHT) {
                setBlock(x, y + i, Block.WOOD);
            }
        }
        
        // Folhas
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = 3; dy <= 5; dy++) {
                if (x + dx >= 0 && x + dx < WORLD_WIDTH && y + dy < WORLD_HEIGHT) {
                    if (random.nextFloat() > 0.3f) {
                        setBlock(x + dx, y + dy, Block.GRASS); // Usando grass como folha temporariamente
                    }
                }
            }
        }
    }
    
    /**
     * Gera minérios no mundo
     */
    private void generateOres() {
        for (int i = 0; i < 200; i++) {
            int x = random.nextInt(WORLD_WIDTH);
            int y = random.nextInt(GROUND_LEVEL - 10) + 5;
            
            Block ore = Block.STONE;
            float rand = random.nextFloat();
            if (rand < 0.01f) {
                ore = Block.DIAMOND_ORE;
            } else if (rand < 0.03f) {
                ore = Block.GOLD_ORE;
            } else if (rand < 0.08f) {
                ore = Block.IRON_ORE;
            } else if (rand < 0.2f) {
                ore = Block.COAL_ORE;
            }
            
            setBlock(x, y, ore);
        }
    }
    
    /**
     * Retorna a coordenada Y do bloco mais alto na coluna X
     */
    private int getTopBlockY(int x) {
        for (int y = WORLD_HEIGHT - 1; y >= 0; y--) {
            if (getBlock(x, y) != Block.AIR && getBlock(x, y) != Block.WATER) {
                return y;
            }
        }
        return 0;
    }
    
    /**
     * Define um bloco na posição especificada
     */
    public void setBlock(int x, int y, Block block) {
        if (x >= 0 && x < WORLD_WIDTH && y >= 0 && y < WORLD_HEIGHT) {
            blocks.put(x + "," + y, block);
        }
    }
    
    /**
     * Retorna o bloco na posição especificada
     */
    public Block getBlock(int x, int y) {
        if (x < 0 || x >= WORLD_WIDTH || y < 0 || y >= WORLD_HEIGHT) {
            return Block.AIR;
        }
        return blocks.getOrDefault(x + "," + y, Block.AIR);
    }
    
    /**
     * Remove um bloco (coloca ar)
     */
    public void removeBlock(int x, int y) {
        setBlock(x, y, Block.AIR);
    }
    
    /**
     * Atualiza o mundo
     */
    public void update(double deltaTime) {
        // Lógica de atualização do mundo (água, lava, etc.)
    }
    
    public int getWidth() {
        return WORLD_WIDTH;
    }
    
    public int getHeight() {
        return WORLD_HEIGHT;
    }
}

