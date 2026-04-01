package task_06;
interface IoT
{
    default void update()
    {
        System.out.println("Updating the IoT device.");
    }

    static void info()
    {
        System.out.println("Info of IoT Device");
    }
}

public class Device implements IoT {}

class Main
{
    public static void main(String[] args)
    {
        Device d = new Device();
        d.update();

        IoT.info();
    }
}