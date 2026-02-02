package org.example;

import com.jogamp.opengl.GL2;

public abstract class GraphicalObjects {
    protected float x, y, z;
    protected float angleX, angleY, angleZ;
    protected float scale;

    public GraphicalObjects(float x, float y, float z,
                           float angleX, float angleY, float angleZ,
                           float scale) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.angleX = angleX;
        this.angleY = angleY;
        this.angleZ = angleZ;
        this.scale = scale;
    }

    public abstract void displayNormalized(GL2 gl);
}
