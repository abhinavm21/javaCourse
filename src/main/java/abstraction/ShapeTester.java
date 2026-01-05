package abstraction;

public class ShapeTester {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(15,20);
        rectangle.print();
        System.out.println(rectangle.calculateArea());
    }
}
