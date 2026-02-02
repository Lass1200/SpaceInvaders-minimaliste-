package org.example;

import java.util.ArrayList;
import java.util.Iterator;

public class Game {
    public Player player;
    public ArrayList<Enemy> enemies;
    public ArrayList<Bullet> bullets;

    private boolean moveRight = true;        // direction initiale
    private float enemySpeed = 0.01f;        // vitesse horizontale
    private float enemyStepDown = 0.05f;     // descente quand un bord est atteint
    private float enemySpacingX = 0.2f;
    private float enemySpacingY = 0.1f;

    public boolean gameOver = false;
    public boolean victory = false;

    public Game() {
        player = new Player(0, -0.9f);
        bullets = new ArrayList<>();
        enemies = new ArrayList<>();

        // Plusieurs lignes d'ennemis
        for (int row = 0; row < 3; row++) {
            for (int col = -2; col <= 2; col++) {
                enemies.add(new Enemy(col * enemySpacingX, 0.8f - row * enemySpacingY));
            }
        }
    }

    public void update() {
        if (gameOver || victory) return;

        // Déplacement des bullets et collisions
        Iterator<Bullet> bulletIt = bullets.iterator();
        while (bulletIt.hasNext()) {
            Bullet b = bulletIt.next();
            b.move(0.02f);
            if (b.y > 1f) {
                bulletIt.remove();
                continue;
            }

            Iterator<Enemy> enemyIt = enemies.iterator();
            while (enemyIt.hasNext()) {
                Enemy e = enemyIt.next();
                if (Math.abs(b.x - e.x) < 0.05f && Math.abs(b.y - e.y) < 0.05f) {
                    bulletIt.remove();
                    enemyIt.remove();
                    break;
                }
            }
        }

        // Déplacement des ennemis
        boolean needToReverse = false;
        for (Enemy e : enemies) {
            if (moveRight && e.x + enemySpeed > 1f) needToReverse = true;
            if (!moveRight && e.x - enemySpeed < -1f) needToReverse = true;
        }

        for (Enemy e : enemies) {
            e.x += moveRight ? enemySpeed : -enemySpeed;
            if (needToReverse) e.y -= enemyStepDown;
            if (e.y <= player.y + 0.05f) gameOver = true; // ennemi trop bas
        }

        if (needToReverse) moveRight = !moveRight;

        // Victoire si plus d'ennemis
        if (enemies.isEmpty()) victory = true;
    }

    // Tir du joueur
    public void playerShoot() {
        bullets.add(new Bullet(player.x, player.y + 0.05f));
    }
}
