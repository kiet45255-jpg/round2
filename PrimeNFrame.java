
package Round2;

import javax.swing.*;

public class PrimeNFrame extends JFrame {
    public PrimeNFrame() {
        setTitle("n số nguyên tố");
        setSize(350,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("In");
        JLabel kq = new JLabel();

        t.setBounds(20,20,200,25);
        btn.setBounds(230,20,80,25);
        kq.setBounds(20,80,300,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            int n = Integer.parseInt(t.getText());
            int count=0, num=2;
            String s="";

            while(count<n){
                if(isPrime(num)){
                    s += num + " ";
                    count++;
                }
                num++;
            }
            kq.setText(s);
        });

        setVisible(true);
    }

    private boolean isPrime(int n){
        for(int i=2;i<=Math.sqrt(n);i++)
            if(n%i==0) return false;
        return n>1;
    }
}
