import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;



public class StudentManagementSystem extends JFrame implements ActionListener{
    
    private JTextField idField, nameField, courseField, gradeField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable table;
    private DefaultTableModel model;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout
        setLayout(new BorderLayout(10, 10));

      
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        formPanel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        formPanel.add(courseField);

        formPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        formPanel.add(gradeField);

        // Buttons
        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.add(buttonPanel);

        add(formPanel, BorderLayout.NORTH);

       
        String[] columnNames = {"Student ID", "Name", "Course", "Grade"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Button Actions 
        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);

        // Table click to load data
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();
                idField.setText(model.getValueAt(i, 0).toString());
                nameField.setText(model.getValueAt(i, 1).toString());
                courseField.setText(model.getValueAt(i, 2).toString());
                gradeField.setText(model.getValueAt(i, 3).toString());
            }
        });

        setVisible(true);
    }

   
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addStudent();
        } else if (e.getSource() == updateButton) {
            updateStudent();
        } else if (e.getSource() == deleteButton) {
            deleteStudent();
        } else if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    private void addStudent() {
        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                courseField.getText().isEmpty() || gradeField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Vector<String> row = new Vector<>();
        row.add(idField.getText());
        row.add(nameField.getText());
        row.add(courseField.getText());
        row.add(gradeField.getText());
        model.addRow(row);
        clearFields();
    }

    private void updateStudent() {
        int i = table.getSelectedRow();
        if (i >= 0) {
            model.setValueAt(idField.getText(), i, 0);
            model.setValueAt(nameField.getText(), i, 1);
            model.setValueAt(courseField.getText(), i, 2);
            model.setValueAt(gradeField.getText(), i, 3);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a student to update!");
        }
    }

    private void deleteStudent() {
        int i = table.getSelectedRow();
        if (i >= 0) {
            model.removeRow(i);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a student to delete!");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        gradeField.setText("");
        table.clearSelection();
    }

    
    public static void main(String args[]){
        
        new StudentManagementSystem();
    }
    
}
