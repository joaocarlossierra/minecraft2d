package com.minecraft2d;

/**
 * Representa o jogador no jogo
 * Gerencia posição, movimento e física
 */
public class Player {
    private static final float WALK_SPEED = 100.0f;
    private static final float JUMP_FORCE = 250.0f;
    private static final float GRAVITY = 500.0f;
    private static final float PLAYER_WIDTH = 16.0f;
    private static final float PLAYER_HEIGHT = 32.0f;
    
    private float x;
    private float y;
    private float velocityX;
    private float velocityY;
    private boolean onGround;
    private boolean facingRight = true;
    private boolean isMoving = false;
    
    /**
     * Construtor do jogador
     * 
     * @param startX Posição X inicial
     * @param startY Posição Y inicial
     */
    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.velocityX = 0;
        this.velocityY = 0;
        this.onGround = false;
    }
    
    /**
     * Atualiza o jogador
     * 
     * @param deltaTime Tempo desde o último frame
     * @param world Mundo do jogo
     */
    public void update(double deltaTime, World world) {
        // Aplica gravidade
        if (!onGround) {
            velocityY += GRAVITY * (float)deltaTime;
        }
        
        // Atualiza posição
        float newX = x + velocityX * (float)deltaTime;
        float newY = y + velocityY * (float)deltaTime;
        
        // Verifica colisões horizontais
        if (checkCollision(newX, y, world)) {
            velocityX = 0;
        } else {
            x = newX;
        }
        
        // Verifica colisões verticais
        if (checkCollision(x, newY, world)) {
            if (velocityY > 0) {
                onGround = true;
            }
            velocityY = 0;
        } else {
            y = newY;
            onGround = false;
        }
        
        // Aplica fricção apenas se não estiver se movendo
        if (!isMoving) {
            velocityX *= 0.8f;
        }
        isMoving = false; // Reset flag para próximo frame
    }
    
    /**
     * Verifica colisão com blocos
     */
    private boolean checkCollision(float px, float py, World world) {
        int blockX1 = (int)(px / 16);
        int blockY1 = (int)(py / 16);
        int blockX2 = (int)((px + PLAYER_WIDTH) / 16);
        int blockY2 = (int)((py + PLAYER_HEIGHT) / 16);
        
        for (int bx = blockX1; bx <= blockX2; bx++) {
            for (int by = blockY1; by <= blockY2; by++) {
                Block block = world.getBlock(bx, by);
                if (block != null && block.isSolid()) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Move o jogador para a esquerda
     */
    public void moveLeft() {
        velocityX = -WALK_SPEED;
        facingRight = false;
        isMoving = true;
    }
    
    /**
     * Move o jogador para a direita
     */
    public void moveRight() {
        velocityX = WALK_SPEED;
        facingRight = true;
        isMoving = true;
    }
    
    /**
     * Faz o jogador pular
     */
    public void jump() {
        if (onGround) {
            velocityY = -JUMP_FORCE;
            onGround = false;
        }
    }
    
    // Getters e setters
    public float getX() {
        return x;
    }
    
    public float getY() {
        return y;
    }
    
    public void setX(float x) {
        this.x = x;
    }
    
    public void setY(float y) {
        this.y = y;
    }
    
    public boolean isFacingRight() {
        return facingRight;
    }
    
    public float getWidth() {
        return PLAYER_WIDTH;
    }
    
    public float getHeight() {
        return PLAYER_HEIGHT;
    }
}

