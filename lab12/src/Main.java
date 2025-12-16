import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {

    private JTextField radiusField;
    private JTextField angleField;
    private JLabel resultLabel;

    public Main() {
        setTitle("Обчислення площі сектора кола");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Радіус r:"));
        radiusField = new JTextField();
        panel.add(radiusField);

        panel.add(new JLabel("Центральний кут α (градуси):"));
        angleField = new JTextField();
        panel.add(angleField);

        JButton calculateButton = new JButton("Обчислити");
        panel.add(calculateButton);

        resultLabel = new JLabel("Площа: ");
        panel.add(resultLabel);

        add(panel);

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double r = Double.parseDouble(radiusField.getText());
                    double angle = Double.parseDouble(angleField.getText());

                    double area = Math.PI * r * r * angle / 360;
                    resultLabel.setText("Площа: " + String.format("%.2f", area));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Введіть коректні числові значення",
                            "Помилка",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }

    public static void main(String[] args) {
        new Main().setVisible(true);
    }
}
