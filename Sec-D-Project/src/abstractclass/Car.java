package abstractclass;

public class Car extends Vehicle {
    private byte speed;
    private byte noOfWheels;

    Car() {
        this.speed = 0;
        this.noOfWheels = 4;
    }

    @Override
    public void noOfWheels() {
        System.out.printf("\nCar has %d wheels", this.noOfWheels);
    }

    @Override
    public void start() {
        System.out.printf("\nCar is starting...");
        this.speed = 10;
    }

    @Override
    public void stop() {
        while (this.speed > 0) {
            this.applyBrake();
        }
        System.out.printf("\nCar has stopped.");
    }

    @Override
    public void accelerate() {
        System.out.printf("\nCar is accelerating(Speed increased from %d to %d)...", this.speed, this.speed + 10);
        this.speed += 10;
    }

    @Override
    public void applyBrake() {
        System.out.printf("\nCar is braking(Speed decreased from %d to %d)...", this.speed, this.speed - 10);
        this.speed -= 5;
    }

}
