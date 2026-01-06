import java.time.*;

public class Transaction 
{
    private double credit;
    private double debit;
    private double balance;
    String details;
    String date;

    public void setCredit (double credit) {this.credit = credit;}
    public void setDebit (double debit) {this.debit=debit;}
    public void setBalance (double balance) {this.balance=balance;}
    
    public double getCredit () {return credit;}
    public double getDebit () {return debit;}
    public double getBalance () {return balance;}

    Transaction() {}

    Transaction (String date, String details, double credit, double debit, double balance)
    {
        this.date = date;
        this.details = details;
        this.credit = credit;
        this.debit = debit;
        this.balance = balance;
    }
    
    public void deposit (double amount, Costumer c) 
    {

        double credit = c.getCredit();

        c.setCredit(credit+amount);
        
        setCredit(amount);

        double balance = c.getBalance();
        c.setBalance(balance+this.credit);
        setBalance(c.getBalance());
        date = LocalDate.now()+" ";
    }

    public void withdraw(double amount, Costumer c) 
    {
        double debit = c.getDebit();

        c.setDebit(debit+amount);
        
        setDebit(amount);

        double balance = c.getBalance();
        c.setBalance(balance-this.debit);
        setBalance(c.getBalance());
        date = LocalDate.now()+" ";
    }
    
    public void checkAmountSign (double amount) throws NegativeAmountException
    {
        if (amount<0)
        {
            throw new NegativeAmountException("Please, Enter a positive amount");
        }
    }


}
