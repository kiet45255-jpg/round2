package Round2;

import javax.swing.*;

public class ReverseFrame extends JFrame {
    public ReverseFrame() {
        setTitle("Đảo số");
        setSize(300,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Đảo");
        JLabel kq = new JLabel();

        t.setBounds(50,20,200,25);
        btn.setBounds(100,60,80,25);
        kq.setBounds(20,100,250,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            String s = t.getText();
            kq.setText(new StringBuilder(s).reverse().toString());
        });

        setVisible(true);
    }
}