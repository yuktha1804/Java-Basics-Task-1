package basic;

public class CircleOperations {

    static double area(double r) {
        return Math.PI * r * r;
    }

    static double circumference(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {

        double radius = 5;

        System.out.println("Area = " + area(radius));
        System.out.println("Circumference = " + circumference(radius));
    }
}