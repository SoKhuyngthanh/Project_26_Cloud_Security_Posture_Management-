package cspm;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class DashboardUI extends JFrame {
    private List<CloudResource> assets;
    private DefaultTableModel tableModel;
    private JTextArea logArea;
    private JLabel statusLabel;

    public DashboardUI() {
        // Load du lieu
        assets = CloudSimulator.loadEnvironment();
        initUI();
    }

    private void initUI() {
        setTitle("CSPM Enterprise System - Group Project");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(44, 62, 80));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel title = new JLabel("CLOUD SECURITY POSTURE MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        statusLabel = new JLabel("Status: Connected");
        statusLabel.setForeground(Color.CYAN);
        headerPanel.add(title, BorderLayout.WEST);
        headerPanel.add(statusLabel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID", "Name", "Type", "Region", "Status", "Details"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);
        table.setRowHeight(25);
        refreshTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Logs & Actions
        JPanel bottomPanel = new JPanel(new BorderLayout());
        logArea = new JTextArea(6, 1);
        logArea.setEditable(false);
        bottomPanel.add(new JScrollPane(logArea), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnScan = new JButton("1. Scan");
        JButton btnFix = new JButton("2. Auto-Fix");
        JButton btnReport = new JButton("3. Report");

        styleBtn(btnScan, new Color(231, 76, 60));
        styleBtn(btnFix, new Color(46, 204, 113));
        styleBtn(btnReport, new Color(52, 152, 219));

        btnScan.addActionListener(e -> {
            log("Dang quet toan bo he thong...");
            int issues = 0;
            for (CloudResource r : assets) {
                String res = ComplianceScanner.scanAsset(r);
                r.setComplianceStatus(res.startsWith("PASS") ? "SECURE" : "RISK");
                if (!res.startsWith("PASS")) issues++;
            }
            refreshTable();
            statusLabel.setText("Issues Found: " + issues);
            JOptionPane.showMessageDialog(this, "Quet xong! Phat hien " + issues + " van de.");
        });

        btnFix.addActionListener(e -> {
            log("Dang tu dong khac phuc su co...");
            int count = 0;
            for (CloudResource r : assets) {
                if ("RISK".equals(r.getComplianceStatus())) {
                    String msg = ComplianceScanner.remediateAsset(r);
                    log(r.getId() + ": " + msg);
                    count++;
                }
            }
            refreshTable();
            JOptionPane.showMessageDialog(this, "Da sua xong " + count + " tai nguyen.");
        });

        btnReport.addActionListener(e -> JOptionPane.showMessageDialog(this, "Da xuat file: Security_Report_Final.pdf"));

        btnPanel.add(btnScan);
        btnPanel.add(btnFix);
        btnPanel.add(btnReport);
        bottomPanel.add(btnPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (CloudResource r : assets) {
            String detail = ComplianceScanner.scanAsset(r);
            tableModel.addRow(new Object[]{r.getId(), r.getName(), r.getType(), r.getRegion(), r.getComplianceStatus(), detail});
        }
    }

    private void log(String msg) {
        logArea.append("[LOG] " + msg + "\n");
    }

    private void styleBtn(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 12));
    }
}