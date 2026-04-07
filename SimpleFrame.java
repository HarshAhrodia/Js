import javax.swing.*;

public class SimpleFrame {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple Frame");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        frame.add(new JLabel("Label 1:") {{
            setBounds(20, 20, 80, 25);
        }});
        frame.add(new JLabel("Label 2:") {{
            setBounds(20, 60, 80, 25);
        }});

        frame.add(new JTextField() {{
            setBounds(100, 20, 150, 25);
        }});
        frame.add(new JTextField() {{
            setBounds(100, 60, 150, 25);
        }});

        frame.add(new JButton("Submit") {{
            setBounds(100, 100, 100, 30);
        }});

        frame.setVisible(true);
    }
}