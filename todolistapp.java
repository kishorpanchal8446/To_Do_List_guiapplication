import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame implements ActionListener {

    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField taskField;
    private JButton addButton, doneButton, deleteButton;

    public Main() {
        setTitle("To-Do List Application");
        setSize(560, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        topPanel.add(new JLabel("Task:"));
        taskField = new JTextField(18);
        addButton = new JButton("Add");
        topPanel.add(taskField);
        topPanel.add(addButton);
        add(topPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Student Info"),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        rightPanel.add(new JLabel("Name: Kishor Panchal"));
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(new JLabel("Roll No: IT2311"));
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(new JLabel("Div: C"));
        add(rightPanel, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        doneButton = new JButton("Mark Done");
        deleteButton = new JButton("Delete");
        bottomPanel.add(doneButton);
        bottomPanel.add(deleteButton);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(this);
        taskField.addActionListener(this);
        doneButton.addActionListener(this);
        deleteButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton || e.getSource() == taskField) {
            String task = taskField.getText().trim();
            if (task.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a task!");
            } else {
                listModel.addElement(task);
                taskField.setText("");
            }
        } else if (e.getSource() == doneButton) {
            int index = taskList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a task to mark as done.");
            } else {
                String current = listModel.getElementAt(index);
                if (!current.startsWith("[Done] ")) {
                    listModel.set(index, "[Done] " + current);
                }
            }
        } else if (e.getSource() == deleteButton) {
            int index = taskList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a task to delete.");
            } else {
                listModel.remove(index);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Main().setVisible(true);
            }
        });
    }
}