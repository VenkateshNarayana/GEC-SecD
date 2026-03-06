package interfacepackage;

public class Student implements Coder, Teacher {
    @Override
    public void code() {
        System.out.printf("\nStudent is coding in Java");
    }

    @Override
    public void teach() {
        System.out.printf("\nStudent is teaching DS");
    }
}
