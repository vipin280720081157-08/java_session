class payment {
    void pay(String mode, double amount){
        System.out.println("Paying:" + amount + " via " + mode);
    }
}
class upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("Zero-fee UPI " + amount + " via " + mode);
    }
}
class Payment1{
    public static void main(String[] args){
        payment p = new upipayment();
        p.pay("Gpay", 1200.50);
    }
}