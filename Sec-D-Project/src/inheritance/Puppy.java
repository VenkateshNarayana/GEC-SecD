package inheritance;

public class Puppy extends Dog {
    @Override
    public void eat() {
        System.out.println("Puppy is drinking milk");
    }

    public void play() {
        System.out.println("Puppy loves to play");
    }
}
