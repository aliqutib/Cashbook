import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.awt.event.*;

public class StartScreen
{
    JFrame frame;
    Container con;
    JPanel north, center, south;
    JLabel background, headTag, footTag, nameLabel, passwordLabel, againPasswordLabel;
    JTextField nameField, passwordField, againPasswordField;
    JButton start;
    ImageIcon icon;

    StartScreen()
    {
        frame = new JFrame("My Cashbook - Start");
        con = frame.getContentPane();

        icon = new ImageIcon("C:\\Users\\Sk\\Desktop\\Cashbook\\CashBook App\\src\\Images\\icon.jpg");

        frame.setIconImage(icon.getImage());
        
        northPanel();
        centerPanel();
        southPanel();
        addBackground();

        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed (ActionEvent e)
            {
                User user = new User();
                user.name = nameField.getText();  
                frame.dispose();
                new CostumerListScreen(user, false);
                    
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setResizable(false);
        frame.setVisible(true);
    }


    void addBackground()
    {
        
        ImageIcon bgImage = new ImageIcon("D:\\java\\Cashbook\\CashBook App\\src\\Images\\bgImage.png");
        background = new JLabel(bgImage);
        
        con.setBackground(null);
        con.add(background);
        
    }

    void northPanel()
    {
        JPanel north = new JPanel();
        north.setLayout(null);
        north.setBounds(10, 0, 360, 50);
        north.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(45, 94, 131)));
        north.setBackground(new Color(251, 253, 236));

        headTag = new JLabel("Start");
        headTag.setForeground(new Color(45, 94, 131));
        headTag.setFont(new Font(Font.SERIF, Font.BOLD, 25));
        headTag.setBounds(0, 10, 140, 30);

        north.add(headTag);

        con.add(north);
    }

    void centerPanel()
    {
        center = new JPanel();
        center.setLayout(null);
        center.setBounds(0, 50, 400, 280);
        center.setBackground(new Color(251, 253, 236));

        nameLabel = new JLabel("Nick Name");
        nameLabel.setFont(new Font(Font.SERIF, Font.PLAIN, 15));
        nameLabel.setBounds(95, 50, 180, 30);

        nameField = new JTextField(25);
        nameField.setText("User");
        nameField.setFont(new Font(Font.SERIF, Font.PLAIN, 15));
        nameField.setBorder(BorderFactory.createLineBorder(null, 1, true));
        nameField.setBounds(95, 80, 180, 30);

        start = new JButton("Start");
        start.setFont(new Font(Font.SERIF, Font.BOLD, 18));
        start.setBounds(120, 180, 120, 30);
        start.setBackground(null);
        start.setBorder(BorderFactory.createLineBorder(new Color(45, 94, 131), 1, true));

        center.add(nameLabel); center.add(nameField);
        center.add(start);

        con.add(center);
    }

    void southPanel()
    {
        south = new JPanel();
        south.setLayout(null);
        south.setBounds(0, 470, 400, 100);
        south.setBackground(new Color(251, 253, 236));
       

        footTag = new JLabel("My CashBook App");
        footTag.setBounds(85, 10, 250, 40);
        footTag.setForeground(new Color(45, 94, 131));
        footTag.setFont(new Font(Font.SERIF, Font.BOLD, 25));

        south.add(footTag);

        con.add(south);

    }
    
    
}