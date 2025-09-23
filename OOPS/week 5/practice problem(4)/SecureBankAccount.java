public class SecureBankAccount { 
    private String accountNumber; 
    private double balance; 
    private int pin; 
    private boolean isLocked; 
    private int failedAttempts; 
 
    private static final int MAX_FAILED_ATTEMPTS = 3; 
    private static final double MIN_BALANCE = 0.0; 
 
    public SecureBankAccount(String accountNumber, double initialBalance) { 
        this.accountNumber = accountNumber; 
        this.balance = initialBalance; 
        this.pin = 0; 
        this.isLocked = false; 
        this.failedAttempts = 0; 
    } 
 
    public String getAccountNumber() { 
        return accountNumber; 
    } 
    public double getBalance() { 
        if (!isLocked) return balance; 
        throw new IllegalStateException("Account is locked!"); 
    } 
    public boolean isAccountLocked() { 
        return isLocked; 
    } 
 
    public void setPin(int oldPin, int newPin) { 
        if (this.pin == oldPin) { 
            this.pin = newPin; 
            resetFailedAttempts(); 
        } else incrementFailedAttempts(); 
    } 
 
    public boolean validatePin(int enteredPin) { 
        if (this.pin == enteredPin && !isLocked) { 
            resetFailedAttempts(); 
            return true; 
        } else { 
            incrementFailedAttempts(); 
            return false; 
        } 
    } 
 
    public void unlockAccount(int correctPin) { 
        if (this.pin == correctPin) { 
            isLocked = false; 
            resetFailedAttempts(); 
        } 
    } 
 
    public void deposit(double amount, int pin) { 
        if (validatePin(pin)) { 
            balance += amount; 
        } 
    } 
 
    public void withdraw(double amount, int pin) { 
        if (validatePin(pin) && balance - amount >= MIN_BALANCE) { 
            balance -= amount; 
        } 
    } 
 
    public void transfer(SecureBankAccount target, double amount, int pin) { 
        if (validatePin(pin) && balance - amount >= MIN_BALANCE) { 
            this.balance -= amount; 
            target.balance += amount; 
        } 
    } 
 
    private void lockAccount() { 
        isLocked = true; 
    } 
    private void resetFailedAttempts() { 
        failedAttempts = 0; 
    } 
    private void incrementFailedAttempts() { 
        failedAttempts++; 
        if (failedAttempts >= MAX_FAILED_ATTEMPTS) lockAccount(); 
    } 
 
    public static void main(String[] args) { 
        SecureBankAccount acc1 = new SecureBankAccount("AC001", 1000); 
        SecureBankAccount acc2 = new SecureBankAccount("AC002", 500); 
 
        acc1.setPin(0, 1234); 
        acc2.setPin(0, 4321); 
 
        acc1.deposit(200, 1234); 
        acc1.withdraw(100, 1234); 
        acc1.transfer(acc2, 300, 1234); 
 
        System.out.println("Acc1 Balance: " + acc1.getBalance()); 
        System.out.println("Acc2 Balance: " + acc2.getBalance()); 
 
        acc1.validatePin(1111); 
        acc1.validatePin(2222); 
        acc1.validatePin(3333); 
 
        System.out.println("Acc1 locked: " + acc1.isAccountLocked()); 
    } 
}