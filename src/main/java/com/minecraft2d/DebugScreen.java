package com.minecraft2d;

/**
 * Gerencia a tela de debug (F3)
 */
public class DebugScreen {
    private String fps = "0";
    private String position = "X: 0.0, Y: 0.0";
    private String blockPos = "Block: 0, 0";
    private String facing = "Facing: Right";
    
    /**
     * Atualiza as informações de debug
     */
    public void update(Player player, World world, int fps) {
        this.fps = "FPS: " + fps;
        this.position = String.format("X: %.2f, Y: %.2f", player.getX(), player.getY());
        
        int blockX = (int)(player.getX() / 16);
        int blockY = (int)(player.getY() / 16);
        this.blockPos = String.format("Block: %d, %d", blockX, blockY);
        
        this.facing = "Facing: " + (player.isFacingRight() ? "Right" : "Left");
    }
    
    public String getFps() {
        return fps;
    }
    
    public String getPosition() {
        return position;
    }
    
    public String getBlockPos() {
        return blockPos;
    }
    
    public String getFacing() {
        return facing;
    }
}

