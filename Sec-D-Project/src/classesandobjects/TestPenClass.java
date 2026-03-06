package classesandobjects;

public class TestPenClass {
    public static void main(String[] args) {
        Pen penObj = new Pen();
        penObj.displayPenDetails();

        penObj.color = "Blue";
        penObj.brand = "Camlin";
        penObj.inkColor = "Black";
        penObj.price = 100.90f;
        penObj.type = "Ballpen";
        penObj.displayPenDetails();

        Pen penObj3 = new Pen("Black", "Parker", 2000.0f, "Blue", "Inkpen");
        penObj3.displayPenDetails();

    }
}
