abstract class GeometricFigure {
    abstract void calculateArea();

    void display() {
        System.out.println("calculating area");
    }
}

class RoundDisc extends GeometricFigure {
    double radius = 5;

    @Override
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Circle area = " + area);
    }
}

public class AbstractAreaCalc {
    public static void main(String[] args) {
        GeometricFigure s = new RoundDisc();
        s.display();
        s.calculateArea();
    }
}
/*
================ OUTPUT ================
calculating area
Circle area = 78.53981633974483
========================================
*/
