package classesandobjects;

public class Student {
    String name;
    int rollNo;
    String section;
    String branch;
    int age;
    int marks[] = new int[5];

    public void display() {
        System.out.println("\nName: " + name + "    Rollno : " + rollNo);
        System.out.println("Branch: " + branch + "  Section: " + section);
        System.out.println("Age: " + age);
        System.out.println("Marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Marks of " + (i + 1) + "Subject:" + marks[i]);
        }
        this.displayTotalMarks();
    }

    private void displayTotalMarks() {
        float sum = 0.0f;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        System.out.println("Total Marks Scored(" + (marks.length * 100) + "):" + sum);
        System.out.println("Average Score " + sum / marks.length);
        int avgScore = (int) (sum / marks.length) / 10;
        switch (avgScore) {
            case 9, 10:
                System.out.println("Grade:O");
                break;
            case 8:
                System.out.println("Grade:E");
                break;
            case 7:
                System.out.println("Grade:A");
                break;
            case 6:
                System.out.println("Grade:B");
                break;
            case 5:
                System.out.println("Grade:C");
                break;
            case 4:
                System.out.println("Grade:D");
                break;
            default:
                System.out.println("Failed");
                break;
        }
    }
}
