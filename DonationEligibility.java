import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonationEligibility extends JFrame {
    private JTextField ageField;
    private JTextField weightField;
    private JTextField heightField;
    private JComboBox<String> bloodGroupCombo;
    private JComboBox<String> genderCombo;
    private JButton checkButton;
    private JButton faqButton;
    private JButton feedbackButton;

    public DonationEligibility() {
        setTitle("Check Donation Eligibility");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Check Your Donation Eligibility");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        JLabel ageLabel = new JLabel("Age:");
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        add(ageLabel, gbc);

        ageField = new JTextField(15);
        gbc.gridx = 1;
        add(ageField, gbc);

        JLabel weightLabel = new JLabel("Weight (kg):");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(weightLabel, gbc);

        weightField = new JTextField(15);
        gbc.gridx = 1;
        add(weightField, gbc);

        JLabel heightLabel = new JLabel("Height (cm):");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(heightLabel, gbc);

        heightField = new JTextField(15);
        gbc.gridx = 1;
        add(heightField, gbc);

        JLabel genderLabel = new JLabel("Gender:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(genderLabel, gbc);

        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        gbc.gridx = 1;
        add(genderCombo, gbc);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(bloodGroupLabel, gbc);

        bloodGroupCombo = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        gbc.gridx = 1;
        add(bloodGroupCombo, gbc);

        checkButton = new JButton("Check Eligibility");
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        checkButton.setBackground(new Color(0, 128, 0));
        checkButton.setForeground(Color.WHITE);
        add(checkButton, gbc);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkEligibility();
            }
        });

        faqButton = new JButton("FAQ");
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        faqButton.setBackground(new Color(0, 0, 255));
        faqButton.setForeground(Color.WHITE);
        add(faqButton, gbc);

        faqButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FAQ().setVisible(true);
            }
        });

        feedbackButton = new JButton("Feedback");
        gbc.gridy = 8;
        add(feedbackButton, gbc);
        
        feedbackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FeedbackDialog(DonationEligibility.this);
            }
        });

        pack();
        setVisible(true);
    }

    private void checkEligibility() {
        try {
            int age = Integer.parseInt(ageField.getText());
            int weight = Integer.parseInt(weightField.getText());
            int height = Integer.parseInt(heightField.getText());
            String gender = (String) genderCombo.getSelectedItem();
            String bloodGroup = (String) bloodGroupCombo.getSelectedItem();

            String status = "Eligible";
            int donationVolume = 0;

            if (age < 18 || age > 65) {
                status = "Not Eligible";
                JOptionPane.showMessageDialog(this, "You must be between 18 and 65 years old to donate blood.");
            } else if (weight < 50) {
                status = "Not Eligible";
                JOptionPane.showMessageDialog(this, "You must weigh at least 50 kg to donate blood.");
            } else if (height < 150) {
                status = "Not Eligible";
                JOptionPane.showMessageDialog(this, "You must be at least 150 cm tall to donate blood.");
            } else {
                donationVolume = calculateDonationVolume(weight);
                JOptionPane.showMessageDialog(this, "You are eligible to donate " + donationVolume + " mL of blood.");
            }

            // Save record to MongoDB
            String currentUser = SessionManager.getCurrentUser();
            if (currentUser != null) {
                DonationRecordManager.saveDonationRecord(currentUser, age, weight, height, gender, bloodGroup, status, donationVolume);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for age, weight, and height.");
        }
    }

    private int calculateDonationVolume(int weight) {
        return weight * 15;
    }

    // Placeholder class for FAQ
    private static class FAQ extends JFrame {
        public FAQ() {
            setTitle("FAQ");
            setSize(300, 200);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
            JTextArea faqText = new JTextArea("FAQ content goes here...");
            faqText.setEditable(false);
            add(new JScrollPane(faqText));
            setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DonationEligibility::new);
    }
}
