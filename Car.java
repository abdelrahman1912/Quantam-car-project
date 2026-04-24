package n2;

public class Car {
    private String name;
    private Engine engine;  
    private int speed;

    public Car(String name, Engine engine) {
        this.name = name;
        this.engine = engine;
        this.speed = 0;
    }

    public void setEngine(Engine engine) {
    this.engine = engine;
    }
    public int start() {
        this.speed=0;
        engine.updateSpeed(speed); 
        System.out.println("Car started");
        return this.speed;
      }
    public void stop() {
             if (this.speed == 0) {
            System.out.println("Car stopped!");
        } else {
            System.out.println("Slow down first!");
        }
    }
    public int accelerate() { 
        if (this.speed>=200) {
        System.out.println("maximum speed");  
        return this.speed;     
     }
     else{
        speed = Math.min(speed + 20, 200);
        engine.updateSpeed(speed); 
        return this.speed;
    }
     }
     
    public int brake() {    
         if (this.speed<=0) {
                stop();
        return this.speed;
             
     }
     else{
             speed = Math.max(speed - 20, 0);
               engine.updateSpeed(speed); 
               return this.speed;
            }
      }
}