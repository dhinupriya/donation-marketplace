// MongoDB initialization script for Donation Marketplace
db = db.getSiblingDB('donation_marketplace');

// Create collections
db.createCollection('users');
db.createCollection('items');
db.createCollection('donations');
db.createCollection('pickup_requests');

// Create indexes for better performance
db.users.createIndex({ "email": 1 }, { unique: true });
db.users.createIndex({ "username": 1 }, { unique: true });

db.items.createIndex({ "category": 1 });
db.items.createIndex({ "location": 1 });
db.items.createIndex({ "postedBy": 1 });
db.items.createIndex({ "status": 1 });
db.items.createIndex({ "createdAt": -1 });

db.donations.createIndex({ "donorId": 1 });
db.donations.createIndex({ "itemId": 1 });
db.donations.createIndex({ "status": 1 });

db.pickup_requests.createIndex({ "receiverId": 1 });
db.pickup_requests.createIndex({ "itemId": 1 });
db.pickup_requests.createIndex({ "status": 1 });

// Insert default admin user
db.users.insertOne({
    _id: ObjectId(),
    username: "admin",
    email: "admin@donationmarketplace.com",
    password: "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa", // password: admin123
    firstName: "Admin",
    lastName: "User",
    role: "ADMIN",
    enabled: true,
    createdAt: new Date(),
    updatedAt: new Date()
});

print("MongoDB initialization completed successfully!"); 