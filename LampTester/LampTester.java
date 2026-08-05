public class LampTester
{
    public static void main(String[] args)
    {
        Lamp demo = new Lamp (false);
        System.out.println("Lamp object created.");
        System.out.println("Is it on?");
        System.out.println(demo.isOn());
        System.out.println("Is it off?");
        System.out.println(demo.isOff());
        demo.turnOn();
        System.out.println("Lamp turned on.");
        System.out.println("Is it on?");
        System.out.println(demo.isOn());
        System.out.println("Is it off?");
        System.out.println(demo.isOff());
        demo.turnOff();
        System.out.println("Lamp turned off.");
        System.out.println("Is it on?");
        System.out.println(demo.isOn());
        System.out.println("Is it off?");
        System.out.println(demo.isOff());
    }

}