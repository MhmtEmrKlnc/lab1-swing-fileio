import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private final JTextField projectNameField;
    private final JTextField teamLeaderField;
    private final JComboBox<String> teamSizeCombo;
    private final JComboBox<String> projectTypeCombo;
    private final JTextField startDateField;

    private final JButton saveButton;
    private final JButton clearButton;

    public ProjectFormPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // form fields
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));

        formPanel.add(new JLabel("Project Name:"));
        projectNameField = new JTextField();
        formPanel.add(projectNameField);

        formPanel.add(new JLabel("Team Leader:"));
        teamLeaderField = new JTextField();
        formPanel.add(teamLeaderField);

        formPanel.add(new JLabel("Team Size:"));
        teamSizeCombo = new JComboBox<>(new String[]{"1-3", "4-6", "7-10", "10+"});
        formPanel.add(teamSizeCombo);

        formPanel.add(new JLabel("Project Type:"));
        projectTypeCombo = new JComboBox<>(new String[]{"Web", "Mobile", "Desktop", "API"});
        formPanel.add(projectTypeCombo);

        formPanel.add(new JLabel("Start Date (DD/MM/YYYY):"));
        startDateField = new JTextField();
        formPanel.add(startDateField);

        add(formPanel, BorderLayout.CENTER);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        saveButton = new JButton("Save");
        clearButton = new JButton("Clear");

        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addEventListeners();
    }

    private void addEventListeners() {
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSave();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleClear();
            }
        });
    }

    private void handleSave() {
        String projectName = projectNameField.getText().trim();
        String teamLeader = teamLeaderField.getText().trim();
        String teamSize = (String) teamSizeCombo.getSelectedItem();
        String projectType = (String) projectTypeCombo.getSelectedItem();
        String startDate = startDateField.getText().trim();

        if (projectName.isEmpty() || teamLeader.isEmpty() || startDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all text fields before saving.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // date format (DD/MM/YYYY)
        if (!startDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Start Date must be in DD/MM/YYYY format.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = now.format(formatter);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("projects.txt", true))) {
            writer.write("=== Project Entry ===");
            writer.newLine();
            writer.write(String.format("Project Name : %s", projectName));
            writer.newLine();
            writer.write(String.format("Team Leader  : %s", teamLeader));
            writer.newLine();
            writer.write(String.format("Team Size    : %s", teamSize));
            writer.newLine();
            writer.write(String.format("Project Type : %s", projectType));
            writer.newLine();
            writer.write(String.format("Start Date   : %s", startDate));
            writer.newLine();
            writer.write(String.format("Record Time  : %s", formattedTime));
            writer.newLine();
            writer.write("===============================");
            writer.newLine();
            writer.newLine();

            JOptionPane.showMessageDialog(this, "Project saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            handleClear();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleClear() {
        projectNameField.setText("");
        teamLeaderField.setText("");
        teamSizeCombo.setSelectedIndex(0);
        projectTypeCombo.setSelectedIndex(0);
        startDateField.setText("");
        projectNameField.requestFocus();
    }
}
