package org.example;

import com.jogamp.opengl.GL2;

public class Enemy extends Square {
    public Enemy(float x, float y) {
        super(x, y, 0, 0.08f, 0.05f, 1, 0, 0); // rouge
    }

    public void move(float dx) {
        x += dx;
    }

    @Override
    public void displayNormalized(GL2 gl) {
        super.displayNormalized(gl);
    }
}
