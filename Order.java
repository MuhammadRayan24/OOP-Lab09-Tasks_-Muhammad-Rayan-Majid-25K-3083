package task_09;
interface OnlinePayment {
    default void pay() {
        System.out.println("Payment is done via online.");
    }
}

interface CashPayment {
    default void pay() {
        System.out.println("Paid is done by cash.");
    }
}

abstract class Order
{
    abstract void process();

    class Invoice {
        void generate()
        {
            System.out.println("Invoice has been generated.");
        }
    }
}

class SmartOrder extends Order implements OnlinePayment, CashPayment
{
    void process() {
        System.out.println("Order is processed.");
    }

    public void pay() {
        OnlinePayment.super.pay();
        CashPayment.super.pay();
    }
}
class Main {
    public static void main(String[] args) {
        SmartOrder o = new SmartOrder();

        o.process();
        o.pay();

        // Inner class
        Order.Invoice i = o.new Invoice();
        i.generate();
    }
}
