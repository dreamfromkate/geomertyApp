package ru.dreamfromkate;

import ru.dreamfromkate.interfase.Shape;
import ru.dreamfromkate.shape.*;
import ru.dreamfromkate.utils.GeometryUtils;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 7);
        Shape triangle = new Triangle(3, 4, 5);

        printShapeInfo(circle);
        printShapeInfo(rectangle);
        printShapeInfo(triangle);

        if (GeometryUtils.compareByArea(circle, rectangle)<0){
            System.out.println("Площадь " + rectangle.getClass().getName() + " больше, чем у " + circle.getClass().getName());
        }else if (GeometryUtils.compareByArea(circle, rectangle)>0){
            System.out.println("Площадь " + circle.getClass().getName() + " больше, чем у " + rectangle.getClass().getName());
        } else if (GeometryUtils.compareByArea(circle, rectangle)==0) {
            System.out.println("Площади " + rectangle.getClass().getName() + " и " + circle.getClass().getName() + " равны");
        }

    }

    private static void printShapeInfo(Shape shape) {
        System.out.println("Фигура: " + shape.getClass().getSimpleName());
        System.out.printf("Площадь: %.2f%n", shape.getArea());
        System.out.printf("Периметр: %.2f%n%n", shape.getPerimeter());
    }
}