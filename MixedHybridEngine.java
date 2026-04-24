package n2;
public class MixedHybridEngine implements Engine {
    
    private int speed;
    private ElectronicEngine electricEngine = new ElectronicEngine();
    private GasolineEngine gasolineEngine = new GasolineEngine();

    @Override
    public int increase() { 
        
        return 0;
    }

    @Override
    public int decrease() {  
       
        return 0;
    }

    @Override
    public void updateSpeed(int carSpeed) {
        this.speed = carSpeed;

        if (carSpeed < 50) {
            electricEngine.updateSpeed(carSpeed);
            System.out.println("Electric Engine ON, Gas OFF");
        } else {
            gasolineEngine.updateSpeed(carSpeed);
            System.out.println("Gas Engine ON, Electric OFF");
        }
    }
}