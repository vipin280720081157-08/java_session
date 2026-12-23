abstract class Payment {

    double amount;

    
    Payment(double amount) {
        this.amount = amount;
    }

    
    abstract void pay();
}

class UPIPayment extends Payment {

    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("UPI Payment: " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class NetBanking extends Payment {

    NetBanking(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

class onlinepayment {
    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment(5000);
        p.pay();

        p = new CreditCard(3000);
        p.pay();

        p = new NetBanking(2000);
        p.pay();
    }
}