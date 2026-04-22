package test;


public class Fan {
    private int speed;
    private boolean on;
    private double radius;
    private String color;
    public Fan(){
        this.speed = 0;
        this.on = false;
        this.radius = 0.00;
        this.color = "";
    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public void setOn(boolean on){
        this.on = on;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public void setColor(String color){
        this.color = color;
    }
    public int getSpeed(){
        return speed;
    }
    public boolean getOn(){
        return on;
    }
    public double getRadius(){
        return radius;
    }
    public String getColor(){
        return color;
    }
    public String toString(){
        if (on){
            return "Fan is on Speed: " + speed + ", Color: " + color + ", Radius: " + radius;
        }
        else {
            return "Fan is off Speed: " + speed + ", Color: " + color + ", Radius: " + radius;
        }
    }
}
