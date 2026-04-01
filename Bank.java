package task_03;
interface FraudChecker
{
    void check();
}

interface Auditor
{
    void audit();
}

public class Bank {
    public static void main(String[] args)
    {
        FraudChecker f = new FraudChecker()
        {
            public void check()
            {
                System.out.println("Fraud check is completed.");
            }
        };

        Auditor a = new Auditor()
        {
            public void audit()
            {
                System.out.println("Audit report is generated.");
            }
        };

        f.check();
        a.audit();
    }
}
