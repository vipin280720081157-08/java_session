class BankAccount {
    private double balance;
    public void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("Amount deposit amount");
        }
    }

    public void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdrawn:"+ amount);
        }
        else{
            IO.println("Insufficent amount");
        }
    }

    public void displayBalance(){
        IO.println("Current balance:"+ balance);
    }

    public static void main(String[] args){
        BankAccount acc = new BankAccount();
        acc.deposit(5000);
        acc.withdraw(2000);
        acc.displayBalance();
    }


}
