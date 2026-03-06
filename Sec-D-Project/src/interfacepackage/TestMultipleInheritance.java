package interfacepackage;

public class TestMultipleInheritance {
    public static void main(String[] args) {
        Student stdObj = new Student();
        stdObj.code();
        stdObj.teach();
        // dynamic method dispatch
        Teacher t = stdObj;
        t.teach();
        // t.code();//is this possible?

        Coder c = stdObj;
        c.code();
        // c.teach(); //is this possible?

    }
}
