package inheritance;

import objects.Rectangle;

public class InheritanceTester {
    public static void main(String[] args) {
//        Person person = new Person();
//        Employee employee = new Employee();
//        employee.getName();
//        person.setAge(25);
//        employee.setName("Abhinav M");
        Square square = new Square();
        square.setLength(5);
        double per = square.calculatePerimeter();
        System.out.println(per);

        Rectangle rectangle = new Rectangle();
        rectangle.print();
        square.print("Square");
    }
}
