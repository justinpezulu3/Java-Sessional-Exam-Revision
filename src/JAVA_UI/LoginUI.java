package JAVA_UI;
import javax.swing.*;
import java.awt.event.*;

public class LoginUI {
    public static void main(String[] args){
        JFrame frame = new JFrame("Login Form");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel userLabel = new JLabel("Username: ");
        userLabel.setBounds(20, 20, 80, 25);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(20, 60, 80, 25);
        frame.add(userField);

        JLabel passLabel = new JLabel();
        passLabel.setBounds(20, 60, 80, 25);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField("Password: ");
        passField.setBounds(100, 60, 150, 25);
        frame.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 100, 80, 30);
        frame.add(loginBtn);

        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(20, 140, 250, 25);
        frame.add(resultLabel);

        //Event Handling
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = new String(passField.getPassword());
                if (user.equals("Justin Pezulu") && pass.equals("12733712")) {
                    resultLabel.setText("Login successful.");

                }else{
                    resultLabel.setText("Invalid Credentials.");
                }
            }
        });
        frame.setVisible(true);
    }
}
