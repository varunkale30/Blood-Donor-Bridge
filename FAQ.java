import javax.swing.*;
import java.awt.*;

public class FAQ extends JFrame {
    public FAQ() {
        setTitle("Frequently Asked Questions");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String faqContent = "FREQUENTLY ASKED QUESTIONS - BLOOD DONATION\n\n" +
                "1. Who can donate blood?\n" +
                "Anyone aged between 18 and 65 years and weighing at least 50 kg can donate blood.\n\n" +
                "2. How much blood can I donate?\n" +
                "You can donate approximately 450 mL of blood.\n\n" +
                "3. Is it safe to donate blood?\n" +
                "Yes, donating blood is safe and does not harm your health.\n\n" +
                "4. How often can I donate blood?\n" +
                "You can donate blood every 3 months.\n\n" +
                "5. What should I eat before donating?\n" +
                "Eat a healthy meal with iron-rich foods like red meat, chicken, beans, or spinach before donation.\n\n" +
                "6. Can I donate if I'm sick or have a fever?\n" +
                "No, you should wait until you recover completely before donating blood.\n\n" +
                "7. How long does the donation process take?\n" +
                "The entire process usually takes 30-45 minutes including screening and actual donation.\n\n" +
                "8. What are the health benefits of blood donation?\n" +
                "Regular blood donation helps reduce iron overload and lowers the risk of heart disease.\n\n" +
                "9. Can I donate blood if I'm pregnant?\n" +
                "No, pregnant women and breastfeeding mothers should wait at least 6 months after delivery.\n\n" +
                "10. What should I do after donating blood?\n" +
                "Rest for 10-15 minutes, drink plenty of fluids, and avoid strenuous activities for 24 hours.\n";

        JTextArea faqTextArea = new JTextArea(faqContent);
        faqTextArea.setEditable(false);
        faqTextArea.setLineWrap(true);
        faqTextArea.setWrapStyleWord(true);
        faqTextArea.setFont(new Font("Arial", Font.PLAIN, 12));
        faqTextArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(faqTextArea);
        add(scrollPane, BorderLayout.CENTER);
        
        setVisible(true);
    }
}
