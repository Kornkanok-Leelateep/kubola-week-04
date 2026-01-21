import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Lab_04_5 {
    static int n1 = (int)(Math.random() * 101);
    static int n2 = (int)(Math.random() * 101);
    
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(400,300);
        f.setTitle("Let's get fun with Math");

        JPanel p1 = new JPanel();
        JLabel Title = new JLabel("Let's get fun with Math");
        p1.add(Title);
        
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        p2.add(new JLabel("" + n1));
        p2.add(new JLabel(" + "));
        p2.add(new JLabel("" + n2));
        p2.add(new JLabel(" + "));
        
        JTextField ans = new JTextField(5);
        p2.add(ans);
        
        JButton click = new JButton("send");
        p2.add(click);
        
        click.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String userStr = ans.getText();
                    int userAns = Integer.parseInt(userStr);
                    
                    int correctAns = n1 + n2;
                    
                    if(userAns == correctAns) {
                        JOptionPane.showMessageDialog(f, "Correct !");
                    } else {
                        JOptionPane.showMessageDialog(f, "Wrong !");
                    }
                }catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Wrong Again");
                }
            }
        });
        f.add(p1, BorderLayout.NORTH);
        f.add(p2, BorderLayout.CENTER);
        f.setVisible(true);
    }
}
