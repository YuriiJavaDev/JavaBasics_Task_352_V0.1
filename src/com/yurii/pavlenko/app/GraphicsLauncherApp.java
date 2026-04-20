package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.elements.Sketch;

/**
 * Demonstrates the lifecycle of a graphics element through multiple interfaces.
 */
public class GraphicsLauncherApp {

    public static void main(String[] args) {
        // Direct instantiation of a multi-contract object
        Sketch sketch = new Sketch();

        // Sequential demonstration of different capabilities
        sketch.draw();
        sketch.erase();
    }
}