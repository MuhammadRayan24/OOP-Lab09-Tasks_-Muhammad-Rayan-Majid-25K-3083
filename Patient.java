package task_07;
interface Insurance {
    default void status() {
        System.out.println("Insurance has been activated.");
    }
}

interface Emergency {
    default void status() {
        System.out.println("Emergency service is activated.");
    }
}

abstract class Patient {
    abstract void treatment();

    class MedicalHistory
    {
        void show() {
            System.out.println("Showing the medical history of Patient.");
        }
    }
}

class SmartPatient extends Patient implements Insurance, Emergency {

    void treatment()
    {
        System.out.println("Patient is receiving the treatment.");
    }

    public void status() {
        Insurance.super.status();
        Emergency.super.status();
    }
}
class Main {
    public static void main(String[] args)
    {
        SmartPatient p = new SmartPatient();

        p.treatment();
        p.status();

        // Inner class
        Patient.MedicalHistory mh = p.new MedicalHistory();
        mh.show();
    }
}