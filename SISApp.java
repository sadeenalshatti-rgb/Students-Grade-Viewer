package com.mycompan.sisproject;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SISApp extends JFrame {

    private ArrayList<GradeStudent> students = new ArrayList<>();
    private JTextField txtId, txtName, txtMajor, txtGpa, txtSearchId;
    private JTextArea txtOutput;

    public SISApp() {
        setTitle("Student Grade Viewer - Amman Al Ahliyya University");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("Student ID:");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 55, 100, 25);
        add(lblName);

        JLabel lblMajor = new JLabel("Major:");
        lblMajor.setBounds(20, 90, 100, 25);
        add(lblMajor);

        JLabel lblGpa = new JLabel("GPA (0-100):");
        lblGpa.setBounds(20, 125, 100, 25);
        add(lblGpa);

        txtId = new JTextField();
        txtId.setBounds(130, 20, 150, 25);
        add(txtId);

        txtName = new JTextField();
        txtName.setBounds(130, 55, 150, 25);
        add(txtName);

        txtMajor = new JTextField();
        txtMajor.setBounds(130, 90, 150, 25);
        add(txtMajor);

        txtGpa = new JTextField();
        txtGpa.setBounds(130, 125, 150, 25);
        add(txtGpa);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 165, 80, 30);
        add(btnAdd);

        JButton btnView = new JButton("View All");
        btnView.setBounds(110, 165, 90, 30);
        add(btnView);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(210, 165, 80, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(300, 165, 80, 30);
        add(btnDelete);

        JLabel lblSearch = new JLabel("Search ID:");
        lblSearch.setBounds(20, 210, 100, 25);
        add(lblSearch);

        txtSearchId = new JTextField();
        txtSearchId.setBounds(130, 210, 150, 25);
        add(txtSearchId);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(290, 210, 80, 30);
        add(btnSearch);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtOutput);
        scroll.setBounds(20, 255, 550, 220);
        add(scroll);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllStudents();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateStudent();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteStudent();
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchStudent();
            }
        });

        setVisible(true);
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String major = txtMajor.getText();
            double gpa = Double.parseDouble(txtGpa.getText());
            GradeStudent s = new GradeStudent(id, name, major, gpa);
            students.add(s);
            txtOutput.setText("Student added!\n" + s.toString());
            clearFields();
        } catch (Exception ex) {
            txtOutput.setText("Error: Please check your input!");
        }
    }

    private void viewAllStudents() {
        if (students.isEmpty()) {
            txtOutput.setText("No students found.");
            return;
        }
        StringBuilder sb = new StringBuilder("=== All Students ===\n");
        for (GradeStudent s : students) {
            sb.append(s.toString()).append("\n");
        }
        txtOutput.setText(sb.toString());
    }

    private void searchStudent() {
        try {
            int searchId = Integer.parseInt(txtSearchId.getText());
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == searchId) {
                    txtOutput.setText("Student Found!\n" + 
                                     students.get(i).toString());
                    return;
                }
            }
            txtOutput.setText("Student with ID " + searchId + " not found.");
        } catch (Exception ex) {
            txtOutput.setText("Error: Enter a valid ID!");
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == id) {
                    students.get(i).setName(txtName.getText());
                    students.get(i).setMajor(txtMajor.getText());
                    students.get(i).setGpa(
                        Double.parseDouble(txtGpa.getText()));
                    txtOutput.setText("Student updated!\n" + 
                                     students.get(i).toString());
                    clearFields();
                    return;
                }
            }
            txtOutput.setText("Student not found!");
        } catch (Exception ex) {
            txtOutput.setText("Error: Please check your input!");
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == id) {
                    students.remove(i);
                    txtOutput.setText("Student deleted successfully!");
                    clearFields();
                    return;
                }
            }
            txtOutput.setText("Student not found!");
        } catch (Exception ex) {
            txtOutput.setText("Error: Enter a valid ID!");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtMajor.setText("");
        txtGpa.setText("");
    }

    public static void main(String[] args) {
        new SISApp();
    }
}