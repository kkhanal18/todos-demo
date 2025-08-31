# Todo Application

A simple Spring Boot application for managing tasks.

## Features
- Create, read, update, and delete tasks
- RESTful API endpoints
- Dockerized for easy deployment

## Prerequisites
- Java 17
- Maven
- Docker
- AWS CLI configured with appropriate permissions

## Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/todo.git
   cd todo
   ```

2. **Build the application**
   ```bash
   ./mvnw clean package
   ```

3. **Run the application**
   ```bash
   java -jar target/todo-0.0.1-SNAPSHOT.jar
   ```

4. **Docker**
   - Build the Docker image:
     ```bash
     docker build -t todo-app .
     ```
   - Run the container:
     ```bash
     docker run -p 8080:8080 todo-app
     ```

## Building and Pushing to Amazon ECR

1. **Authenticate Docker with ECR**
   ```bash
   aws ecr get-login-password --region <your-region> | docker login --username AWS --password-stdin <your-account-id>.dkr.ecr.<your-region>.amazonaws.com
   ```

2. **Tag the Docker image**
   ```bash
   docker tag todo-app:latest <your-account-id>.dkr.ecr.<your-region>.amazonaws.com/todo-app:latest
   ```

3. **Push the image to ECR**
   ```bash
   docker push <your-account-id>.dkr.ecr.<your-region>.amazonaws.com/todo-app:latest
   ```

## CI/CD Pipeline
This project includes a GitHub Actions workflow to:
- Build and push a Docker image to Amazon ECR
- Update the ECS service with the new image

## Configuration
Ensure the following GitHub Secrets are set:
- `AWS_ACCESS_KEY_ID`
- `AWS_SECRET_ACCESS_KEY`
- `AWS_REGION`
- `ECR_REGISTRY` (e.g., `<your-account-id>.dkr.ecr.<your-region>.amazonaws.com`)
- `ECR_REPOSITORY` (e.g., `todo-app`)
- `ECS_CLUSTER`
- `ECS_SERVICE`

## API Documentation
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## License
MIT
