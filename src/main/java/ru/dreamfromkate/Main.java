package ru.dreamfromkate;

import ru.dreamfromkate.interfase.Shape;
import ru.dreamfromkate.shape.*;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 7);
        Shape triangle = new Triangle(3, 4, 5);

        printShapeInfo(circle);
        printShapeInfo(rectangle);
        printShapeInfo(triangle);
    }

    private static void printShapeInfo(Shape shape) {
        System.out.println("Фигура: " + shape.getClass().getSimpleName());
        System.out.printf("Площадь: %.2f%n", shape.getArea());
        System.out.printf("Периметр: %.2f%n%n", shape.getPerimeter());
    }
}