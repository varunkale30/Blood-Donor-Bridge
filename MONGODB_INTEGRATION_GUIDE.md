# MongoDB Setup Guide

## Step 1: Download and Install MongoDB

### Option A: Local Installation (Recommended for Development)
1. Go to: https://www.mongodb.com/try/download/community
2. Select "Windows (MSI installer)"
3. Download and run the installer
4. Follow the setup wizard (use default settings)
5. MongoDB will be installed in `C:\Program Files\MongoDB\Server\<version>`

### Option B: MongoDB Atlas (Cloud - No Installation)
1. Go to: https://www.mongodb.com/cloud/atlas
2. Create a free account
3. Create a cluster (choose M0 tier - free)
4. Get your connection string
5. Update connection string in `MongoDBConnection.java`

## Step 2: Start MongoDB Service

### For Local Installation:
```powershell
net start MongoDB
```

### To check if running:
```powershell
Get-Service MongoDB
```

## Step 3: Download MongoDB Compass (Optional but Recommended)
1. Go to: https://www.mongodb.com/products/compass
2. Download and install
3. Open Compass
4. Connect to: `mongodb://localhost:27017`

## Step 4: Download MongoDB Driver JARs

Run the download script:
```powershell
cd "c:\Users\kalev\Desktop\Coding\MINI PROJECT CLG"
.\download_mongodb_driver.bat
```

This will create a `lib` folder with the necessary JAR files.

## Step 5: Compile and Run

```powershell
cd "c:\Users\kalev\Desktop\Coding\MINI PROJECT CLG"
.\compile_with_mongodb.bat
```

## Connection Details for MongoDB Compass

When you open MongoDB Compass:

**Connection Method:** Direct Connection
- **Host:** localhost
- **Port:** 27017
- **Authentication:** None (for local setup)
- **Connection String:** `mongodb://localhost:27017`

## Your Application Databases

After running your app, you'll see:
- **Database Name:** `blood_donation`
- **Collections:**
  - `users` - Contains user registration data
  - `donation_records` - Contains donation eligibility checks

### Sample User Document:
```json
{
  "_id": ObjectId(...),
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "registrationDate": 1234567890
}
```

### Sample Donation Record:
```json
{
  "_id": ObjectId(...),
  "username": "john_doe",
  "age": 30,
  "weight": 70,
  "height": 175,
  "gender": "Male",
  "bloodGroup": "O+",
  "status": "Eligible",
  "donationVolume": 1050,
  "timestamp": ISODate("2025-02-09T...")
}
```

## Troubleshooting

### MongoDB Service Won't Start
```powershell
# Check if MongoDB is installed
Get-Service MongoDB

# Try manual startup
"C:\Program Files\MongoDB\Server\5.0\bin\mongod.exe"
```

### Connection Refused Error
- Make sure MongoDB service is running: `net start MongoDB`
- Check if port 27017 is in use: `netstat -ano | findstr :27017`
- Verify MongoDB is listening on localhost

### Compilation Errors
- Make sure `lib` folder exists with JAR files
- Run: `.\download_mongodb_driver.bat` again
- Delete `*.class` files and recompile

### Can't Download JARs
- Download manually from Maven Central:
  - https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.9.0/
  - https://repo1.maven.org/maven2/org/mongodb/bson/4.9.0/
- Place them in a `lib` folder

## Quick Commands

**Start MongoDB:**
```powershell
net start MongoDB
```

**Compile with MongoDB driver:**
```powershell
cd "c:\Users\kalev\Desktop\Coding\MINI PROJECT CLG"
javac -cp "lib\*" *.java
```

**Run application:**
```powershell
java -cp "lib\*;." Main
```

## Notes
- Data persists in MongoDB between application restarts
- MongoDB stores documents as JSON-like objects
- You can view data in MongoDB Compass in real-time
- Default admin credentials are not required for local setup
