package Composition;

public class Car2 {
    private final Engine2  engine;

    public Car2() {
        this.engine = new Engine2();
    }

    public  void drive() {
        engine.start();
        System.out.println("Car is driving");
    }
}
