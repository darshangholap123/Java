public class unknown {
    
    public static void main(String[] args) {
        class InsuffiecientBalanceException extends Exception {
            public InsuffiecientBalanceException(String message){
                super (message);
            }
        }
        class BankAccount { 
            
            private double balance = 5000;

            public void withdraw(double amount)
            throws InsuffiecientBalanceException {
                if(amount<=0){
                    throw new IllegalArgumentException(
                        "Amount must be greater than zero.");
                    }if (amount>balance){
                        
                    throw new InsuffiecientBalanceException(
                        "Insufficient balance. Available" + balance);
                } balance -= amount;
                System.out.println("Withdrawal successful. Balance: " + balance);
            }
        }
    }
}
