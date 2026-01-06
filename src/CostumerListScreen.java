
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import java.util.ArrayList;

public class CostumerListScreen
{
    JFrame frame;
    Container con;
    JPanel upper, functionButtons, listItem;
    JPanel list;
    JLabel greetings, listHeading;
    JButton addCostumer, removeCostumer;
    ArrayList<JLabel> costumerIdArray = new ArrayList<JLabel>();
    ArrayList<JButton> costumerButtonArray = new ArrayList<JButton>();
    ArrayList<JPanel> listItemArray = new ArrayList<JPanel>();
    User user;
    ImageIcon icon;
    int costumerId = 1;

    DbConnection db = new DbConnection();
   
    CostumerListScreen(User user, boolean isDataRetrived)
    {
        frame = new JFrame("Costumer's List");

        icon = new ImageIcon("C:\\Users\\Sk\\Desktop\\Cashbook\\CashBook App\\src\\Images\\icon.jpg");

        frame.setIconImage(icon.getImage());


        this.user = user;

        addContainer();
        upperPanel();

        listHeading();
        listPanel();

        if (!isDataRetrived)
        {
            db.readCostumer(user.user_Costumers);
        }    
        
        listItem = new JPanel(null);

        for (int i=0; i<user.user_Costumers.size(); i++)
        {
            list.add(createNewCostumerPanel(user.user_Costumers.get(costumerId-1)));
            list.add(Box.createVerticalGlue());
            list.revalidate();
            list.repaint();

            ++costumerId;
        }

        functionButtonsPanel();

        addListeners();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 700);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    void addContainer()
    {
        con = frame.getContentPane();
        con.setLayout(null);
        con.setBackground(new Color(251, 253, 236));
    }

    void upperPanel()
    {
        upper = new JPanel(null);
        upper.setBounds(40, 0, 500, 50);
        upper.setBackground(con.getBackground());
        upper.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(45, 94, 131)));

        
        greetings = new JLabel("Hi, "+user.name);
        greetings.setForeground(new Color(45, 94, 131));
        greetings.setFont(new Font(Font.SERIF, Font.BOLD, 24));
        greetings.setBounds(0, 5, 250, 50);

        upper.add(greetings);

        con.add(upper);

    }

    void listHeading ()
    {
        listHeading = new JLabel("ID       Name                 Credit          Debit             Balance");
        listHeading.setBounds(50, 65, 470, 60);
        //listHeading.setBackground(con.getBackground());
        listHeading.setBorder(BorderFactory.createMatteBorder(2, 2, 0, 2, greetings.getForeground()));

        Font myFont = new Font(Font.SERIF, Font.BOLD, 18);
        listHeading.setFont(myFont);

        con.add(listHeading);
    }

    JPanel createNewCostumerPanel (Costumer costumer)
    {
        listItem = new JPanel(null);
        //listItem.setBounds(10, listGap, 340, 60);
        listItem.setPreferredSize(new Dimension(340, 60)); // Set preferred size instead of using setBounds
        listItem.setBackground(con.getBackground());

        JLabel costumerIdLabel = new JLabel(Integer.toString(costumer.id));
        costumerIdLabel.setBounds(5, 10, 20, 40);
        costumerIdLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 16));

        costumerIdArray.add(costumerIdLabel);

        JButton newCostumerButton = new JButton(costumer.name);
        newCostumerButton.setName(costumer.name);
        newCostumerButton.setBounds(20, 10, 140, 40);
        newCostumerButton.setBackground(con.getBackground());
        newCostumerButton.setFont(new Font(Font.SERIF, Font.PLAIN, 16));
        newCostumerButton.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, greetings.getForeground()));

        costumerButtonArray.add(newCostumerButton);

        addCostumerButtonListener(costumerButtonArray.get(costumerId-1), costumer, user);

        JLabel newCostumerCredit = new JLabel(costumer.getCredit()+"");
        newCostumerCredit.setBounds(175, 10, 100, 40);
        newCostumerCredit.setFont(new Font(Font.SERIF, Font.PLAIN, 16));
              
        JLabel newCostumerDebit = new JLabel(costumer.getDebit()+"");
        newCostumerDebit.setBounds(280, 10, 100, 40);
        newCostumerDebit.setFont(new Font(Font.SERIF, Font.PLAIN, 16));

        JLabel newCostumerBalance = new JLabel(costumer.getBalance()+"");
        newCostumerBalance.setBounds(390, 10, 120, 40);
        newCostumerBalance.setFont(new Font(Font.SERIF, Font.PLAIN, 16));

        listItem.add(costumerIdArray.get(costumerId-1)); 
        listItem.add(newCostumerButton); 
        listItem.add(newCostumerCredit); listItem.add(newCostumerDebit); listItem.add(newCostumerBalance);

        listItem.setName(costumer.name);
        listItemArray.add(listItem);

        return listItemArray.get(costumerId-1);
    }

    void addNewCostumer(String costumerName)
    {
        Costumer newCostumer = new Costumer(costumerId, costumerName);
        
        user.addCostumerToUser(newCostumer);
        
        db.insertCostumer(user.user_Costumers.get(costumerId-1));
        
        list.add(createNewCostumerPanel(user.user_Costumers.get(costumerId-1)));
        list.add(Box.createVerticalGlue());
        list.revalidate();
        list.repaint();

        ++costumerId;

    }

    void listPanel()
    {
        list = new JPanel();
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        list.setBackground(con.getBackground());

        JScrollPane listScroll = new JScrollPane(list);
        
        listScroll.setBounds(50, 120, 470, 470);
        listScroll.setBorder(BorderFactory.createMatteBorder(0, 2, 2, 2, greetings.getForeground()));
        listScroll.setBackground(con.getBackground()); 

      
        con.add(listScroll);
    }

    void functionButtonsPanel() 
    {
        functionButtons = new JPanel(null);
        functionButtons.setBounds(50, 600, 500, 50);
        functionButtons.setBackground(con.getBackground());

        addCostumer = new JButton("Add Customer");
        addCostumer.setBounds(70, 10, 150, 30);
        addCostumer.setBackground(null);

        removeCostumer = new JButton("Remove Customer");
        removeCostumer.setBounds(240, 10, 150, 30);
        removeCostumer.setBackground(null);

        functionButtons.add(addCostumer);
        functionButtons.add(removeCostumer);

        con.add(functionButtons);
    }

    private boolean search (String cname)
    {
        boolean isPresentInList = false;

        for (int i=0; i<user.user_Costumers.size(); i++)
        {
            if (user.user_Costumers.get(i).name.equalsIgnoreCase(cname))
            {
                isPresentInList = true;
                break;
            }
        }

        return isPresentInList;
    }

    void addListeners()
    {
        addCostumer.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e)
            {
                String name = JOptionPane.showInputDialog(list, "Enter New Costumer's name", "Add Costumer", JOptionPane.QUESTION_MESSAGE);

                if (search(name))
                {
                    JOptionPane.showMessageDialog(list, "Costumer already Exists in the list", name, JOptionPane.PLAIN_MESSAGE);
                }
                
                else
                {
                    addNewCostumer(name);
                    db.createTransactionTable(name);
                }    
            }
        });

        removeCostumer.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e)
            {
                String name = JOptionPane.showInputDialog(list, "Enter Name of the Costumer you Want to Remove", "Remove Costumer", JOptionPane.QUESTION_MESSAGE);
                int arraySize = listItemArray.size();
                int i;                

                for (i=0; i<arraySize; i++)   
                {
                    if (name.equalsIgnoreCase(listItemArray.get(i).getName()))
                    {
                        list.remove(listItemArray.get(i)); //removing from panel

                       
                        //removing records from array all list.
                        costumerIdArray.remove(i);
                        listItemArray.remove(i);
                        costumerButtonArray.remove(i);
                        user.user_Costumers.remove(i);
                        db.deleteCostumer(i+1);
                        db.deleteTable(name);

                                
                        for (int j=i; j<arraySize-1; j++)
                        {
                            --user.user_Costumers.get(j).id;
 
                            
                            int id = Integer.parseInt(costumerIdArray.get(j).getText());
                            --id;

                            db.updateCostumerId(id, j+1);
                            costumerIdArray.get(j).setText(id+"");


                            listItem.revalidate();
                            listItem.repaint();
                        }
                                
                        
                        --costumerId;

                        list.revalidate();
                        list.repaint();
                        break;
                    }
                    
                }

                if (i==arraySize)
                {
                    JOptionPane.showMessageDialog(list, "Costumer Not Found");
                }
                
            }    
        });

        
    }

    void addCostumerButtonListener(JButton b, Costumer costumer, User user)
    {
        b.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e)
            {
                frame.dispose();
                new BalanceSheetScreen(costumer, user);
            }    
        });
    }


}