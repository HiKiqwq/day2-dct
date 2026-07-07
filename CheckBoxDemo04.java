package day2;
import javax.swing.*;
public class CheckBoxDemo04 {
    public static void main(String[] args) {
         JFrame frame = new JFrame("复选框");
         JPanel panel = new JPanel();
         panel.add(new JCheckBox("java"));
         panel.add(new JCheckBox("Python"));
         panel.add(new JCheckBox("C++"));
         panel.add(new JCheckBox("Valorant"));
         panel.add(new JCheckBox("CS；GO"));
         frame.add(panel);
         frame.setSize(300,150);
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setVisible(true);
    }
}
