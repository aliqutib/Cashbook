import java.util.ArrayList;

class Costumer
{
    int id;
    String name;
    private double credit;
    private double debit;
    private double balance;
    ArrayList<Transaction> costumerTransactions = new ArrayList<Transaction>();

    Costumer () {}
    
    Costumer (int id)
    {
        this.id = id;
    }

    Costumer (String name)
    {
        this.name = name;
    }

    Costumer (int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    Costumer (int id, String name, double credit, double debit, double balance)
    {
        this.id = id;
        this.name = name;
        this.credit = credit;
        this.debit = debit;
        this.balance = balance;    
    }

    public void setCredit (double credit) {this.credit = credit;}
    public void setDebit (double debit) {this.debit=debit;}
    public void setBalance (double balance) {this.balance = balance;}
    public void setId (int id) {this.id = id;}

    public double getCredit () {return credit;}
    public double getDebit () {return debit;}
    public double getBalance () {return balance;}

    public void addTransactionToCostumer(Transaction transaction)
    {
        costumerTransactions.add(transaction);
    }


}