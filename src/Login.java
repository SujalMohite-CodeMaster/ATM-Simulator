import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JButton login , register , clear;
    JTextField cardTextFeild;
    JPasswordField pinTextFeild;
    Login(){
        setSize(800,480);

        // Adding the logo image on the frame .
        setLocation(350,225);
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70,15,100,100);
        add(label);

        // adding the text on frame
        JLabel text = new JLabel("WELCOME TO ATM");
        text.setBounds(200,15,400,80);
        text.setFont(new Font("Osward" , Font.BOLD,38));
        add(text);

        // adding card number
        JLabel card = new JLabel("ENTER CARD NO:");
        card.setBounds(70,150,300,50);
        card.setFont(new Font("Osward" , Font.BOLD,30));
        add(card);

        // adding card text field
        cardTextFeild = new JTextField();
        cardTextFeild.setBounds(380,150,300,50);
        add(cardTextFeild);

        // adding pin
        JLabel pin = new JLabel("ENTER PIN:");
        pin.setBounds(70,240,300,50);
        pin.setFont(new Font("Osward" , Font.BOLD,30));
        add(pin);

        pinTextFeild = new JPasswordField();
        pinTextFeild.setBounds(380,240,300,50);
        add(pinTextFeild);

        // adding buttons signin , signup , clear
        login = new JButton("SIGN IN");
        login.setBounds(70,340,100,50);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Osward",Font.PLAIN,16));
        login.addActionListener(this);
        add(login);

        register = new JButton("SIGN UP");
        register.setBounds(300,340,100,50);
        register.setBackground(Color.BLACK);
        register.setForeground(Color.WHITE);
        register.setFont(new Font("Osward",Font.PLAIN,16));
        add(register);

        clear = new JButton("CLEAR");
        clear.setBounds(530,340,100,50);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setFont(new Font("Osward",Font.PLAIN,16));
        clear.addActionListener(this);
        add(clear);



        getContentPane().setBackground(Color.white);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource().equals(clear)){
            cardTextFeild.setText("");
            pinTextFeild.setText("");
        }
    }

    public static void main(String[] args) {
        new Login();
    }

}
