public class CarApplication {
    public static void main(String[] args) {
        // Instance of this class
        CarController cc = new CarController();

        // TODO uncomment, and adapt if necessary
        cc.cars.add(new Volvo240());
        Saab95 saab95 = new Saab95();
        saab95.setPosition(0, 150);
        cc.cars.add(saab95);

        // Start a new view and send a reference to the controller
        cc.frame = new CarView("CarSim 1.0", cc);
        cc.startTimer();
    }

}
