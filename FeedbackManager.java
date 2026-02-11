// Feedback Manager - MongoDB Storage
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.Date;

public class FeedbackManager {
    private static final String FEEDBACK_COLLECTION = "feedback";

    // Save feedback to database
    public static boolean saveFeedback(String feedback, String username) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(FEEDBACK_COLLECTION);
            
            if (collection == null) {
                System.err.println("Failed to get feedback collection");
                return false;
            }

            // Create feedback document
            Document feedbackDoc = new Document()
                    .append("username", username)
                    .append("feedback", feedback)
                    .append("timestamp", new Date())
                    .append("date", System.currentTimeMillis());

            collection.insertOne(feedbackDoc);
            System.out.println("Feedback saved from: " + username);
            return true;
        } catch (Exception e) {
            System.err.println("Error saving feedback: " + e.getMessage());
            return false;
        }
    }

    // Get all feedback (for admin view)
    public static MongoCollection<Document> getAllFeedback() {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(FEEDBACK_COLLECTION);
            if (collection != null) {
                System.out.println("Retrieved feedback collection for admin");
                return collection;
            }
        } catch (Exception e) {
            System.err.println("Error retrieving feedback: " + e.getMessage());
        }
        return null;
    }
}
