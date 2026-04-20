package com.yurii.pavlenko.graphics.elements;

import com.yurii.pavlenko.graphics.contracts.Drawable;
import com.yurii.pavlenko.graphics.contracts.Erasable;

/**
 * A universal graphics element that can be both drawn and erased.
 */
public class Sketch implements Drawable, Erasable {

    @Override
    public void draw() {
        System.out.println("Drawing created.");
    }

    @Override
    public void erase() {
        System.out.println("Drawing erased.");
    }
}