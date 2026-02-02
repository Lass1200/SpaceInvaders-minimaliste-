package org.example;

import com.jogamp.opengl.*;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.FPSAnimator;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MainGL implements GLEventListener {
    private Game game;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Space Invaders");
        GLProfile profile = GLProfile.get(GLProfile.GL2);
        GLCapabilities caps = new GLCapabilities(profile);
        GLCanvas canvas = new GLCanvas(caps);

        MainGL mainGL = new MainGL();
        canvas.addGLEventListener(mainGL);

        frame.add(canvas);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        canvas.requestFocus();

        canvas.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) mainGL.game.player.move(-0.05f);
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) mainGL.game.player.move(0.05f);
                if (e.getKeyCode() == KeyEvent.VK_SPACE)
                    mainGL.game.bullets.add(new Bullet(mainGL.game.player.x, mainGL.game.player.y + 0.05f));
            }
        });

        FPSAnimator animator = new FPSAnimator(canvas, 60);
        animator.start();
    }

    @Override
    public void init(GLAutoDrawable drawable) {
        game = new Game();
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT);

        // Mise à jour de la logique du jeu
        game.update();

        // Affichage
        game.player.displayNormalized(gl);

        for (Enemy e : game.enemies) e.displayNormalized(gl);

        for (Bullet b : game.bullets) b.displayNormalized(gl);
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {}
    @Override
    public void dispose(GLAutoDrawable drawable) {}
}
