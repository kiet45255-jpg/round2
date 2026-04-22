package Round2;

import javax.swing.*;

public class FibonacciFrame extends JFrame {
    public FibonacciFrame() {
        setTitle("Fibonacci");
        setSize(300,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("In");
        JLabel kq = new JLabel();

        t.setBounds(50,20,200,25);
        btn.setBounds(100,60,80,25);
        kq.setBounds(20,100,250,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            try {
                int n = Integer.parseInt(t.getText());
                if(n < 0) { kq.setText("Nhập sai"); return; }

                String s="";
                int a=1,b=1;
                for(int i=0;i<n;i++){
                    s += a + " ";
                    int c=a+b; a=b; b=c;
                }
                kq.setText(s);
            } catch(Exception ex){ kq.setText("Lỗi"); }
        });

        setVisible(true);
    }
}