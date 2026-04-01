package task_08;
interface VoiceControl {
    default void command()
    {
        System.out.println("Voice command has been executed.");
    }
}

interface RemoteControl {
    default void command()
    {
        System.out.println("Remote command has been executed.");
    }
}

abstract class Appliances {
    abstract void turnOn();

    class Settings {
        void configure() {
            System.out.println("Settings is configured.");
        }
    }
}

class SmartAppliance extends Appliances implements VoiceControl, RemoteControl {

    void turnOn() {
        System.out.println("Appliances are turned on.");
    }

    public void command() {
        VoiceControl.super.command();
        RemoteControl.super.command();
    }
}
class Main {
    public static void main(String[] args)
    {
        SmartAppliance a = new SmartAppliance();

        a.turnOn();
        a.command();
        // Inner class
        Appliances.Settings s = a.new Settings();
        s.configure();
    }
}