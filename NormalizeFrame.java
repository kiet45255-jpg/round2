/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Round2;

import javax.swing.*;

public class NormalizeFrame extends JFrame {
    public NormalizeFrame() {
        setTitle("Chuẩn hóa");
        setSize(350,200); setLayout(null);

        JTextField t = new JTextField();
        JButton btn = new JButton("Chuẩn hóa");
        JLabel kq = new JLabel();

        t.setBounds(20,20,300,25);
        btn.setBounds(100,60,120,25);
        kq.setBounds(20,100,300,25);

        add(t); add(btn); add(kq);

        btn.addActionListener(e -> {
            String s = t.getText().trim().toLowerCase();
            String[] w = s.split("\\s+");
            String res="";
            for(String x: w){
                res += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
            }
            kq.setText(res.trim());
        });

        setVisible(true);
    }
}
