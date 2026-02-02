package org.example;

import com.jogamp.opengl.GL2;

public class Player extends Square {
    public Player(float x, float y) {
        super(x, y, 0, 0.1f, 0.05f, 0, 1, 0); // vert
    }

    public void move(float dx) {
        x += dx;
        if (x < -1f) x = -1f;
        if (x > 1f) x = 1f;
    }

    @Override
    public void displayNormalized(GL2 gl) {
        super.displayNormalized(gl);
    }
}
