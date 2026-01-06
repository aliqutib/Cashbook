import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BalanceSheetScreen
{
    JFrame frame;
    Container con;
    JPanel balanceSheetPanel; 
    JPanel buttonsPanel, newTransactionPanel;
    JLabel screenHeadLabel, sheetHeadLabel;
    ArrayList <JPanel> transactionArrayList = new ArrayList<JPanel>();
    JButton depositButton, withdrawButton, backToListButton;
    Costumer costumer;
    User user;
    ImageIcon icon;
    int transactionId = 1;
    static boolean isDataRetrived = false;

    DbConnection db = new DbConnection();

    BalanceSheetScreen(Costumer costumer, User user)
    {
        frame = new JFrame("Balance Sheet");

        icon = new ImageIcon("C:\\Users\\Sk\\Desktop\\Cashbook\\CashBook App\\src\\Images\\icon.jpg");

        frame.setIconImage(icon.getImage());

        this.costumer = costumer;
        this.user = user;
        
        addContainer();
        addScreenHead();
        
        addSheetHead();
        addBalanceSheetPanel();

        if (!isDataRetrived)
        {
            db.readTransaction(tableName(), costumer.costumerTransactions);
            isDataRetrived = true;
        }

        newTransactionPanel = new JPanel(null);

        for (int i=0; i<costumer.costumerTransactions.size(); i++)
        {
            balanceSheetPanel.add(transactionPanel(costumer.costumerTransactions.get(i)));
            balanceSheetPanel.add(Box.createVerticalGlue());

            balanceSheetPanel.revalidate();
            balanceSheetPanel.repaint();

            ++transactionId;
        }
        
        addButtons();

        addListeners();


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);
        frame.setResizable(false);
        frame.setVisible(true);


    }

    void addContainer()
    {
        con = frame.getContentPane();
        con.setLayout(null);
        con.setBackground(new Color(251, 253, 236));
    }

    String tableName ()
    {
        String costumerTableName = costumer.name;
        costumerTableName = costumerTableName.replace("\\s", "").toLowerCase();
    
        return costumerTableName;
    }


    void addScreenHead()
    {
        screenHeadLabel = new JLabel("Balance Sheet of "+costumer.name);
        screenHeadLabel.setBounds(10, 5, 700, 60);
        screenHeadLabel.setForeground(new Color(45, 94, 131));
        screenHeadLabel.setFont(new Font(Font.SERIF, Font.BOLD, 25));
        screenHeadLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, screenHeadLabel.getForeground()));
    
        con.add(screenHeadLabel);
    }

    void addSheetHead()
    {
        sheetHeadLabel = new JLabel("   Date                 Transaction Name                                      Cr                       Dr                    Balance");
        sheetHeadLabel.setBounds(10, 80, 700, 40);
        sheetHeadLabel.setFont(new Font(Font.SERIF, Font.BOLD, 16));
        sheetHeadLabel.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, screenHeadLabel.getForeground()));
        
        con.add(sheetHeadLabel);
    }

    JPanel transactionPanel(Transaction newTransaction) 
    {
        newTransactionPanel = new JPanel(null);
        newTransactionPanel.setPreferredSize(new Dimension(600, 30));
        newTransactionPanel.setBackground(con.getBackground());
        newTransactionPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel dateLabel = new JLabel(newTransaction.date);
        dateLabel.setBounds(5, 10, 80, 20);
        dateLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 14));

        JLabel detailsLabel = new JLabel(newTransaction.details);
        detailsLabel.setBounds(140, 10, 160, 20);
        detailsLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 14));

        JLabel creditLabel = new JLabel(newTransaction.getCredit() + " ");
        creditLabel.setBounds(380, 10, 100, 20);
        creditLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 14));
        creditLabel.setForeground(Color.green);

        JLabel debitLabel = new JLabel(newTransaction.getDebit() + " ");
        debitLabel.setBounds(500, 10, 100, 20);
        debitLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 14));
        debitLabel.setForeground(Color.red);

        JLabel balanceLabel = new JLabel(newTransaction.getBalance() + " ");
        balanceLabel.setBounds(600, 10, 100, 20);
        balanceLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 14));

        newTransactionPanel.add(dateLabel);
        newTransactionPanel.add(detailsLabel);
        newTransactionPanel.add(creditLabel);
        newTransactionPanel.add(debitLabel);
        newTransactionPanel.add(balanceLabel);

        transactionArrayList.add(newTransactionPanel);

        return transactionArrayList.get(transactionId-1);
    }


    void addBalanceSheetPanel()
    {
        balanceSheetPanel = new JPanel();
        balanceSheetPanel.setLayout(new BoxLayout(balanceSheetPanel, BoxLayout.Y_AXIS));
        balanceSheetPanel.setBackground(con.getBackground());
        
        JScrollPane sheetScroll = new JScrollPane(balanceSheetPanel);
        
        sheetScroll.setBounds(10, 120, 700, 400);
        sheetScroll.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, screenHeadLabel.getForeground()));
        sheetScroll.setBackground(con.getBackground());

        con.add(sheetScroll);
    }

    void createButtons()
    {
        depositButton = new JButton("Deposit Amount");
        depositButton.setBounds(40, 40, 180, 40);
        depositButton.setBackground(null);

        withdrawButton = new JButton("Withdraw Amount");
        withdrawButton.setBounds(40, 120, 180, 40);
        withdrawButton.setBackground(null);

        backToListButton = new JButton("Back to Menu");
        backToListButton.setBounds(40, 300, 180, 40);
        backToListButton.setBackground(null);


    }

    void addButtons()
    {
        buttonsPanel = new JPanel(null);
        buttonsPanel.setBounds(700, 100, 350, 500);
        buttonsPanel.setBackground(con.getBackground());

        createButtons();

        buttonsPanel.add(depositButton);
        buttonsPanel.add(withdrawButton);
        buttonsPanel.add(backToListButton);

        con.add(buttonsPanel);

    }

    void addTransaction (Transaction newTransaction)
    {
        
        costumer.addTransactionToCostumer(newTransaction);

        balanceSheetPanel.add(transactionPanel(costumer.costumerTransactions.get(transactionId-1)));

        db.insertTransaction(tableName(), transactionId, costumer.costumerTransactions.get(transactionId-1));
        db.updateCostumerSummary(costumer);

        balanceSheetPanel.revalidate();
        balanceSheetPanel.repaint();

        ++transactionId;
    }

    void addListeners()
    {
        depositButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                double amount;
                Transaction newTransaction = new Transaction();
                boolean isValidAmount = false;

                while (!isValidAmount)
                {
                    try
                    {
                        String amountText = JOptionPane.showInputDialog(balanceSheetPanel, "Enter Amount", "Transaction Amount", JOptionPane.QUESTION_MESSAGE);

                        if (amountText==null)
                        {
                            JOptionPane.showMessageDialog(balanceSheetPanel, "Transaction Cancelled", "Message", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }

                        amount = Double.parseDouble(amountText);
                        newTransaction.checkAmountSign(amount);
                        newTransaction.deposit(amount, costumer);

                        isValidAmount = true;
                    }
                    
                    catch (java.lang.NumberFormatException e)
                    {
                        JOptionPane.showMessageDialog(balanceSheetPanel, "Please, Enter Amount in Number", "INVALID INPUT", JOptionPane.WARNING_MESSAGE);
                    }

                    catch (NegativeAmountException e)
                    {
                        JOptionPane.showMessageDialog(balanceSheetPanel, e.getMessage(), "Negative Amount Exception", JOptionPane.WARNING_MESSAGE);                            
                    }
                }   
           
                String details = JOptionPane.showInputDialog(balanceSheetPanel, "Enter Transaction Reference Name", "Transaction Name", JOptionPane.PLAIN_MESSAGE);
                newTransaction.details = details;

                addTransaction(newTransaction);

            }    
        });



        withdrawButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                double amount;
                Transaction newTransaction = new Transaction();
                boolean isValidAmount = false;

                while (!isValidAmount)
                {
                    try
                    {
                        String amountText = JOptionPane.showInputDialog(balanceSheetPanel, "Enter Amount", "Transaction Amount", JOptionPane.QUESTION_MESSAGE);

                        if (amountText==null)
                        {
                            JOptionPane.showMessageDialog(balanceSheetPanel, "Transaction Cancelled", "Message", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }

                        amount = Double.parseDouble(amountText);
                        newTransaction.checkAmountSign(amount);
                        newTransaction.withdraw(amount, costumer);

                        isValidAmount = true;
                    }
                    
                    catch (java.lang.NumberFormatException e)
                    {
                        JOptionPane.showMessageDialog(balanceSheetPanel, "PLease, Enter Amount in Number", "INVALID INPUT", JOptionPane.WARNING_MESSAGE);
                    }

                    catch (NegativeAmountException e)
                    {
                        JOptionPane.showMessageDialog(balanceSheetPanel, e.getMessage(), "Negative Amount Exception", JOptionPane.WARNING_MESSAGE);                            
                    }
                }   
           
                String details = JOptionPane.showInputDialog(balanceSheetPanel, "Enter Transaction Reference Name", "Transaction Name", JOptionPane.PLAIN_MESSAGE);
                newTransaction.details = details;

                addTransaction(newTransaction);

            }
        });

        backToListButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e)
            {
                frame.dispose();
                new CostumerListScreen(user, true);;
                
            }    
        });
    }

   
    

}