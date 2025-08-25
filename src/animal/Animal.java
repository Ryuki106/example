package animal;

public class Animal {
    private String name;
    private double length;
    private int speed;
    
    public Animal() {}
    
    	
    //SETTER	
    public void setName(String name) {
    	this.name = name;
    }
    public void setLength(double length) {
    	this.length = length;
    }
    public void setSpeed(int speed) {
    	this.speed = speed;
    }
    
    //GETTER
    public String getName() {
    	return this.name;
    }
    public double getLength() {
    	return this.length;
    }
    public int getSpeed() {
    	return this.speed;
    }
    
}