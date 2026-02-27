package com.minecraft2d;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia o inventário do jogador
 * Modo criativo com todos os blocos disponíveis
 */
public class Inventory {
    private boolean open = false;
    private int selectedSlot = 0;
    private List<Block> hotbar;
    private List<Block> allBlocks;
    
    /**
     * Construtor do inventário
     */
    public Inventory() {
        hotbar = new ArrayList<>();
        allBlocks = new ArrayList<>();
        
        // Adiciona blocos comuns à hotbar
        hotbar.add(Block.GRASS);
        hotbar.add(Block.DIRT);
        hotbar.add(Block.STONE);
        hotbar.add(Block.COBBLESTONE);
        hotbar.add(Block.WOOD);
        hotbar.add(Block.PLANKS);
        hotbar.add(Block.SAND);
        hotbar.add(Block.GRAVEL);
        hotbar.add(Block.GLASS);
        
        // Adiciona todos os blocos disponíveis
        for (Block block : Block.values()) {
            if (block != Block.AIR && block != Block.BEDROCK) {
                allBlocks.add(block);
            }
        }
    }
    
    /**
     * Abre/fecha o inventário
     */
    public void toggle() {
        open = !open;
    }
    
    /**
     * Verifica se o inventário está aberto
     */
    public boolean isOpen() {
        return open;
    }
    
    /**
     * Retorna o bloco selecionado na hotbar
     */
    public Block getSelectedBlock() {
        if (selectedSlot >= 0 && selectedSlot < hotbar.size()) {
            return hotbar.get(selectedSlot);
        }
        return Block.GRASS;
    }
    
    /**
     * Seleciona um slot da hotbar (1-9)
     */
    public void selectSlot(int slot) {
        if (slot >= 1 && slot <= 9) {
            selectedSlot = slot - 1;
            if (selectedSlot >= hotbar.size()) {
                selectedSlot = hotbar.size() - 1;
            }
        }
    }
    
    public List<Block> getHotbar() {
        return hotbar;
    }
    
    public List<Block> getAllBlocks() {
        return allBlocks;
    }
    
    public int getSelectedSlot() {
        return selectedSlot;
    }
}

