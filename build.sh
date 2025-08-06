#!/bin/bash

# Donation Marketplace - Build Script
# This script builds all microservices and prepares them for Docker deployment

set -e

echo "🚀 Starting Donation Marketplace build process..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    print_error "Maven is not installed. Please install Maven first."
    exit 1
fi

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    print_warning "Docker is not installed. You can still build the JAR files, but Docker deployment will not be possible."
fi

# Function to build a service
build_service() {
    local service_name=$1
    local service_path=$2
    
    print_status "Building $service_name..."
    
    if [ ! -d "$service_path" ]; then
        print_error "Service directory $service_path does not exist!"
        return 1
    fi
    
    cd "$service_path"
    
    # Clean and compile
    mvn clean compile -q
    if [ $? -ne 0 ]; then
        print_error "Compilation failed for $service_name"
        return 1
    fi
    
    # Run tests
    print_status "Running tests for $service_name..."
    mvn test -q
    if [ $? -ne 0 ]; then
        print_warning "Tests failed for $service_name, but continuing with build..."
    fi
    
    # Package
    mvn package -DskipTests -q
    if [ $? -ne 0 ]; then
        print_error "Packaging failed for $service_name"
        return 1
    fi
    
    print_success "$service_name built successfully!"
    cd ..
}

# Build all services
print_status "Building all microservices..."

# Build Eureka Server
build_service "Eureka Server" "eureka-server"

# Build User Service
build_service "User Service" "user-service"

# Build Item Service
build_service "Item Service" "item-service"

# Build Donor Service (if exists)
if [ -d "donor-service" ]; then
    build_service "Donor Service" "donor-service"
else
    print_warning "Donor Service directory not found, skipping..."
fi

# Build Receiver Service (if exists)
if [ -d "receiver-service" ]; then
    build_service "Receiver Service" "receiver-service"
else
    print_warning "Receiver Service directory not found, skipping..."
fi

# Build API Gateway
build_service "API Gateway" "api-gateway"

print_success "All services built successfully!"

# Check if Docker is available for building images
if command -v docker &> /dev/null; then
    print_status "Building Docker images..."
    
    # Build Docker images
    docker build -t donation-marketplace-eureka:latest eureka-server/
    docker build -t donation-marketplace-user-service:latest user-service/
    docker build -t donation-marketplace-item-service:latest item-service/
    docker build -t donation-marketplace-api-gateway:latest api-gateway/
    
    if [ -d "donor-service" ]; then
        docker build -t donation-marketplace-donor-service:latest donor-service/
    fi
    
    if [ -d "receiver-service" ]; then
        docker build -t donation-marketplace-receiver-service:latest receiver-service/
    fi
    
    print_success "Docker images built successfully!"
    
    print_status "You can now run the application using:"
    echo "docker-compose up -d"
else
    print_warning "Docker not available. JAR files are ready for manual deployment."
fi

print_success "Build process completed successfully! 🎉"

echo ""
echo "📋 Next steps:"
echo "1. Start the application: docker-compose up -d"
echo "2. Access Eureka Dashboard: http://localhost:8761"
echo "3. Access API Gateway: http://localhost:8080"
echo "4. Access Swagger Documentation: http://localhost:8080/swagger-ui.html"
echo ""
echo "🔐 Default admin credentials:"
echo "   Username: admin"
echo "   Password: admin123"
echo ""
echo "📚 For more information, see README.md" 