package org.example;

import com.jogamp.opengl.GL2;

public class Bullet extends Square {
    public Bullet(float x, float y) {
        super(x, y, 0, 0.02f, 0.04f, 1, 1, 0); // jaune
    }

    public void move(float dy) {
        y += dy;
    }

    @Override
    public void displayNormalized(GL2 gl) {
        super.displayNormalized(gl);
    }
}
