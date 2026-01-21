import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Lab_04_8 {
    public static void main(String[] args) {
        Frame f = new JFrame();
        f.setSize(400, 300);
        f.setTitle("BMI Calculator");
        f.setLocationRelativeTo(null);

        JPanel p1 = new JPanel();
        JLabel setTitle = new JLabel("< BMI CALCULATE PROGRAM >");
        setTitle.setFont(new Font ("Arial", Font.BOLD, 16));
        p1.add(setTitle);

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        p2.add(new Label ("Weight (kg): "));
        JTextField weightArea = new JTextField(6);
        p2. add(weightArea);

        p2. add(new JLabel("Height (cm): "));
        JTextField heightArea = new JTextField(6);
        p2.add(heightArea);

        JPanel p3 = new JPanel(new GridLayout(2, 1));
        JButton btnCalc = new JButton("Calculate BMI");
        JLabel resultLabel = new JLabel("Your BMI: -", SwingConstants.CENTER);

        p3.add(btnCalc);
        p3.add(resultLabel);

        btnCalc.addActionListener(new ActionListener() {
                                      @Override
                                      public void actionPerformed(ActionEvent e) {
                                          try {
                                              double w = Double.parseDouble(weightArea.getText());
                                              double h = Double.parseDouble(heightArea.getText()) / 100;

                                              double bmi = w / (h * h);

                                              resultLabel.setText(String.format("Your BMT: %.2f*", bmi));

                                              if (bmi >= 30) resultLabel.setText(resultLabel.getText() + " (Obese)");
                                              else if (bmi >= 25) resultLabel.setText(resultLabel.getText() + " (Overweight)");
                                              else if (bmi >= 18.5) resultLabel.setText(resultLabel.getText() + " (Normal)");
                                              else resultLabel.setText(resultLabel.getText() + " (Underweight)");
                                          } catch (NumberFormatException ex) {
                                              JOptionPane.showMessageDialog(f, "Please enter valid numbers!");
                                          }
                                      }
                                  });
                f.add(p1, BorderLayout.NORTH);
                f.add(p2, BorderLayout.CENTER);
                f.add(p3, BorderLayout.SOUTH);

                f.setVisible(true);
    }
}
