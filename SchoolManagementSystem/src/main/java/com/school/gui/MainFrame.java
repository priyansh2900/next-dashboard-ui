package com.school.gui;

import com.school.dao.*;
import com.school.model.*;
import com.school.util.DatabaseConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Main GUI Frame for School Management System
 * Provides a tabbed interface for all school management features
 */
public class MainFrame extends JFrame {
    
    private JTabbedPane tabbedPane;
    
    // DAO instances
    private StudentDAO studentDAO;
    private AttendanceDAO attendanceDAO;
    private TimetableDAO timetableDAO;
    private NotificationDAO notificationDAO;
    
    // GUI Components
    private JTable studentTable;
    private JTable attendanceTable;
    private JTable timetableTable;
    private JTable notificationTable;
    private DefaultTableModel studentTableModel;
    private DefaultTableModel attendanceTableModel;
    private DefaultTableModel timetableTableModel;
    private DefaultTableModel notificationTableModel;
    
    public MainFrame() {
        initializeDAOs();
        initializeGUI();
        loadInitialData();
    }
    
    private void initializeDAOs() {
        studentDAO = new StudentDAO();
        attendanceDAO = new AttendanceDAO();
        timetableDAO = new TimetableDAO();
        notificationDAO = new NotificationDAO();
    }
    
    private void initializeGUI() {
        setTitle("School Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Create menu bar
        createMenuBar();
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("Students", createStudentsPanel());
        tabbedPane.addTab("Student Attendance", createStudentAttendancePanel());
        tabbedPane.addTab("Timetable", createTimetablePanel());
        tabbedPane.addTab("Notifications", createNotificationsPanel());
        tabbedPane.addTab("Results", createResultsPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Create status bar
        createStatusBar();
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        
        // Database Menu
        JMenu dbMenu = new JMenu("Database");
        JMenuItem testConnectionItem = new JMenuItem("Test Connection");
        testConnectionItem.addActionListener(e -> testDatabaseConnection());
        dbMenu.add(testConnectionItem);
        menuBar.add(dbMenu);
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("School Management System Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Dashboard content
        JPanel contentPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        contentPanel.setBorder(new EmptyBorder(30, 0, 0, 0));
        
        // Quick stats panels
        contentPanel.add(createStatPanel("Total Students", "Loading...", Color.BLUE));
        contentPanel.add(createStatPanel("Total Teachers", "Loading...", Color.GREEN));
        contentPanel.add(createStatPanel("Today's Attendance", "Loading...", Color.ORANGE));
        contentPanel.add(createStatPanel("Active Notifications", "Loading...", Color.RED));
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        // Recent notifications
        JPanel notificationPanel = new JPanel(new BorderLayout());
        notificationPanel.setBorder(BorderFactory.createTitledBorder("Recent Notifications"));
        JTextArea notificationArea = new JTextArea(5, 0);
        notificationArea.setEditable(false);
        notificationArea.setText("Loading notifications...");
        notificationPanel.add(new JScrollPane(notificationArea), BorderLayout.CENTER);
        panel.add(notificationPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatPanel(String title, String value, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(color, 2));
        panel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setForeground(color);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valueLabel.setHorizontalAlignment(JLabel.CENTER);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStudentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("Student Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addButton = new JButton("Add Student");
        JButton editButton = new JButton("Edit Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> showAddStudentDialog());
        editButton.addActionListener(e -> editSelectedStudent());
        deleteButton.addActionListener(e -> deleteSelectedStudent());
        refreshButton.addActionListener(e -> loadStudentData());
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchStudents(searchField.getText()));
        
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(buttonPanel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);
        panel.add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columnNames = {"ID", "Name", "Roll Number", "Class", "Gender", "Phone", "Parent Name"};
        studentTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(studentTableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStudentAttendancePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("Student Attendance Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> classCombo = new JComboBox<>(new String[]{"Class 1-A", "Class 2-A", "Class 3-A", "Class 4-A", "Class 5-A"});
        JTextField dateField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")), 10);
        JButton loadButton = new JButton("Load Attendance");
        JButton markAllPresentButton = new JButton("Mark All Present");
        JButton saveButton = new JButton("Save Attendance");
        
        controlPanel.add(new JLabel("Class:"));
        controlPanel.add(classCombo);
        controlPanel.add(new JLabel("Date:"));
        controlPanel.add(dateField);
        controlPanel.add(loadButton);
        controlPanel.add(markAllPresentButton);
        controlPanel.add(saveButton);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Attendance table
        String[] columnNames = {"Roll No", "Student Name", "Status", "Remarks"};
        attendanceTableModel = new DefaultTableModel(columnNames, 0);
        attendanceTable = new JTable(attendanceTableModel);
        
        // Make Status column editable with combo box
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Present", "Absent", "Late", "Excused"});
        attendanceTable.getColumnModel().getColumn(2).setCellEditor(new DefaultCellEditor(statusCombo));
        
        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTimetablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("Class Timetable");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> classCombo = new JComboBox<>(new String[]{"Class 1-A", "Class 2-A", "Class 3-A", "Class 4-A", "Class 5-A"});
        JButton loadButton = new JButton("Load Timetable");
        JButton addButton = new JButton("Add Entry");
        JButton editButton = new JButton("Edit Entry");
        JButton deleteButton = new JButton("Delete Entry");
        
        controlPanel.add(new JLabel("Class:"));
        controlPanel.add(classCombo);
        controlPanel.add(loadButton);
        controlPanel.add(addButton);
        controlPanel.add(editButton);
        controlPanel.add(deleteButton);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Timetable table
        String[] columnNames = {"Day", "Time", "Subject", "Teacher", "Room"};
        timetableTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        timetableTable = new JTable(timetableTableModel);
        timetableTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(timetableTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createNotificationsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("School Notifications");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addButton = new JButton("Add Notification");
        JButton editButton = new JButton("Edit Notification");
        JButton deleteButton = new JButton("Delete Notification");
        JButton refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> showAddNotificationDialog());
        refreshButton.addActionListener(e -> loadNotificationData());
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        panel.add(buttonPanel, BorderLayout.NORTH);
        
        // Notifications table
        String[] columnNames = {"ID", "Title", "Type", "Audience", "Created By", "Created Date", "Status"};
        notificationTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        notificationTable = new JTable(notificationTableModel);
        notificationTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(notificationTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("Student Results");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> classCombo = new JComboBox<>(new String[]{"Class 1-A", "Class 2-A", "Class 3-A", "Class 4-A", "Class 5-A"});
        JComboBox<String> examCombo = new JComboBox<>(new String[]{"Unit Test 1", "Mid Term", "Unit Test 2", "Final Exam"});
        JButton loadButton = new JButton("Load Results");
        JButton addButton = new JButton("Add Result");
        JButton generateReportButton = new JButton("Generate Report");
        
        controlPanel.add(new JLabel("Class:"));
        controlPanel.add(classCombo);
        controlPanel.add(new JLabel("Exam:"));
        controlPanel.add(examCombo);
        controlPanel.add(loadButton);
        controlPanel.add(addButton);
        controlPanel.add(generateReportButton);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Results display area
        JTextArea resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultsArea.setText("Select a class and exam to view results...");
        
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void createStatusBar() {
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBorder(BorderFactory.createLoweredBevelBorder());
        JLabel statusLabel = new JLabel("Ready");
        statusBar.add(statusLabel);
        add(statusBar, BorderLayout.SOUTH);
    }
    
    private void loadInitialData() {
        // Test database connection first
        if (DatabaseConnection.testConnection()) {
            loadStudentData();
            loadNotificationData();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to connect to database. Please check your connection settings.",
                    "Database Connection Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadStudentData() {
        try {
            List<Student> students = studentDAO.getAllStudents();
            studentTableModel.setRowCount(0);
            
            for (Student student : students) {
                Object[] rowData = {
                    student.getStudentId(),
                    student.getFullName(),
                    student.getRollNumber(),
                    "Class " + student.getClassId(),
                    student.getGender(),
                    student.getPhoneNumber(),
                    student.getParentName()
                };
                studentTableModel.addRow(rowData);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading student data: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadNotificationData() {
        try {
            List<Notification> notifications = notificationDAO.getActiveNotifications();
            notificationTableModel.setRowCount(0);
            
            for (Notification notification : notifications) {
                Object[] rowData = {
                    notification.getNotificationId(),
                    notification.getTitle(),
                    notification.getNotificationType(),
                    notification.getTargetAudience(),
                    notification.getCreatorName(),
                    notification.getCreatedAt() != null ? 
                        notification.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) : "",
                    notification.isActive() ? "Active" : "Inactive"
                };
                notificationTableModel.addRow(rowData);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading notification data: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showAddStudentDialog() {
        JOptionPane.showMessageDialog(this, "Add Student dialog will be implemented here.");
    }
    
    private void editSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to edit.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit Student dialog will be implemented here.");
    }
    
    private void deleteSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Delete implementation will go here
            JOptionPane.showMessageDialog(this, "Delete functionality will be implemented here.");
        }
    }
    
    private void searchStudents(String searchTerm) {
        if (searchTerm.trim().isEmpty()) {
            loadStudentData();
            return;
        }
        
        try {
            List<Student> students = studentDAO.searchStudentsByName(searchTerm);
            studentTableModel.setRowCount(0);
            
            for (Student student : students) {
                Object[] rowData = {
                    student.getStudentId(),
                    student.getFullName(),
                    student.getRollNumber(),
                    "Class " + student.getClassId(),
                    student.getGender(),
                    student.getPhoneNumber(),
                    student.getParentName()
                };
                studentTableModel.addRow(rowData);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error searching students: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showAddNotificationDialog() {
        JOptionPane.showMessageDialog(this, "Add Notification dialog will be implemented here.");
    }
    
    private void testDatabaseConnection() {
        boolean connected = DatabaseConnection.testConnection();
        String message = connected ? "Database connection successful!" : "Database connection failed!";
        int messageType = connected ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE;
        JOptionPane.showMessageDialog(this, message, "Database Connection Test", messageType);
    }
    
    private void showAboutDialog() {
        String aboutText = "School Management System\n" +
                          "Version 1.0\n" +
                          "Developed using Java Swing and MySQL\n\n" +
                          "Features:\n" +
                          "- Student Management\n" +
                          "- Attendance Tracking\n" +
                          "- Timetable Management\n" +
                          "- Notifications\n" +
                          "- Results Management";
        
        JOptionPane.showMessageDialog(this, aboutText, "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}