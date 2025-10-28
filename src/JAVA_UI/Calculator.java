package JAVA_UI;
import javax.swing.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args){
        JFrame frame = new JFrame("Calculator");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JTextField num1 = new JTextField();
        num1.setBounds(50,30,100,30);
        frame.add(num1);

        JTextField num2 = new JTextField();
        num2.setBounds(200, 30, 100, 30);
        frame.add(num2);

        JLabel result = new JLabel("Result: ");
        result.setBounds(50, 120, 300, 30);
        frame.add(result);

        //Operator Buttons
        JButton addBtn = new JButton("+");
        addBtn.setBounds(50, 80, 50, 30);
        frame.add(addBtn);

        JButton subBtn = new JButton("+");
        subBtn.setBounds(110, 80, 50, 30);
        frame.add(subBtn);

        JButton mulBtn = new JButton("*");
        mulBtn.setBounds(170, 80, 50, 30);
        frame.add(mulBtn);

        JButton divBtn = new JButton("/");
        divBtn.setBounds(230, 80, 50, 30);
        frame.add(divBtn);

        //Event handling

        ActionListener calcAction = e->{
            try{
                double a = Double.parseDouble(num1.getText());
                double b = Double.parseDouble(num2.getText());
                double ans = 0;

                if (e.getSource() == addBtn) ans = a + b;
                else if (e.getSource() == subBtn) ans = a - b;
                else if (e.getSource() == mulBtn) ans = a * b;
                else if (e.getSource() == divBtn) ans = a / b;

                result.setText("Result: " + ans);
                {

                }
                {

                }
                {

                }
                {

                }
            } catch (Exception ex) {
                result.setText("Error: Enter numbers only.");
            }
        };
        addBtn.addActionListener(calcAction);
        subBtn.addActionListener(calcAction);
        mulBtn.addActionListener(calcAction);
        divBtn.addActionListener(calcAction);

        frame.setVisible(true);
    }
}
