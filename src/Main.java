public class Main {
    public static void main (String [] args){
        System.out.println(" ==Vehicle management system== \n");

        Driver driver1 = new Driver("John Smith", "DL12345");
        Driver driver2 = new Driver("Maria Garcia", "DL67890");

        Car car = new Car("Tayota", 2022, 4, "Gasoline");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 3);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (int i=0; i < vehicles.length; i++){
            System.out.println("---Vehicle" + (i+1) + "---");

            vehicles[i].startEngine();

            vehicles[i]. displayInfo();

            vehicles[i]. stopEngine();

            if (vehicles[i].getDriver() != null ){
                vehicles[i].getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }

            System.out.println();
        }

        System.out.println("---End of program---");
    }
}
