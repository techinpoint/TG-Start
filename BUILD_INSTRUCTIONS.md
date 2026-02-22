# Build Instructions for TGStart Plugin

## Prerequisites

You need to have the following installed on your system:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://adoptium.net/
   - Verify installation: `java -version`

2. **Apache Maven 3.6 or higher**
   - Download from: https://maven.apache.org/download.cgi
   - Or install via package manager:
     - Ubuntu/Debian: `sudo apt-get install maven`
     - macOS: `brew install maven`
     - Windows: Download and add to PATH
   - Verify installation: `mvn -version`

## Building the Plugin

### Step 1: Navigate to Project Directory
```bash
cd /path/to/TGStart
```

### Step 2: Clean and Build
```bash
mvn clean package
```

This command will:
- Download all dependencies (Paper API)
- Compile the Java source code
- Package everything into a JAR file

### Step 3: Locate the Plugin JAR
After successful build, the plugin JAR will be located at:
```
target/TGStart-1.0.0.jar
```

## Installation

1. Copy the JAR file to your Minecraft server's `plugins/` directory:
   ```bash
   cp target/TGStart-1.0.0.jar /path/to/your/server/plugins/
   ```

2. Start or restart your Minecraft server

3. The plugin will automatically generate configuration files in `plugins/TGStart/`

## Troubleshooting

### Maven Not Found
If you get "mvn: command not found", Maven is not installed or not in your PATH.
- Install Maven using the instructions above
- Verify with `mvn -version`

### Java Version Error
If you get Java version errors:
- Ensure you have JDK 17 or higher installed
- Check with `java -version`
- Set JAVA_HOME environment variable if needed

### Build Failures
If the build fails:
1. Try cleaning the build: `mvn clean`
2. Delete the `.m2/repository` cache and rebuild
3. Ensure you have internet connection (Maven needs to download dependencies)

## Development

For development and testing:

```bash
# Compile without packaging
mvn compile

# Run tests (if any)
mvn test

# Install to local Maven repository
mvn install
```

## Notes

- The plugin requires Paper or Spigot 1.20.4 or compatible versions
- The Paper API is marked as "provided" and will not be included in the JAR
- The plugin uses Maven Shade plugin to create an uber-jar with dependencies
- Source code uses Java 17 features and syntax
