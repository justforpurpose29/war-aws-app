# Java Web Application Deployment on AWS EC2

This repository contains a simple Java Servlet Web Application packaged as a `.war` file and deployed on an AWS EC2 (Ubuntu) instance using Apache Tomcat 9 and Apache Maven.

---

## 📁 Project Structure

```text
war-aws-app/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── HelloServlet.java
        └── webapp/
            └── WEB-INF/
                └── web.xml
```

Local Development & Git Workflow
Follow these steps to set up the project locally and push it to GitHub:

1. Initialize Git and Link Repository

   ```
   git init
   ```
```
git remote add origin [https://github.com/justforpurpose29/war-aws-app.git]

```
2. Save Changes and Push to GitHub

# Stage all files

```
git add .
```

# Commit changes

```
git commit -m "Completed project structure with web.xml and servlet"
```

# Push to Main branch

```
git push origin main

```

☁️ AWS EC2 Deployment Steps (Ubuntu)
Connect to your EC2 instance via SSH and execute the following commands to install dependencies, build, and deploy the application.

Step 1: Connect to EC2 Instance

```
ssh -i "your-key.pem" ubuntu@<YOUR_EC2_PUBLIC_IP>

```

Step 2: Update Server & Install Java, Maven, and Git

```
# Update package list
sudo apt update -y

```

# Install OpenJDK 17, Maven, and Git

```
sudo apt install openjdk-17-jdk maven git -y

```

Step 3: Install and Setup Apache Tomcat 9

# Navigate to opt directory

```
cd /opt

```

# Download Tomcat 9 archive

```
sudo wget [https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.85/bin/apache-tomcat-9.0.85.tar.gz](https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.85/bin/apache-tomcat-9.0.85.tar.gz)

```

# Extract the archive

```
sudo tar -xvzf apache-tomcat-9.0.85.tar.gz

```

# Rename folder for convenience

```
sudo mv apache-tomcat-9.0.85 tomcat
```

# Grant execution permissions to Tomcat scripts

```
sudo chmod +x /opt/tomcat/bin/*.sh

```

Step 4: Clone the Project from GitHub

# Return to home directory

```
cd ~
```
# Clone the repository using HTTPS
```
git clone [https://github.com/justforpurpose29/war-aws-app.git](https://github.com/justforpurpose29/war-aws-app.git)
```

Step 5: Build the Application (Generate WAR file)

# Move into the project directory
```
cd war-aws-app
```

# Build and package the application using Maven
```
mvn clean package
```

Note: This will generate a war-aws-app.war file inside the target/ directory.

Step 6: Deploy to Tomcat and Start Server

# Copy the WAR file to Tomcat's webapps directory

```
cp target/war-aws-app.war /opt/tomcat/webapps/
```

# Start Apache Tomcat Server

```
/opt/tomcat/bin/startup.sh
```

🚀 How to Access the App
1. Ensure that Port 8080 is allowed in your AWS EC2 Security Group Inbound Rules.
2. Open your browser and navigate to:

```
http://<YOUR_EC2_PUBLIC_IP>:8080/war-aws-app/hello
```
