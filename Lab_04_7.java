import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Lab_04_7 {
    static int n1, n2, op1, correctAns;
    static int count = 0;
    static int currentQuestion = 1;
    static final int TOTAL_QUESTION = 10;

    public static void main(String[] args) {
        JFrame f = new JFrame("Let's get fun with Math");
        f.setSize(400,200);
        f.setDefaultCloseOperation((JFrame.EXIT_ON_CLOSE));

        JPanel p1 = new JPanel();
        JLabel titleLabel = new JLabel("No. " + currentQuestion + "/" + TOTAL_QUESTION);
        p1.add(titleLabel);

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JLabel questionLabel = new JLabel();
        JTextField ansField = new JTextField(5);
        JButton sendBtn = new JButton("Send");

        p2.add(questionLabel);
        p2.add(new JLabel(" = "));
        p2.add(ansField);
        p2.add(sendBtn);

        generateQuestion(questionLabel);

        sendBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAns = Integer.parseInt(ansField.getText());

                    if(userAns == correctAns) {
                        JOptionPane.showMessageDialog(f, "Correct !");
                        count++;
                    } else {
                        JOptionPane.showMessageDialog(f, "Wrong !");
                    }
                    if (currentQuestion < TOTAL_QUESTION) {
                        currentQuestion++;
                        ansField.setText("");
                        generateQuestion(questionLabel);
                    }else {
                        JOptionPane.showMessageDialog(f, "You got " + count + "/" + TOTAL_QUESTION);
                        System.exit(0);
                    }
                }catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Please enter number");
                }
            }
        });

        f.add(p1, BorderLayout.NORTH);
        f.add(p2, BorderLayout.CENTER);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    public static void generateQuestion(JLabel l1) {
        n1 = (int) (Math.random() * 101);
        n2 = (int) (Math.random() * 101);
        op1 = (int) (Math.random() * 4) + 1;
        String opStr = "";

        switch (op1) {
            case 1: opStr = " + "; correctAns = n1 + n2; break;
            case 2: opStr = " - "; correctAns = n1 - n2; break;
            case 3: opStr = " * "; correctAns = n1 * n2; break;
            case 4:
                if (n2 == 0) n2 = 1;
                opStr = " / ";
                correctAns = n1 / n2;
                break;
        }
        l1.setText(n1 + opStr + n2);
    }
}
