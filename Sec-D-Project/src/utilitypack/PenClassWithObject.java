public class PenClassWithObject {
    String color;
    String brand;
    float price;
    String inkColor;
    String type;

    PenClassWithObject() {
        color = "Not Specified";
        brand = "Not Specified";
        price = 0.0f;
        inkColor = "Not Specified";
        type = "Not Specified";
    }

    PenClassWithObject(String col, String brnd, float prc, String inkCol, String type) {
        this.color = col;
        this.brand = brnd;
        this.price = prc;
        this.inkColor = inkCol;
        this.type = type;
    }

    public void displayPenDetails() {
        System.out.println("Pen(" + color + "): " + brand);
        System.out.println("Ink Color " + inkColor + " Price: " + price);
        System.out.println("Type: " + type);
    }

    public static void main(String[] args) {
        PenClassWithObject penObj = new PenClassWithObject();
        penObj.displayPenDetails();
    }
}
