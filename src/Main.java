public class Main {
    public static void main(String[] args) {
        Car car = new Car(new Engine());
        car.move();

        Driver ali = new Driver("Ali", "KZ001AAA01");
        car.setDriver(ali);
        car.getDriver().introduce();

        car.setDriver(null);
        ali.introduce();
    }
}