import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FeedbackDialog extends JDialog {
    private JTextArea feedbackArea;
    private JButton submitButton;
    private JButton cancelButton;

    public FeedbackDialog(Frame owner) {
        super(owner, "Feedback Form", true);
        setSize(400, 300);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        feedbackArea = new JTextArea("Enter your feedback here...");
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        add(new JScrollPane(feedbackArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        submitButton = new JButton("Submit");
        cancelButton = new JButton("Cancel");

        buttonPanel.add(submitButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitFeedback();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void submitFeedback() {
        String feedback = feedbackArea.getText();
        System.out.println("Feedback entered: " + feedback); // Debugging line
        if (feedback.isEmpty() || feedback.equals("Enter your feedback here...")) {
            JOptionPane.showMessageDialog(this, "Please enter your feedback.");
        } else {
            saveFeedbackToDatabase(feedback);
            JOptionPane.showMessageDialog(this, "Thank you for your feedback!");
            dispose(); // Close the dialog after submission
        }
    }

    private void saveFeedbackToDatabase(String feedback) {
        String username = SessionManager.getCurrentUser();
        if (username == null || username.isEmpty()) {
            username = "Anonymous";
        }
        
        boolean success = FeedbackManager.saveFeedback(feedback, username);
        if (!success) {
            JOptionPane.showMessageDialog(this, "Error saving feedback to database. Please try again.");
        }
    }
}
