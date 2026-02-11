public class SessionManager {
    private static String currentUser = null;

    // Set the current logged-in user
    public static void setCurrentUser(String username) {
        currentUser = username;
    }

    // Get the current logged-in user
    public static String getCurrentUser() {
        return currentUser;
    }

    // Clear the session (logout)
    public static void clearSession() {
        currentUser = null;
    }

    // Check if a user is logged in
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
}
