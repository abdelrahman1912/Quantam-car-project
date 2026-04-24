package n2;
public class GasolineEngine implements Engine {
 private int speed;
    @Override
    public int increase() { 
        this.speed++;
        return  this.speed;
     }
    @Override
    public int decrease() {  
        this.speed--;
        return this.speed;
     }
      @Override
    public void updateSpeed(int carSpeed) {
        this.speed = carSpeed;
        System.out.println("Gas Engine speed = " + speed);
    }
}
