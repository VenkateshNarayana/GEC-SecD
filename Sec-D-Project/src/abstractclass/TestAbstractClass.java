package abstractclass;

public class TestAbstractClass {
    public static void main(String[] args) {
        // Car car = new Car();
        Vehicle vObj = new Car();
        vObj.noOfWheels();
        vObj.start(); // 10 km/h
        vObj.accelerate();// 20 km/h
        vObj.accelerate();// 30 km/h
        vObj.accelerate();// 40 km/h
        vObj.accelerate();// 50 km/h
        vObj.stop();
    }
}
