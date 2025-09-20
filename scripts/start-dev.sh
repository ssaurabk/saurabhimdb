#!/bin/bash

# Development Environment Startup Script

echo "Starting saurabhimdb in Development Mode..."

# Set environment variables
export SPRING_PROFILES_ACTIVE=dev
export SPRING_CONFIG_LOCATION=classpath:/,file:./config/

# Set JVM options for development
export JAVA_OPTS="-Xms512m -Xmx1024m -Dspring.profiles.active=dev"

# Start the application
java $JAVA_OPTS -jar target/saurabhimdb.war

echo "Application started in development mode."
echo "Application available at: http://localhost:8080"
