package n2;

public class CarFactory {
    public Car createCar(String name, String engineType) {
     if (engineType.equals("Gas")) {
        return new Car(name, new GasolineEngine());
    } else if (engineType.equals("Electric")) {
        return new Car(name, new ElectronicEngine());
    } else {
        return new Car(name, new MixedHybridEngine());
    }
    }

    public void replaceEngine(Car car, String engineType) { 

        if (engineType.equals("Gas")) {
          car.setEngine(new GasolineEngine());
             } 
    else if (engineType.equals("Electric")) {
       car.setEngine(new ElectronicEngine());
    }
     else {
        car.setEngine(new MixedHybridEngine()); 
       }
     }

}
