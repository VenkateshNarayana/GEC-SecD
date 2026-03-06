package classesandobjects;

public class TestStudentClass {
    public static void main(String[] args) {
        Student stdObj = new Student();
        stdObj.rollNo = 12001;
        stdObj.name = "Rajan";
        stdObj.branch = "CSE";
        stdObj.age = 19;
        stdObj.section = "AIML";
        stdObj.marks[0] = 90;
        stdObj.marks[1] = 20;
        stdObj.marks[2] = 10;
        stdObj.marks[3] = 5;
        stdObj.marks[4] = 3;

        stdObj.display();
    }
}
