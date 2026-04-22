package test;

public class FanTest {
    public static void main(String[] args){
        Fan fan = new Fan();
        fan.setSpeed(1);
        fan.setOn(false);
        fan.setRadius(5.8);
        fan.setColor("RED");
        System.out.println(fan.toString());
    }
}
