package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Shape s1 = new Shape();
        System.out.println(s1);
        Shape s2 = new Shape("Red", false);
        System.out.println(s2);
        Shape s3 = new Shape("Pink", false);
        System.out.println(s3);

        Circle c1 = new Circle();
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        Circle c2 = new Circle("Red", true, 5.0);
        System.out.println(c2);
        Circle c3 = new Circle("Pink", false, 9.0);
        System.out.println(c3);

        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        System.out.println("Area: " + r1.getArea());
        System.out.println(c2.toString());
        Rectangle r2 = new Rectangle("blue", false, 4.2, 6.2);
        System.out.println(r1);
        System.out.println(r1.getArea());
        System.out.println(r2.toString());
        Rectangle r3 = new Rectangle("green", true, 3, 3);
        System.out.println(r3.getArea());
        System.out.println(r3.toString());
        Square sq = new Square();
        System.out.println(sq);
        Square sq2 = new Square("brown", true, 5.0);
        System.out.println(sq2);
        System.out.println(sq2.getArea());
        System.out.println(sq2.toString());
        Square sq3 = new Square("black", false, 2.0);
        System.out.println(sq3);
        System.out.println(sq3.getArea());
        System.out.println(sq3.toString());

        sq3.setSide(3.0);
        System.out.println("update square " + sq3);
        System.out.println("update area "+ sq3.getArea());

    }
}
