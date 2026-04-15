package Vehicle;

public class vechicle {

	 private double speed;
	 
	 public vechicle(double speed) {
		 
		 this.speed = speed;
		 		 
	 }
	
	 public void setSpeed(double speed) {
	        this.speed = speed;
	 }
	 
	 public double calculateDistance(double time) {
	        return speed * time;
	    }
	 
	 public double getSpeed() {
	        return speed;
	    }
	 
	 public double fuelUsed(double distance) {
	        return distance / 10;
	 }
	 
		
	public static void main(String[] args) {
		vechicle v = new vechicle(60);

        double distance = v.calculateDistance(2);

        System.out.println("Distance: " + distance);
        System.out.println("Fuel Used: " + v.fuelUsed(distance));
    }




}

