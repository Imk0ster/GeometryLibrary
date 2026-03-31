package com.practice.geometry.utils;

import com.practice.geometry.shapes.Shape;

public class ShapeComparator {

    public static boolean areEqualArea(Shape shape1, Shape shape2) {
        return Math.abs(shape1.getArea() - shape2.getArea()) < 0.01;
    }

    public static Shape getLargerByArea(Shape shape1, Shape shape2) {
        return shape1.getArea() > shape2.getArea() ? shape1 : shape2;
    }

    public static Shape getSmallerByArea(Shape shape1, Shape shape2) {
        return shape1.getArea() < shape2.getArea() ? shape1 : shape2;
    }

    public static boolean areEqualPerimeter(Shape shape1, Shape shape2) {
        return Math.abs(shape1.getPerimeter() - shape2.getPerimeter()) < 0.01;
    }

    public static Shape getLargerByPerimeter(Shape shape1, Shape shape2) {
        return shape1.getPerimeter() > shape2.getPerimeter() ? shape1 : shape2;
    }

    public static Shape getSmallerByPerimeter(Shape shape1, Shape shape2) {
        return shape1.getPerimeter() < shape2.getPerimeter() ? shape1 : shape2;
    }
}