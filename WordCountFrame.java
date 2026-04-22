package Round2;

import javax.swing.*;

public class WordCountFrame extends JFrame {
    public WordCountFrame() {
        setTitle("Đếm từ");
        setSize(350,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Đếm");
        JLabel kq = new JLabel();

        t.setBounds(20,20,300,25);
        btn.setBounds(120,60,80,25);
        kq.setBounds(20,100,300,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            String s = t.getText().trim();
            if(s.isEmpty()) kq.setText("0 từ");
            else kq.setText(s.split("\\s+").length + " từ");
        });

        setVisible(true);
    }
}
