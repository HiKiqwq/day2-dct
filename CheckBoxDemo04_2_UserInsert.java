package day2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class CheckBoxDemo04_2_UserInsert {
    public static void main(String[] args) {
        JFrame frame = new JFrame("用户注册");
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null); // 窗口居中显示
        // 顶部面板：标题与提示文字
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("请选择你感兴趣的编程语言："));
        // 中间面板：复选框区域
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 1, 10, 10));

        JCheckBox javaCheckBox = new JCheckBox("Java");
        JCheckBox pythonCheckBox = new JCheckBox("Python");
        JCheckBox cppCheckBox = new JCheckBox("C++");

        centerPanel.add(javaCheckBox);
        centerPanel.add(pythonCheckBox);
        centerPanel.add(cppCheckBox);
        // 底部面板：按钮与结果展示
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout());

        JButton confirmButton = new JButton("确认");
        JLabel resultLabel = new JLabel("已选项目：");

        bottomPanel.add(confirmButton);
        bottomPanel.add(resultLabel);
        // 将面板添加到窗口
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        // 按钮点击事件处理
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder selectedItems = new StringBuilder("已选项目：");
                boolean isSelected = false;

                if (javaCheckBox.isSelected()) {
                    selectedItems.append("Java ");
                    isSelected = true;
                }
                if (pythonCheckBox.isSelected()) {
                    selectedItems.append("Python ");
                    isSelected = true;
                }
                if (cppCheckBox.isSelected()) {
                    selectedItems.append("C++ ");
                    isSelected = true;
                }

                if (!isSelected) {
                    selectedItems.append("暂无选中项");
                }

                resultLabel.setText(selectedItems.toString());
            }
        });
        frame.setVisible(true);
    }
}