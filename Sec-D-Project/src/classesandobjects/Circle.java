package classesandobjects;

public class Circle {
    float radius;
    double area;
    double circumference;

    Circle(){
        this.radius= 0.0f;
    }
    Circle(float radius){
        this.radius = radius;
    }
    void computeArea(){
        area = java.lang.Math.PI * radius * radius;
        System.out.println("Area :"+area);
    }
    void computeCircumference(){
        circumference = 2*java.lang.Math.PI*radius;
    }
}
