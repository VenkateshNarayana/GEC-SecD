package inheritance;

public class Rectangle extends Shape {

    Rectangle(float length, float breadth) {
        super(length, breadth);
    }

    @Override
    public void perimeter() {
        float perimeter = 2 * (this.getLength() + this.getBreadth());
        System.out.println("\nPerimeter of Rectangle=" + perimeter);
    }

    @Override
    public void area() {
        float area = this.getLength() * this.getBreadth();
        System.out.printf("\nArea of Rectangle=" + area);
    }

    public void area(float length, float breadth) {
        float area = length * breadth;
        System.out.printf("\nArea of Rectangle=" + area);
    }

    // @Override
    // public final void greetMessage() {
    // System.out.println("Welcome to Rectangle Class!!!!");
    // }
}
