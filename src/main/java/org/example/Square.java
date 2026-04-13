package org.example;

public class Square extends Rectangle {

    public Square() {

    }

    public Square(double width) {
        super(width);
    }

    public Square(String color, boolean filled, double width) {
        super(color, filled, width);
    }


    public void setSide(double width) {
        super.setWidth(width);
        super.setLength(width);
    }

    public double getSide() {
        return getWidth();
    }

    @Override
    public String toString() {
        return "Square with side= " + getSide() + "  which is a subclass of   " +
                super.toString();
    }
}
