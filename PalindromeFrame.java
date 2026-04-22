package Round2;

import javax.swing.*;

public class PalindromeFrame extends JFrame {
    public PalindromeFrame() {
        setTitle("Đối xứng");
        setSize(300,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Kiểm tra");
        JLabel kq = new JLabel();

        t.setBounds(50,20,200,25);
        btn.setBounds(80,60,120,25);
        kq.setBounds(20,100,250,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            String s = t.getText();
            String r = new StringBuilder(s).reverse().toString();
            if(s.equals(r)) kq.setText("Đối xứng");
            else kq.setText("Không đối xứng");
        });

        setVisible(true);
    }
}