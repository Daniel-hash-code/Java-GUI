package ui;

import logic.PerformanceCalculator;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;

public class StudentForm extends JFrame {
    // Colours
    private final Color DARK_BLUE = new Color(20, 50, 130);
    private final Color GOLD = new Color(255, 200, 0);
    private final Color LIGHT_BLUE = new Color(230, 240, 255);
    private final Color PAGE_BG = new Color(240, 240, 240);

    // subjects and marks boxes
    private final String[] subjects = {"English", "Kiswahili", "Mathematics", "Integrated Science", "Social Studies", "Creative Arts", "Religious Education"};
    private final JTextField[] markFields = new JTextField[subjects.length];

    // components used by the buttons
    private JTextField nameField, assessmentField, schoolField;
    private JComboBox<String> gradeBox, countyBox;
    private JButton calculatorButton, averageButton, levelsButton, clearButton, printButton, exitButton;
    private JTextField totalField, highestMarkField, averageField, overallField;
    private DefaultTableModel tableModel;

    public StudentForm() {          // Constructor
        setTitle("Student Performance Analyzer");
        setSize(950, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(createHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));          // stack top to bottom
        body.setBackground(PAGE_BG);
        body.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        add(body, BorderLayout.CENTER);
        body.add(createDetailsAndMarks());
        body.add(createButtonPanel());
        body.add(createResultsPanel());
        addButtonActions();
    }


    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(20, 0));            // 20px gap btn logo and titles
        header.setBackground(DARK_BLUE);
        header.setPreferredSize(new Dimension(950, 130));

        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 6, 0, GOLD),          // gold line at the bottom
                BorderFactory.createEmptyBorder(15, 30, 15, 30)             // space inside the header
        ));

        URL logoUrl = getClass().getResource("/images/logo.png");           // find the file inside src
        if(logoUrl != null) {
            Image picture = new ImageIcon(logoUrl).getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);    // resize to 90 x 90
            header.add(new JLabel(new ImageIcon(picture)), BorderLayout.WEST);
        }

        JPanel titles = new JPanel(new GridLayout(2, 1));               // 2 rows, 1 column
        titles.setOpaque(false);                                        // transparent, so the blue shows

        JLabel schoolName = new JLabel("MWANGAZA PRIMARY SCHOOL", SwingConstants.CENTER);
        schoolName.setFont(new Font("Segoe UI", Font.BOLD, 32));
        schoolName.setForeground(Color.WHITE);

        JLabel formTitle = new JLabel("STUDENT PERFORMANCE FORM", SwingConstants.CENTER);
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        formTitle.setForeground(GOLD);

        titles.add(schoolName);                         // row 1
        titles.add(formTitle);                          // row 2
        header.add(titles, BorderLayout.CENTER);

        return header;
    }

    private TitledBorder sectionBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(150, 180, 230), 2), title);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 19));
        border.setTitleColor(DARK_BLUE);

        return border;
    }

    private JPanel createDetailsAndMarks() {
        JPanel section = new JPanel(new GridLayout(1, 2, 30, 0));           // left and right halves
        section.setBackground(LIGHT_BLUE);
        section.setBorder(BorderFactory.createCompoundBorder(
                sectionBorder("Student Details and Marks"),
                BorderFactory.createEmptyBorder(5, 15, 10, 15)
        ));
        section.add(createDetailsPanel());
        section.add(createMarksPanel());

        return section;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));            // 5 rows, 2 columns
        panel.setOpaque(false);

        nameField = makeTextField("");
        panel.add(makeLabel("Candidate Name:"));           // row 1, column 1
        panel.add(nameField);                              // row 1, column 2

        assessmentField = makeTextField("");
        panel.add(makeLabel("Assessment No.:"));
        panel.add(assessmentField);

        // Grade and County Dropdowns
        gradeBox = new JComboBox<>(new String[] {"Grade 4", "Grade 5", "Grade 6", "Grade 7"});
        gradeBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        gradeBox.setSelectedIndex(2);
        panel.add(makeLabel("Grade:"));
        panel.add(gradeBox);

        schoolField = makeTextField("MWANGAZA PRIMARY SCHOOL");
        schoolField.setCaretPosition(0);
        panel.add(makeLabel("School:"));
        panel.add(schoolField);

        countyBox = new JComboBox<>(new String[]{"Nyeri", "Kiambu", "Nairobi", "Murang'a", "Kirinyaga"});
        countyBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(makeLabel("County:"));
        panel.add(countyBox);

        return panel;
    }

    private JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));

        return label;
    }

    private JTextField makeTextField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(120, 140, 170), 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));

        return field;
    }

    private JPanel createMarksPanel() {
        JPanel panel = new JPanel(new GridLayout(subjects.length, 2, 10, 6));               // 7 rows, 2 columns
        panel.setOpaque(false);

        for (int i = 0; i < subjects.length; i++) {
            markFields[i] = makeTextField("");                          // create the mark box
            markFields[i].setHorizontalAlignment(JTextField.CENTER);    // centre the number
            panel.add(makeLabel(subjects[i] + ":"));
            panel.add(markFields[i]);
        }

        return panel;
    }

    private JButton makeButton(String text, Color colour) {
        JButton button = new JButton(text);
        button.setBackground(colour);                               // button colour
        button.setForeground(Color.WHITE);                          // text colour
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setMargin(new Insets(4,5,4,5));
        button.setFocusPainted(false);                              // no dotted box after clicking
        button.setOpaque(true);                                     // paint the background colour
        button.setBorderPainted(false);                             // remove the grey edge
        button.setPreferredSize(new Dimension(170, 48));            // 170 wide, 48 high

        return button;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 6, 10, 0));         // 1 row, 5 columns/buttons
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));

        calculatorButton = makeButton("Calculate Total:", new Color(40, 150, 60));
        averageButton = makeButton("Show Average:", new Color(25, 100, 200));
        levelsButton = makeButton("Display Levels:", new Color(110, 50, 170));
        clearButton = makeButton("Clear:", new Color(100, 115, 135));
        printButton = makeButton("Print Report:", new Color(255, 165, 0));
        exitButton = makeButton("Exit:", new Color(240, 35, 30));

        panel.add(calculatorButton);
        panel.add(averageButton);
        panel.add(levelsButton);
        panel.add(clearButton);
        panel.add(printButton);
        panel.add(exitButton);

        return panel;
    }

    private JTextField makeResultField(Color background, Color textColour, int size) {
        JTextField field = new JTextField();
        field.setEditable(false);
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setFont(new Font("Segoe UI", Font.BOLD, size));
        field.setBackground(background);
        field.setForeground(textColour);
        field.setBorder(BorderFactory.createLineBorder(new Color(120, 150, 200), 1));

        return field;
    }

    // Update the overall performance field and its colour
    private void updateOverallPerformance(String performance) {
        overallField.setText(performance);
        if(performance.equals("Below Expectation") || performance.equals("Approaching Expectation")) {
            overallField.setBackground(new Color(255, 90, 90));
        } else {
            overallField.setBackground(new Color(100,255,100));
        }
    }

    // The totals panel and the section
    private JPanel createResultsPanel() {
        JPanel section = new JPanel(new GridLayout(1, 2, 20, 0));
        section.setBackground(LIGHT_BLUE);
        section.setBorder(BorderFactory.createCompoundBorder(
                sectionBorder("Result Summary"), BorderFactory.createEmptyBorder(5, 15, 10, 15)
        ));
        JPanel totals = new JPanel(new GridLayout(4, 2, 10, 18));
        totals.setBackground(new Color(255, 248, 225));
        totals.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 210, 150), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        totalField = makeResultField(new Color(215, 230, 255), DARK_BLUE, 22);
        averageField = makeResultField(new Color(215, 230, 255), DARK_BLUE, 22);
        overallField = makeResultField(new Color(215, 245, 210), new Color(30, 120, 40), 15);
        highestMarkField = makeResultField(new Color(255, 230, 180), new Color(160, 90, 0), 22);

        totals.add(makeLabel("Total Marks:"));
        totals.add(totalField);
        totals.add(makeLabel("Highest Mark:"));
        totals.add(highestMarkField);
        totals.add(makeLabel("Average Marks:"));
        totals.add(averageField);
        totals.add(makeLabel("Overall Performance:"));
        totals.add(overallField);

        // performance table
        tableModel = new DefaultTableModel(new String[] {"Subject", "Performance Level"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(190, 215, 250));
        table.setGridColor(new Color(120, 140, 170));

        JScrollPane tableScroll = new JScrollPane(table);           //shows the column headings
        tableScroll.setPreferredSize(new Dimension(420, 210));

        section.add(totals);
        section.add(tableScroll);
        return section;
    }

    // Reading and checking the marks
    private int[] readMarks() {
        int[] marks = new int[subjects.length];
        for (int i = 0; i < subjects.length; i++) {
            String text = markFields[i].getText().trim();
            try {
                marks[i] = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                showError(subjects[i] + " mark must be a whole number.", i);
                return null;
            }
            if (marks[i] < 0 || marks[i] > 100) {
                showError(subjects[i] + " mark mut be between 0 and 100.", i);
                return null;
            }
        }
        return marks;
    }

    private void showError(String message, int index) {
        JOptionPane.showMessageDialog(this, message, "Invalid Mark", JOptionPane.ERROR_MESSAGE);
        markFields[index].requestFocus();
    }

    // Button actions
    private void addButtonActions() {
        // The calculate total button
        calculatorButton.addActionListener(e -> {
            if(nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter the candidate name.",
                        "Missing Candidate Name",
                        JOptionPane.ERROR_MESSAGE
                );
                nameField.requestFocus();
                return;
            }
            int[] marks = readMarks();
            if (marks == null) return;
            int total = PerformanceCalculator.total(marks);
            int highest = PerformanceCalculator.highest(marks);
            totalField.setText(String.valueOf(total));
            highestMarkField.setText(String.valueOf(highest));
        });

        // The average button
        averageButton.addActionListener(e -> {
            int[] marks = readMarks();
            if (marks == null) return;
            double average = PerformanceCalculator.average(marks);
            int highest = PerformanceCalculator.highest(marks);
            averageField.setText(String.format("%.1f%%", average));
            highestMarkField.setText(String.valueOf(highest));
            String performance = PerformanceCalculator.level(average);
            updateOverallPerformance(performance);
        });

        // The display levels button
        levelsButton.addActionListener(e -> {
            int[] marks = readMarks();
            if (marks == null) return;
            tableModel.setRowCount(0);
            for(int i = 0; i < subjects.length; i++) {
                String level = PerformanceCalculator.level(marks[i]);
                tableModel.addRow(new Object[] {subjects[i], level});
            }
        });

        // Exit button
        exitButton.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(this, "So you want to exit?",
                    "Exit", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Clear button
        clearButton.addActionListener(e -> {
            nameField.setText("");
            assessmentField.setText("");
            gradeBox.setSelectedIndex(0);
            countyBox.setSelectedIndex(0);
            for (JTextField field : markFields) {
                field.setText("");
            }
            totalField.setText("");
            highestMarkField.setText("");
            averageField.setText("");
            overallField.setText("");
            tableModel.setRowCount(0);                  // remove all table rows
            nameField.requestFocus();                   // place the cursor in the name box
        });

        // Print Report Button
        printButton.addActionListener(e -> {
            if(nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter the candidate name.",
                        "Missing Candidate Name",
                        JOptionPane.ERROR_MESSAGE
                );
                nameField.requestFocus();
                return;
            }
            int[] marks = readMarks();
            if(marks == null) return;

            int total = PerformanceCalculator.total(marks);
            double average = PerformanceCalculator.average(marks);
            int highest = PerformanceCalculator.highest(marks);
            String performance = PerformanceCalculator.level(average);
            updateOverallPerformance(performance);
            String report = "STUDENT PERFORMANCE REPORT\n"
                    + "Candidate Name:" + nameField.getText().trim() + "\n"
                    + "Total Marks:" + total + "\n"
                    + "Average Marks:" + String.format("%.2f%%", average) + "\n"
                    + "Highest Mark:"+ highest + "\n"
                    + "Overall Performance:" + performance;
            JOptionPane.showMessageDialog(this, report, "Student Report", JOptionPane.INFORMATION_MESSAGE);
        });


    }
}
