package org.example;

import com.jogamp.opengl.GL2;

public class Square extends GraphicalObjects {
    private float width, height;
    private float r, g, b;

    public Square(float x, float y, float z,
                  float width, float height,
                  float r, float g, float b) {
        super(x, y, z, 0, 0, 0, 1);
        this.width = width;
        this.height = height;
        this.r = r;
        this.g = g;
        this.b = b;
    }

    @Override
    public void displayNormalized(GL2 gl) {
        gl.glColor3f(r, g, b);
        gl.glBegin(GL2.GL_QUADS);
        gl.glVertex2f(x - width / 2, y - height / 2);
        gl.glVertex2f(x + width / 2, y - height / 2);
        gl.glVertex2f(x + width / 2, y + height / 2);
        gl.glVertex2f(x - width / 2, y + height / 2);
        gl.glEnd();
    }
}
