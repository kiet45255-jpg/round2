
package Round2;

import javax.swing.*;

public class Count2Frame extends JFrame {
    public Count2Frame() {
        setTitle("Đếm số 2");
        setSize(300,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Đếm");
        JLabel kq = new JLabel();

        t.setBounds(50,20,200,25);
        btn.setBounds(100,60,80,25);
        kq.setBounds(20,100,250,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            String s = t.getText();
            int count=0;
            for(char c: s.toCharArray())
                if(c=='2') count++;
            kq.setText("Có " + count + " số 2");
        });

        setVisible(true);
    }
}
