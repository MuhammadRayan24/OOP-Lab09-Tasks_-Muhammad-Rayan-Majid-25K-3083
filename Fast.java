package task_01;
interface WiFi {
    default void connect()
    {
        System.out.println("Connecting via WiFi.");
    }
}

interface Bluetooth {
    default void connect()
    {
        System.out.println("Connecting via Bluetooth.");
    }
}

public class Fast {
    class Department //inner class
    {
        String name;
        Department(String name)
        {
            this.name = name;
        }

        void showDept()
        {
            System.out.println("Department: " + name);
        }
    }
}

class SmartDevice implements WiFi, Bluetooth {


    public void connect() {
        WiFi.super.connect();   // Resolving the conflict
        System.out.println("Smart device is connected.");
    }
}

class Main
{
    public static void main(String[] args)
    {
        SmartDevice d = new SmartDevice();
        d.connect();

        Fast f = new Fast();
        Fast.Department dept = f.new Department("Software Engineering");
        dept.showDept();
    }
}
