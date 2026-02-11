# Blood Donation Application

A comprehensive Java-based desktop application for managing blood donations, donor eligibility checks, and donor feedback. This application features MongoDB integration for persistent data storage.

## Features

### 1. **User Authentication**
   - User registration with email validation
   - Secure login system
   - Session management
   - Password-protected accounts

### 2. **Donation Eligibility Checker**
   - Check donation eligibility based on:
     - Age (18-65 years)
     - Weight (minimum 50 kg)
     - Height
     - Gender
     - Blood Group
   - Real-time eligibility feedback

### 3. **Donation Record Management**
   - Record donation history
   - Track donation dates
   - Manage donor information
   - View previous donations

### 4. **FAQ Section**
   - 10 comprehensive frequently asked questions
   - Topics covered:
     - Donor eligibility requirements
     - Blood donation amounts
     - Donation frequency
     - Safety of donations
     - Pre-donation preparation
     - Health conditions and restrictions
     - Post-donation care
     - Health benefits

### 5. **Feedback System**
   - Submit feedback on donations and services
   - Feedback stored in MongoDB database
   - Captures username, feedback text, and timestamp
   - Accessible to administrators

### 6. **MongoDB Integration**
   - Cloud-based data persistence
   - Collections for:
     - Users (registration & authentication)
     - Donation Records (donation history)
     - Feedback (user feedback and reviews)

## Project Structure

```
├── Main.java                          # Application entry point
├── LoginPage.java                     # User login interface
├── RegistrationPage.java              # User registration interface
├── SessionManager.java                # Session management
├── UserManager.java                   # User authentication & management
│
├── DonationEligibility.java           # Eligibility checker logic
├── DonationRecordManager.java         # Donation record management
│
├── FAQ.java                           # FAQ window
├── FeedbackDialog.java                # Feedback submission dialog
├── FeedbackManager.java               # Feedback storage in MongoDB
│
├── MongoDBConnection.java             # MongoDB connection handler
│
├── lib/                               # MongoDB Java drivers
│   ├── mongodb-driver-sync-4.9.0.jar
│   ├── mongodb-driver-core-4.9.0.jar
│   ├── bson-4.9.0.jar
│   └── bson-record-codec-4.9.0.jar
│
├── compile_with_mongodb.bat           # Compile and run script
├── download_mongodb_driver.bat        # Download MongoDB drivers
└── README.md                          # This file
```

## Requirements

- **Java JDK 8** or higher
- **MongoDB Server** installed and running locally
- **Windows OS** (BAT scripts provided)

## Installation & Setup

### 1. **Install MongoDB**
   - Download from [MongoDB Community Server](https://www.mongodb.com/try/download/community)
   - Install and configure MongoDB locally
   - Ensure MongoDB is running on `localhost:27017` (default port)

### 2. **Download MongoDB Java Drivers**
   ```batch
   download_mongodb_driver.bat
   ```
   This will download the required JAR files into the `lib/` folder.

### 3. **Compile and Run**
   ```batch
   compile_with_mongodb.bat
   ```
   This script will:
   - Compile all Java files with MongoDB drivers
   - Start the application automatically

## How to Use

### Registration
1. Launch the application
2. Click "Register" on the login page
3. Enter username, email, and password
4. Click "Register" to create account

### Login
1. Enter your credentials
2. Click "Login" to access the main application

### Check Donation Eligibility
1. Enter your age, weight (kg), height (cm)
2. Select gender and blood group
3. Click "Check Eligibility"
4. View eligibility status

### View FAQs
1. Click the "FAQ" button
2. Read through 10 common questions and answers
3. Close window when done

### Submit Feedback
1. Click the "Feedback" button
2. Enter your feedback about the donation service
3. Click "Submit"
4. Your feedback is saved to database with timestamp

## Database Schema

### Users Collection
```json
{
  "_id": ObjectId,
  "username": "string",
  "email": "string",
  "password": "string",
  "registrationDate": "timestamp"
}
```

### Donation Records Collection
```json
{
  "_id": ObjectId,
  "username": "string",
  "donationDate": "timestamp",
  "bloodGroup": "string",
  "quantity": "number",
  "status": "string"
}
```

### Feedback Collection
```json
{
  "_id": ObjectId,
  "username": "string",
  "feedback": "string",
  "timestamp": "date",
  "date": "timestamp"
}
```

## Troubleshooting

### Error: `ClassNotFoundException: com.mongodb.client.MongoClients`
- **Solution**: Ensure MongoDB drivers are in the `lib/` folder and you're using `compile_with_mongodb.bat`

### Error: `Cannot connect to MongoDB`
- **Solution**: Ensure MongoDB server is running on `localhost:27017`
- Check if MongoDB is installed correctly
- Restart MongoDB service

### Error: `User already exists`
- **Solution**: The username is already registered. Try with a different username.

### FAQ Content Not Showing
- **Solution**: Delete `.class` files and recompile using `compile_with_mongodb.bat`

## Features Coming Soon

- Admin dashboard to view all feedback
- Donation appointment scheduling
- Blood bank inventory management
- SMS/Email notifications
- Advanced analytics and reports
- Multi-user admin roles

## Technologies Used

- **Language**: Java
- **GUI Framework**: Swing
- **Database**: MongoDB
- **Version Control**: Git

## License

This project is open source and available for educational purposes.

## Contributors

- Developed as a mini project for college coursework

## Support

For issues or queries, please check the FAQ section or contact the development team.

---

**Last Updated**: February 11, 2026
