package day2;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
public class CheckBoxDemo04_3_UserDelete {
    public static void main(String[] args) {
        JFrame frame = new JFrame("会员管理系统");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));
        // 准备会员数据（共10人）
        String[] columns = {"选择", "会员编号", "姓名", "邮箱", "手机号码"};
        Object[][] data = new Object[10][5];

        String[] names = {"金哲秀", "李英熙", "朴敏秀", "郑智媛", "崔贤宇",
                "姜书妍", "赵敏俊", "尹书贤", "张道贤", "林夏恩"};
        String[] emails = {"kim@email.com", "lee@email.com", "park@email.com", "jung@email.com", "choi@email.com",
                "kang@email.com", "cho@email.com", "yoon@email.com", "jang@email.com", "lim@email.com"};
        String[] phones = {"010-1111-1111", "010-2222-2222", "010-3333-3333", "010-4444-4444", "010-5555-5555",
                "010-6666-6666", "010-7777-7777", "010-8888-8888", "010-9999-9999", "010-0000-0000"};

        for (int i = 0; i < 10; i++) {
            data[i][0] = Boolean.FALSE;  // 选择复选框初始值
            data[i][1] = i + 1;          // 会员编号
            data[i][2] = names[i];
            data[i][3] = emails[i];
            data[i][4] = phones[i];
        }
        // 创建表格模型（支持复选框）
        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 0 ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0; // 仅选择列可编辑
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.getTableHeader().setReorderingAllowed(false);

        // 将表格放入滚动面板
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("会员列表"));
        // 顶部面板：标题与功能按钮
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JLabel titleLabel = new JLabel("会员管理系统");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        topPanel.add(titleLabel);
        // 底部面板：全选、删除按钮
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JCheckBox selectAllCheckBox = new JCheckBox("全选");
        selectAllCheckBox.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        JButton deleteButton = new JButton("删除选中会员");
        deleteButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        deleteButton.setBackground(new Color(255, 80, 80));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        JButton deleteAllButton = new JButton("全部删除");
        deleteAllButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        deleteAllButton.setBackground(new Color(200, 50, 50));
        deleteAllButton.setForeground(Color.WHITE);
        deleteAllButton.setFocusPainted(false);
        bottomPanel.add(selectAllCheckBox);
        bottomPanel.add(deleteButton);
        bottomPanel.add(deleteAllButton);
        // 全选复选框事件
        selectAllCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isSelected = selectAllCheckBox.isSelected();
                for (int i = 0; i < model.getRowCount(); i++) {
                    model.setValueAt(isSelected, i, 0);
                }
            }
        });
        // 删除选中会员按钮事件
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedCount = 0;
                for (int i = model.getRowCount() - 1; i >= 0; i--) {
                    if ((Boolean) model.getValueAt(i, 0)) {
                        model.removeRow(i);
                        selectedCount++;
                    }
                }

                if (selectedCount > 0) {
                    JOptionPane.showMessageDialog(frame,
                            selectedCount + "名会员已被删除。",
                            "删除完成",
                            JOptionPane.INFORMATION_MESSAGE);

                    // 取消全选勾选
                    selectAllCheckBox.setSelected(false);

                    // 删除后无剩余会员则弹窗提示
                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(frame,
                                "所有会员已全部删除。",
                                "提示",
                                JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "请选择需要删除的会员。",
                            "选择错误",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        // 全部删除按钮事件
        deleteAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int rowCount = model.getRowCount();
                if (rowCount == 0) {
                    JOptionPane.showMessageDialog(frame,
                            "暂无可删除的会员。",
                            "提示",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(frame,
                        "确定要删除全部" + rowCount + "名会员吗？",
                        "确认全部删除",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    model.setRowCount(0); // 清空所有行
                    selectAllCheckBox.setSelected(false);
                    JOptionPane.showMessageDialog(frame,
                            "所有会员已全部删除。",
                            "删除完成",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        // 窗口添加组件
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}