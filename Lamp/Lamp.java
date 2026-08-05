public class Lamp {
    boolean light;

    public Lamp(boolean lampLight){
        light = lampLight;
    }

    //turns on the light
    public void turnOn() {
        light = true;
    }

    // turns off the light
    public void turnOff() {
        light = false;
    }

    // returns true if light is on
    public boolean isOn() {
        return light;
    }

    // returns true if light is off
    public boolean isOff() {
        return !light;
    }
}
