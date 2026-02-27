package com.minecraft2d;

/**
 * Enumeração dos tipos de blocos disponíveis
 * Baseado na versão Beta 1.7.3 do Minecraft
 */
public enum Block {
    AIR(0, "air", false, false),
    GRASS(1, "grass", true, true),
    DIRT(2, "dirt", true, true),
    STONE(3, "stone", true, true),
    COBBLESTONE(4, "cobblestone", true, true),
    WOOD(5, "wood", true, true),
    PLANKS(6, "planks", true, true),
    SAND(7, "sand", true, true),
    GRAVEL(8, "gravel", true, true),
    BEDROCK(9, "bedrock", true, true),
    WATER(10, "water", false, true),
    LAVA(11, "lava", false, true),
    GLASS(12, "glass", true, true),
    COAL_ORE(13, "coal_ore", true, true),
    IRON_ORE(14, "iron_ore", true, true),
    GOLD_ORE(15, "gold_ore", true, true),
    DIAMOND_ORE(16, "diamond_ore", true, true);
    
    private final int id;
    private final String textureName;
    private final boolean solid;
    private final boolean breakable;
    
    /**
     * Construtor do bloco
     * 
     * @param id ID único do bloco
     * @param textureName Nome da textura (nome do arquivo)
     * @param solid Se o bloco é sólido (colisão)
     * @param breakable Se o bloco pode ser quebrado
     */
    Block(int id, String textureName, boolean solid, boolean breakable) {
        this.id = id;
        this.textureName = textureName;
        this.solid = solid;
        this.breakable = breakable;
    }
    
    public int getId() {
        return id;
    }
    
    public String getTextureName() {
        return textureName;
    }
    
    public boolean isSolid() {
        return solid;
    }
    
    public boolean isBreakable() {
        return breakable;
    }
    
    /**
     * Retorna o bloco pelo ID
     */
    public static Block getById(int id) {
        for (Block block : values()) {
            if (block.id == id) {
                return block;
            }
        }
        return AIR;
    }
}

