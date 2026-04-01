package task_04;
interface GPS{
    void track();
}

interface Payment{
    void payment();
}

public class Ride implements GPS,Payment{
    @Override
    public void track() {
        System.out.println("GPS is tracking the ride.");
    }

    @Override
    public void payment() {
        System.out.println("Payment has been received.");
    }

    static class CompanyRules{
        static void showRules(){
            System.out.println("Kindly follow all the Company Rules.");
        }
    }
}

class Main {
    public static void main(String[] args)
    {
        Ride r = new Ride();
        r.track();
        r.payment();
        Ride.CompanyRules.showRules();
    }
}