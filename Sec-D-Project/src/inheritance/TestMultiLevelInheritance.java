package inheritance;

public class TestMultiLevelInheritance {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.eat();
        animal.makeNoise();

        Puppy p1 = new Puppy();
        p1.eat();
        p1.makeNoise();
        p1.play();
    }
}
