// Donation Record Manager - MongoDB Storage
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DonationRecordManager {
    private static final String RECORDS_COLLECTION = "donation_records";

    // Save donation eligibility check
    public static boolean saveDonationRecord(String username, int age, int weight, int height,
                                            String gender, String bloodGroup, String status, int donationVolume) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(RECORDS_COLLECTION);
            
            if (collection == null) {
                System.err.println("Failed to get donation_records collection");
                return false;
            }
            
            Document record = new Document()
                    .append("username", username)
                    .append("age", age)
                    .append("weight", weight)
                    .append("height", height)
                    .append("gender", gender)
                    .append("bloodGroup", bloodGroup)
                    .append("status", status)
                    .append("donationVolume", donationVolume)
                    .append("timestamp", new Date());

            collection.insertOne(record);
            System.out.println("Record saved for user: " + username);
            return true;
        } catch (Exception e) {
            System.err.println("Error saving donation record: " + e.getMessage());
            return false;
        }
    }

    // Get all donation records for a user
    public static List<Document> getUserDonationRecords(String username) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(RECORDS_COLLECTION);
            
            if (collection == null) {
                return new ArrayList<>();
            }
            
            return collection.find(Filters.eq("username", username))
                    .into(new ArrayList<>());
        } catch (Exception e) {
            System.err.println("Error retrieving donation records: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
