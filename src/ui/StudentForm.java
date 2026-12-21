package ui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.net.URL;

public class StudentForm extends JFrame {
    private final Color DARK_BLUE = new Color(20, 50, 130);
    private final Color GOLD = new Color(255, 200, 0);
    private final Color LIGHT_BLUE = new Color(230, 240, 255);
    private final Color PAGE_RED = new Color(245,248, 255);
    private final Color PAGE_BG = new Color(240, 240, 240);
    private JTextField nameField, assessmentField, schoolField;
    private JComboBox<String> gradeBox, countyBox;
    private final String[] subjects = {"English", "Kiswahili", "Mathematics", "Integrated Science", "Social Studies", "Creative Arts", "Religious Education"};
    private final JTextField[] markFields = new JTextField[subjects.length];
    private JButton calculatorButton, averageButton, levelsButton, clearButton, exitButton;
    private JTextField totalField, averageField, overallField;

    public StudentForm() {          // Constructor
        setTitle("Student Performance Analyzer");
        setSize(950, 760);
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
    }

//    private JPanel createHeader() {
//        JPanel header = new JPanel();                       // a new, empty panel
//        header.setBackground(DARK_BLUE);                    // fill it with dark blue
//        header.setPreferredSize(new Dimension(950, 130));   // 130 pixels high
//
//        JLabel schoolName = new JLabel("MWANGAZA PRIMARY SCHOOL", SwingConstants.CENTER);
//        schoolName.setFont(new Font("Segoe UI", Font.BOLD, 32));
//        schoolName.setForeground(Color.WHITE);
//        header.add(schoolName);
//
//        return header;                                      // give the finished panel back
//    }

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
        gradeBox.setFont(new Font("Poppins", Font.PLAIN, 15));
        gradeBox.setSelectedIndex(2);
        panel.add(makeLabel("Grade:"));
        panel.add(gradeBox);

        schoolField = makeTextField("MWANGAZA PRIMARY SCHOOL");
        panel.add(makeLabel("School:"));
        panel.add(schoolField);

        countyBox = new JComboBox<>(new String[]{"Nyeri", "Kiambu", "Nairobi", "Murang'a", "Kirinyaga"});
        countyBox.setFont(new Font("Poppins", Font.PLAIN, 15));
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
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setFocusPainted(false);                              // no dotted box after clicking
        button.setOpaque(true);                                     // paint the background colour
        button.setBorderPainted(false);                             // remove the grey edge
        button.setPreferredSize(new Dimension(170, 48));            // 170 wide, 48 high

        return button;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 5, 14, 0));         // 1 row, 5 columns/buttons
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));

        calculatorButton = makeButton("Calculate Total:", new Color(40, 150, 60));
        averageButton = makeButton("Show Average:", new Color(25, 100, 200));
        levelsButton = makeButton("Display Levels", new Color(110, 50, 170));
        clearButton = makeButton("Clear", new Color(100, 115, 135));
        exitButton = makeButton("Exit", new Color(200, 30, 30));

        panel.add(calculatorButton);
        panel.add(averageButton);
        panel.add(levelsButton);
        panel.add(clearButton);
        panel.add(exitButton);

        return panel;
    }


}
