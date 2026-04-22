
package Round2;

import javax.swing.*;
import java.time.Year;

public class AgeFrame extends JFrame {
    public AgeFrame() {
        setTitle("Tính tuổi");
        setSize(300,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Tính");
        JLabel kq = new JLabel();

        t.setBounds(50,20,200,25);
        btn.setBounds(100,60,80,25);
        kq.setBounds(20,100,250,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            try {
                int y = Integer.parseInt(t.getText());
                if(y < 0) { kq.setText("Nhập sai"); return; }

                int age = Year.now().getValue() - y;
                kq.setText(age + " tuổi");
            } catch(Exception ex){ kq.setText("Lỗi"); }
        });

        setVisible(true);
    }
}