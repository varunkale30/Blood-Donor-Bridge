// User Manager - MongoDB Storage
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;

public class UserManager {
    private static final String USERS_COLLECTION = "users";

    // Register a new user
    public static boolean registerUser(String username, String email, String password) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(USERS_COLLECTION);
            
            if (collection == null) {
                System.err.println("Failed to get users collection");
                return false;
            }
            
            // Check if user already exists
            Document existingUser = collection.find(Filters.eq("username", username)).first();
            if (existingUser != null) {
                return false; // User already exists
            }

            // Create new user document
            Document newUser = new Document()
                    .append("username", username)
                    .append("email", email)
                    .append("password", password)
                    .append("registrationDate", System.currentTimeMillis());

            collection.insertOne(newUser);
            System.out.println("User registered: " + username);
            return true;
        } catch (Exception e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    // Authenticate user
    public static boolean authenticateUser(String username, String password) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(USERS_COLLECTION);
            
            if (collection == null) {
                System.err.println("Failed to get users collection");
                return false;
            }
            
            Document user = collection.find(
                    Filters.and(
                            Filters.eq("username", username),
                            Filters.eq("password", password)
                    )
            ).first();
            return user != null;
        } catch (Exception e) {
            System.err.println("Error authenticating user: " + e.getMessage());
            return false;
        }
    }

    // Get user by username
    public static Document getUserByUsername(String username) {
        try {
            MongoCollection<Document> collection = MongoDBConnection.getCollection(USERS_COLLECTION);
            
            if (collection == null) {
                return null;
            }
            
            return collection.find(Filters.eq("username", username)).first();
        } catch (Exception e) {
            System.err.println("Error retrieving user: " + e.getMessage());
            return null;
        }
    }
}
