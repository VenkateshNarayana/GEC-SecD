package inheritance;

public class Dog extends Animal {

    @Override
    public void eat() {
        System.out.println("Dog is eating food");
    }

    @Override
    public void makeNoise() {
        System.out.println("Wow Wow!");
    }
}