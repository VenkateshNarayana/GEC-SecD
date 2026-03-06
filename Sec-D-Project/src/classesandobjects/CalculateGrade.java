package classesandobjects;

public class CalculateGrade {
    public static void main(String[] args) {
        float sub1Marks = 50.5f, sub2Marks = 60.5f, sub3Marks = 70.5f;
        float avgMarks = (sub1Marks + sub2Marks + sub3Marks) / 3;
        int myMarks = (int) (avgMarks) / 10;
        System.out.print("Grade of Average(" + avgMarks + ") is :");
        switch (myMarks) {
            case 9, 10:
                System.out.println("O");
                break;
            case 8:
                System.out.println("E");
                break;
            case 7:
                System.out.println("A");
                break;
            case 6:
                System.out.println("B");
                break;
            case 5:
                System.out.println("C");
                break;
            case 4:
                System.out.println("D");
                break;
            default:
                System.out.println("F");
        }

    }
}
