#!/bin/bash

# NIC System - Build and Run Script

echo "======================================"
echo "NIC System - Build and Run"
echo "======================================"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java version must be 17 or higher. Current version: $JAVA_VERSION"
    exit 1
fi
echo "✅ Java version: $JAVA_VERSION"

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven 3.6 or higher."
    exit 1
fi
echo "✅ Maven is installed"

# Check if MySQL is running
if ! command -v mysql &> /dev/null; then
    echo "⚠️  MySQL client not found. Please ensure MySQL server is running."
else
    echo "✅ MySQL client found"
fi

echo ""
echo "======================================"
echo "Building Application..."
echo "======================================"
mvn clean install

if [ $? -ne 0 ]; then
    echo "❌ Build failed. Please check the errors above."
    exit 1
fi

echo ""
echo "✅ Build successful!"
echo ""
echo "======================================"
echo "Starting Application..."
echo "======================================"
echo ""
echo "📝 Before starting, ensure:"
echo "   1. MySQL is running"
echo "   2. Database 'nic_db' is created"
echo "   3. schema.sql has been imported"
echo "   4. application.properties is configured"
echo ""
echo "Press Enter to continue or Ctrl+C to cancel..."
read

mvn spring-boot:run
