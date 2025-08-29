// Initialize mission_scheduler database
db = db.getSiblingDB('mission_scheduler');

// Create collections
db.createCollection('users');
db.createCollection('missions');
db.createCollection('achievements');

// Create indexes for better performance
db.users.createIndex({ "email": 1 }, { unique: true });
db.users.createIndex({ "clerkId": 1 }, { unique: true });

db.missions.createIndex({ "userId": 1, "date": 1 });
db.missions.createIndex({ "type": 1, "status": 1 });

db.achievements.createIndex({ "userId": 1, "type": 1 });

// Insert sample data (optional)
db.users.insertOne({
  clerkId: "sample_user_123",
  email: "sample@example.com",
  firstName: "Sample",
  lastName: "User",
  createdAt: new Date(),
  updatedAt: new Date()
});

db.missions.insertOne({
  userId: "sample_user_123",
  name: "Morning Exercise",
  type: "daily",
  description: "Complete 30 minutes of exercise",
  target: 7,
  completed: 5,
  status: "active",
  date: new Date(),
  createdAt: new Date(),
  updatedAt: new Date()
});

print("Mission Scheduler database initialized successfully!");

