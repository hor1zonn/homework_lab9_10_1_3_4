class NotEboughFundsException extends Exception {
    public NotEboughFundsException(String message) {
        super(message);
    }
}

class Account {
  private String owner;
  private int balance;
  private String AccountNumber;

  public Account(String owner, int balance, String accountNumber) {
      this.owner = owner;
      this.balance = balance;
      this.AccountNumber = accountNumber;
  }

  public String GetOwner() {
      return owner;
  }
  public int GetBalance() {
      return balance;
  }
  public String GetAccountNumber() {
      return AccountNumber;
  }
  public void SetOwner(String owner) {
      this.owner = owner;
  }
  public void SetBalance(int balance) {
      this.balance = balance;
  }
  public void SetAccountNumber(String accountNumber) {
      AccountNumber = accountNumber;
  }

  public void Transfer(int amount) throws NotEboughFundsException {
    if (amount > balance) {
        throw new NotEboughFundsException("not enough money for transfer" + " you have " + balance + ", but need " + amount);
    }
    balance -= amount;
    System.out.println("transfer completed successfully, your new balance is " + balance);
  }
  public void DisplayInfo() {
      System.out.println("Owner: " + owner);
      System.out.println("Balance: " + balance);
      System.out.println("Account Number: " + AccountNumber);
  }
}


class Bank {
    public static void main(String[] args) {
       Account account = new Account("Vladyslav Ryzhyk", 14999, "Acc-2007");

       System.out.println("Account info:");
       account.DisplayInfo();
       System.out.println();
       
       try {
          System.out.println("Attempting to transfer 15000...");
          account.Transfer(15000);
          System.out.println("Transfer successful. " + account.GetBalance());
          
       } catch (NotEboughFundsException e) {
          System.out.println("ERROR!");
          System.out.println("u got exception NotEboughFundsException");
          System.out.println("not enough money for transfer" + " you have " + account.GetBalance() + ", but need " + 15000);
          
          System.out.println("Result of toString():");
          System.out.println(e.toString());
          System.out.println();

          System.out.println("call stack (printStackTrace()):");
          e.printStackTrace();
          
       } catch (Exception e) {
          System.out.println("Some other exception occurred: " + e.getMessage());
          
       } finally {
          System.out.println();
          System.out.println("Finally block executed.");
          System.out.println("current balance is: " + account.GetBalance());
       }
    }
}