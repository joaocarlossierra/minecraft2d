package com.minecraft2d;

import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.List;

import static org.lwjgl.opengl.GL11.*;

/**
 * Gerencia toda a renderização do jogo
 */
public class Renderer {
    private TextureManager textureManager;
    
    /**
     * Construtor do renderer
     */
    public Renderer() {
        textureManager = TextureManager.getInstance();
    }
    
    /**
     * Renderiza o céu com gradiente
     */
    public void renderSky(int width, int height, float playerY) {
        glDisable(GL_TEXTURE_2D);
        glBegin(GL_QUADS);
        
        // Céu superior (azul mais escuro)
        glColor3f(0.4f, 0.6f, 1.0f);
        glVertex2f(0, 0);
        glVertex2f(width, 0);
        
        // Céu no horizonte (azul mais claro)
        glColor3f(0.7f, 0.9f, 1.0f);
        glVertex2f(width, height / 2);
        glVertex2f(0, height / 2);
        
        glEnd();
        glEnable(GL_TEXTURE_2D);
    }
    
    /**
     * Renderiza o mundo
     */
    public void renderWorld(World world, Player player, int windowWidth, int windowHeight) {
        float cameraX = player.getX() - windowWidth / 2.0f;
        float cameraY = player.getY() - windowHeight / 2.0f;
        
        // Calcula quais blocos estão visíveis
        int startX = Math.max(0, (int)(cameraX / 16) - 1);
        int endX = Math.min(world.getWidth(), (int)((cameraX + windowWidth) / 16) + 1);
        int startY = Math.max(0, (int)(cameraY / 16) - 1);
        int endY = Math.min(world.getHeight(), (int)((cameraY + windowHeight) / 16) + 1);
        
        glEnable(GL_TEXTURE_2D);
        
        for (int x = startX; x < endX; x++) {
            for (int y = startY; y < endY; y++) {
                Block block = world.getBlock(x, y);
                if (block != null && block != Block.AIR) {
                    renderBlock(x, y, block, cameraX, cameraY);
                }
            }
        }
    }
    
    /**
     * Renderiza um bloco individual
     */
    private void renderBlock(int blockX, int blockY, Block block, float cameraX, float cameraY) {
        int textureId = textureManager.getTexture(block);
        if (textureId == 0) {
            return;
        }
        
        glBindTexture(GL_TEXTURE_2D, textureId);
        
        float x = blockX * 16.0f - cameraX;
        float y = blockY * 16.0f - cameraY;
        
        glBegin(GL_QUADS);
        glColor3f(1.0f, 1.0f, 1.0f);
        
        glTexCoord2f(0, 0);
        glVertex2f(x, y);
        
        glTexCoord2f(1, 0);
        glVertex2f(x + 16, y);
        
        glTexCoord2f(1, 1);
        glVertex2f(x + 16, y + 16);
        
        glTexCoord2f(0, 1);
        glVertex2f(x, y + 16);
        
        glEnd();
    }
    
    /**
     * Renderiza o jogador
     */
    public void renderPlayer(Player player, int windowWidth, int windowHeight) {
        float cameraX = player.getX() - windowWidth / 2.0f;
        float cameraY = player.getY() - windowHeight / 2.0f;
        
        float x = player.getX() - cameraX;
        float y = player.getY() - cameraY;
        
        glDisable(GL_TEXTURE_2D);
        glBegin(GL_QUADS);
        
        // Cor do jogador (azul como Steve)
        glColor3f(0.2f, 0.4f, 0.8f);
        glVertex2f(x, y);
        glVertex2f(x + player.getWidth(), y);
        glVertex2f(x + player.getWidth(), y + player.getHeight());
        glVertex2f(x, y + player.getHeight());
        
        glEnd();
        glEnable(GL_TEXTURE_2D);
    }
    
    /**
     * Renderiza a hotbar
     */
    public void renderHotbar(Inventory inventory, int windowWidth, int windowHeight) {
        if (inventory.isOpen()) {
            return; // Não mostra hotbar se inventário aberto
        }
        
        List<Block> hotbar = inventory.getHotbar();
        int slotSize = 40;
        int hotbarWidth = hotbar.size() * slotSize + 20;
        int hotbarX = (windowWidth - hotbarWidth) / 2;
        int hotbarY = windowHeight - 60;
        
        // Fundo da hotbar
        glDisable(GL_TEXTURE_2D);
        glBegin(GL_QUADS);
        glColor4f(0.2f, 0.2f, 0.2f, 0.8f);
        glVertex2f(hotbarX, hotbarY);
        glVertex2f(hotbarX + hotbarWidth, hotbarY);
        glVertex2f(hotbarX + hotbarWidth, hotbarY + slotSize + 10);
        glVertex2f(hotbarX, hotbarY + slotSize + 10);
        glEnd();
        
        // Slots
        int selectedSlot = inventory.getSelectedSlot();
        for (int i = 0; i < hotbar.size(); i++) {
            int slotX = hotbarX + 10 + i * slotSize;
            int slotY = hotbarY + 5;
            
            // Destaque do slot selecionado
            if (i == selectedSlot) {
                glBegin(GL_QUADS);
                glColor4f(1.0f, 1.0f, 1.0f, 0.5f);
                glVertex2f(slotX - 2, slotY - 2);
                glVertex2f(slotX + slotSize - 10 + 2, slotY - 2);
                glVertex2f(slotX + slotSize - 10 + 2, slotY + slotSize - 10 + 2);
                glVertex2f(slotX - 2, slotY + slotSize - 10 + 2);
                glEnd();
            }
            
            // Renderiza bloco no slot
            Block block = hotbar.get(i);
            renderBlockInSlot(slotX, slotY, slotSize - 10, block);
        }
        
        glEnable(GL_TEXTURE_2D);
    }
    
    /**
     * Renderiza um bloco dentro de um slot
     */
    private void renderBlockInSlot(float x, float y, float size, Block block) {
        if (block == Block.AIR) {
            return;
        }
        
        int textureId = textureManager.getTexture(block);
        if (textureId == 0) {
            return;
        }
        
        glEnable(GL_TEXTURE_2D);
        glBindTexture(GL_TEXTURE_2D, textureId);
        
        glBegin(GL_QUADS);
        glColor3f(1.0f, 1.0f, 1.0f);
        
        glTexCoord2f(0, 0);
        glVertex2f(x, y);
        
        glTexCoord2f(1, 0);
        glVertex2f(x + size, y);
        
        glTexCoord2f(1, 1);
        glVertex2f(x + size, y + size);
        
        glTexCoord2f(0, 1);
        glVertex2f(x, y + size);
        
        glEnd();
    }
    
    /**
     * Renderiza o inventário
     */
    public void renderInventory(Inventory inventory, int windowWidth, int windowHeight) {
        int invWidth = 400;
        int invHeight = 300;
        int invX = (windowWidth - invWidth) / 2;
        int invY = (windowHeight - invHeight) / 2;
        
        // Fundo do inventário
        glDisable(GL_TEXTURE_2D);
        glBegin(GL_QUADS);
        glColor4f(0.3f, 0.3f, 0.3f, 0.95f);
        glVertex2f(invX, invY);
        glVertex2f(invX + invWidth, invY);
        glVertex2f(invX + invWidth, invY + invHeight);
        glVertex2f(invX, invY + invHeight);
        glEnd();
        
        // Renderiza todos os blocos disponíveis
        List<Block> allBlocks = inventory.getAllBlocks();
        int slotSize = 32;
        int slotsPerRow = 9;
        int startX = invX + 20;
        int startY = invY + 40;
        
        for (int i = 0; i < allBlocks.size(); i++) {
            int row = i / slotsPerRow;
            int col = i % slotsPerRow;
            int slotX = startX + col * (slotSize + 5);
            int slotY = startY + row * (slotSize + 5);
            
            if (slotY + slotSize > invY + invHeight - 20) {
                break; // Não renderiza se sair da tela
            }
            
            renderBlockInSlot(slotX, slotY, slotSize, allBlocks.get(i));
        }
        
        glEnable(GL_TEXTURE_2D);
    }
    
    /**
     * Renderiza a tela de debug
     */
    public void renderDebugScreen(DebugScreen debug, int windowWidth, int windowHeight) {
        // Usa renderização de texto simples (retângulos coloridos representando texto)
        // Em uma implementação completa, usaria uma biblioteca de fontes
        
        glDisable(GL_TEXTURE_2D);
        
        // Fundo semi-transparente
        glBegin(GL_QUADS);
        glColor4f(0.0f, 0.0f, 0.0f, 0.7f);
        glVertex2f(10, 10);
        glVertex2f(250, 10);
        glVertex2f(250, 150);
        glVertex2f(10, 150);
        glEnd();
        
        // Por enquanto, apenas mostra que o debug está ativo
        // Em uma implementação completa, renderizaria o texto real
        glEnable(GL_TEXTURE_2D);
    }
}

