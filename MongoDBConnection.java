// MongoDB Connection Class
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "blood_donation";

    // Initialize MongoDB connection
    public static void connect() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            
            // Create collections if they don't exist
            try {
                database.createCollection("users");
            } catch (Exception e) {
                // Collection already exists
            }
            try {
                database.createCollection("donation_records");
            } catch (Exception e) {
                // Collection already exists
            }
            try {
                database.createCollection("feedback");
            } catch (Exception e) {
                // Collection already exists
            }
            
            System.out.println("Connected to MongoDB successfully!");
        } catch (Exception e) {
            System.err.println("Failed to connect to MongoDB: " + e.getMessage());
        }
    }

    // Get database instance
    public static MongoDatabase getDatabase() {
        if (database == null) {
            connect();
        }
        return database;
    }

    // Get collection from database
    public static MongoCollection<Document> getCollection(String collectionName) {
        try {
            MongoDatabase db = getDatabase();
            if (db != null) {
                return db.getCollection(collectionName);
            }
        } catch (Exception e) {
            System.err.println("Error getting collection: " + e.getMessage());
        }
        return null;
    }

    // Close connection
    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("MongoDB connection closed.");
        }
    }

    // Test connection
    public static boolean testConnection() {
        try {
            if (database == null) {
                connect();
            }
            database.listCollectionNames().first();
            return true;
        } catch (Exception e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
