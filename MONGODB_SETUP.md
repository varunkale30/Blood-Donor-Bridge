# MongoDB Setup Instructions for Blood Donation Application

## Prerequisites
- MongoDB Community Edition or MongoDB Atlas (cloud)

## Option 1: Local MongoDB Installation (Windows)

### Step 1: Download and Install MongoDB
1. Download MongoDB Community Edition from: https://www.mongodb.com/try/download/community
2. Run the installer and follow the setup wizard
3. Default installation path: `C:\Program Files\MongoDB\Server\<version>`

### Step 2: Start MongoDB Service
```powershell
# Option A: Using Windows Service (if installed as service)
net start MongoDB

# Option B: Manual startup
"C:\Program Files\MongoDB\Server\<version>\bin\mongod.exe"
```

### Step 3: Verify Installation
```powershell
# Open another PowerShell window and run:
"C:\Program Files\MongoDB\Server\<version>\bin\mongosh.exe"
# You should see the MongoDB shell prompt
```

## Option 2: MongoDB Atlas (Cloud - No Installation)

### Step 1: Create Account
1. Go to https://www.mongodb.com/cloud/atlas
2. Sign up for a free account
3. Create a new project

### Step 2: Create a Cluster
1. Click "Create a Database"
2. Choose M0 (free tier)
3. Select your preferred cloud provider and region
4. Click "Create Cluster"

### Step 3: Get Connection String
1. Click "Connect"
2. Choose "Connect your application"
3. Select "Java" as driver
4. Copy the connection string
5. Update `MongoDBConnection.java` with your connection string

## Building the Project

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build Steps
```powershell
cd "c:\Users\kalev\Desktop\Coding\MINI PROJECT CLG"

# Clean and install dependencies
mvn clean install

# Compile the project
mvn compile

# Run the application
mvn exec:java -Dexec.mainClass="Main"
```

## Database Collections

The application creates and uses the following collections:

### users
```json
{
  "username": "string",
  "email": "string",
  "password": "string",
  "registrationDate": "timestamp"
}
```

### donation_records
```json
{
  "username": "string",
  "age": "number",
  "weight": "number",
  "height": "number",
  "gender": "string",
  "bloodGroup": "string",
  "status": "string (Eligible/Not Eligible)",
  "donationVolume": "number",
  "timestamp": "date"
}
```

### feedback
```json
{
  "feedback": "string",
  "timestamp": "date"
}
```

## Troubleshooting

### Connection Refused Error
- Make sure MongoDB service is running
- Check if the connection string is correct
- Verify MongoDB is listening on port 27017

### Port Already in Use
- Change the port in MongoDBConnection.java
- Or stop the service using that port

### Authentication Error (with Atlas)
- Verify connection string from MongoDB Atlas
- Check username and password
- Ensure IP address is whitelisted in Atlas

## Additional Resources
- MongoDB Java Driver Documentation: https://www.mongodb.com/docs/drivers/java/
- MongoDB Manual: https://www.mongodb.com/docs/manual/
