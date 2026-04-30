package vaishnavim;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DataUsageUI {

    private JFrame frame;
    private JTextField mobileField, dataField, idField;
    private JTable table;
    private DefaultTableModel model;

    private DataUsageDAO dao;
    private DataUsageService service;

    public DataUsageUI() {

        try {
            dao = new DataUsageDAOImpl();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DB Connection Failed ❌");
        }

        service = new DataUsageService();

        frame = new JFrame("Data Usage System");
        frame.setSize(750, 500);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🔹 Input fields
        frame.add(new JLabel("Mobile No:"));
        mobileField = new JTextField(10);
        frame.add(mobileField);

        frame.add(new JLabel("Data Used (GB):"));
        dataField = new JTextField(5);
        frame.add(dataField);

        JButton addBtn = new JButton("Add Usage");
        frame.add(addBtn);

        // 🔹 Pay bill
        frame.add(new JLabel("ID:"));
        idField = new JTextField(5);
        frame.add(idField);

        JButton payBtn = new JButton("Pay Bill");
        frame.add(payBtn);

        JButton viewBtn = new JButton("View Data");
        frame.add(viewBtn);

        // 🔹 Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "ID", "Mobile", "Data Used", "Extra Charge", "Status"
        });

        table = new JTable(model);
        JScrollPane pane = new JScrollPane(table);
        pane.setPreferredSize(new Dimension(700, 250));
        frame.add(pane);

        // ✅ Add Usage
        addBtn.addActionListener(e -> {
            try {
                DataUsageDTO dto = new DataUsageDTO();

                dto.setMobileNo(mobileField.getText());
                dto.setDataUsed(Double.parseDouble(dataField.getText()));

                service.calculateCharge(dto);
                dao.addUsage(dto);

                JOptionPane.showMessageDialog(frame, "Added Successfully ✅");

                mobileField.setText("");
                dataField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input ❌");
            }
        });

        // ✅ View Data
        viewBtn.addActionListener(e -> loadTable());

        // ✅ Pay Bill
        payBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                dao.payBill(id);

                JOptionPane.showMessageDialog(frame, "Bill Paid ✅");
                loadTable();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid ID ❌");
            }
        });

        frame.setVisible(true);
    }

    // 🔹 Load data from DB
    private void loadTable() {
        try {
            model.setRowCount(0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/data_db",
                    "root",
                    "Vaishnavi@15"
            );

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM data_usage");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("mobile_no"),
                        rs.getDouble("data_used"),
                        rs.getDouble("extra_charge"),
                        rs.getString("payment_status")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new DataUsageUI();   // ✅ simple and correct
    }
}