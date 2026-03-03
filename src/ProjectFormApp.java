import javax.swing.*;

public class ProjectFormApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Software Project Registration Form");
            frame.setSize(500, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            ProjectFormPanel formPanel = new ProjectFormPanel();
            frame.add(formPanel);

            // frame'i ekranda centerlama
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
