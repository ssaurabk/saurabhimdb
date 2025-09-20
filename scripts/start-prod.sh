#!/bin/bash

# Production Environment Startup Script

echo "Starting saurabhimdb in Production Mode..."

# Set environment variables
export SPRING_PROFILES_ACTIVE=prod
export SPRING_CONFIG_LOCATION=classpath:/,file:./config/

# Admin credentials
export ADMIN_USERNAME=${ADMIN_USERNAME:-admin}
export ADMIN_PASSWORD=${ADMIN_PASSWORD:-admin123}

# Set JVM options for production
export JAVA_OPTS="-Xms1024m -Xmx2048m -Dspring.profiles.active=prod -Dspring.config.location=classpath:/,file:./config/"

# Start the application
java $JAVA_OPTS -jar target/saurabhimdb.war

echo "Application started in production mode."
echo "Application available at: http://localhost:8080"
