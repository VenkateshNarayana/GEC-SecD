package inheritance;

public class TestHierachy {
    public static void main(String[] args) {
        Rectangle recObj1 = new Rectangle(8.0f, 6.0f);
        // recObj1.length = 10.0f;
        // recObj1.breadh = 6.0f;
        // recObj1.perimeter();
        recObj1.greetMessage();
        recObj1.area();
        // recObj1.area(10.0f, 6.0f);
        recObj1.circumference();

    }
}
