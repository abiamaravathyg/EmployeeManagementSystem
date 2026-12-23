
package com.employee.main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

public class EmployeeGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color background = new Color(20, 27, 45);
    private final Color panelColor = new Color(30, 40, 62);
    private final Color blue = new Color(55, 125, 255);
    private final Color white = new Color(240, 243, 250);
    private final Color muted = new Color(165, 175, 195);

    private JTextField idField, nameField, ageField;
    private JTextField departmentField, salaryField, emailField;

    private JTable table;
    private DefaultTableModel model;

    private final EmployeeDAO dao = new EmployeeDAO();

    public EmployeeGUI() {

        setTitle("Employee Management System");
        setSize(1050, 700);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Heading
        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(white);

        JLabel subtitle = new JLabel("Manage your employee records easily");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(muted);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        headingPanel.setBackground(background);
        headingPanel.add(heading);
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        // Employee form
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 12, 15));
        formPanel.setBackground(panelColor);
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        idField = createField();
        nameField = createField();
        ageField = createField();
        departmentField = createField();
        salaryField = createField();
        emailField = createField();

        addFormField(formPanel, "Employee ID", idField);
        addFormField(formPanel, "Employee Name", nameField);
        addFormField(formPanel, "Age", ageField);
        addFormField(formPanel, "Department", departmentField);
        addFormField(formPanel, "Salary", salaryField);
        addFormField(formPanel, "Email", emailField);

        // Buttons
        JButton addButton = createButton("ADD", new Color(35, 160, 110));
        JButton viewButton = createButton("VIEW", blue);
        JButton updateButton = createButton("UPDATE", new Color(210, 145, 45));
        JButton deleteButton = createButton("DELETE", new Color(210, 65, 75));
        JButton clearButton = createButton("CLEAR", new Color(90, 105, 130));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(background);
        buttonPanel.setBorder(new EmptyBorder(15, 0, 5, 0));

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(background);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Employee table
        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Age", "Department", "Salary", "Email"}, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setBackground(panelColor);
        table.setForeground(white);
        table.setSelectionBackground(blue);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(55, 65, 85));
        table.setFillsViewportHeight(true);

        table.getTableHeader().setBackground(new Color(43, 58, 85));
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(panelColor);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(55, 65, 85)));

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(background);

        JLabel tableHeading = new JLabel("EMPLOYEE RECORDS");
        tableHeading.setFont(new Font("Arial", Font.BOLD, 17));
        tableHeading.setForeground(white);

        tablePanel.add(tableHeading, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setBackground(background);
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Button actions
        addButton.addActionListener(e -> addEmployee());
        viewButton.addActionListener(e -> loadEmployees());
        updateButton.addActionListener(e -> updateEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        clearButton.addActionListener(e -> clearFields());

        // Select a table row to fill the form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();

                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                ageField.setText(model.getValueAt(row, 2).toString());
                departmentField.setText(model.getValueAt(row, 3).toString());
                salaryField.setText(model.getValueAt(row, 4).toString());
                emailField.setText(model.getValueAt(row, 5).toString());
            }
        });

        loadEmployees();
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(43, 55, 78));
        field.setForeground(white);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 80, 110)),
                new EmptyBorder(7, 8, 7, 8)));
        return field;
    }

    private void addFormField(JPanel panel, String label, JTextField field) {
        JLabel text = new JLabel(label);
        text.setForeground(muted);
        text.setFont(new Font("Arial", Font.BOLD, 12));

        panel.add(text);
        panel.add(field);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 18, 10, 18));
        button.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    private Employee readForm() {
        Employee emp = new Employee();

        emp.setName(nameField.getText().trim());
        emp.setAge(Integer.parseInt(ageField.getText().trim()));
        emp.setDepartment(departmentField.getText().trim());
        emp.setSalary(Double.parseDouble(salaryField.getText().trim()));
        emp.setEmail(emailField.getText().trim());

        if (emp.getName().isEmpty()
                || emp.getDepartment().isEmpty()
                || emp.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Please fill all fields.");
        }

        return emp;
    }

    private void addEmployee() {
        try {
            Employee emp = readForm();
            dao.addEmployee(emp);

            JOptionPane.showMessageDialog(this, "Employee added!");
            loadEmployees();
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid employee details.");
        }
    }

    private void loadEmployees() {
        model.setRowCount(0);

        List<Employee> employees = dao.getAllEmployees();

        for (Employee emp : employees) {
            model.addRow(new Object[]{
                emp.getId(),
                emp.getName(),
                emp.getAge(),
                emp.getDepartment(),
                emp.getSalary(),
                emp.getEmail()
            });
        }
    }

    private void updateEmployee() {
        try {
            int id = Integer.parseInt(idField.getText().trim());

            Employee emp = readForm();
            emp.setId(id);

            dao.updateEmployee(emp);

            JOptionPane.showMessageDialog(this, "Employee updated!");
            loadEmployees();
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid employee details and ID.");
        }
    }

    private void deleteEmployee() {
        try {
            int id = Integer.parseInt(idField.getText().trim());

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this employee?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                dao.deleteEmployee(id);
                JOptionPane.showMessageDialog(this, "Employee deleted!");
                loadEmployees();
                clearFields();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid employee ID.");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        departmentField.setText("");
        salaryField.setText("");
        emailField.setText("");
        table.clearSelection();
    }
}
