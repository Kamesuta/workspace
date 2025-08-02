# Technology Stack - PvP Handicap Balancer

## Architecture
**Plugin Architecture**: Bukkit/Spigot/Paper plugin architecture
- Event-driven system responding to Minecraft server events
- Modular design with separate components for different features
- Stateless request handling with persistent player data storage
- Asynchronous processing for performance-critical operations

## Backend
**Language**: Java 21
- Modern Java features including records, pattern matching, and virtual threads
- Strong typing for reliable plugin behavior
- Extensive ecosystem of Minecraft-specific libraries

**Framework**: Paper API 1.21
- Latest Minecraft server API with performance optimizations
- Full access to server internals and player data
- Event system for real-time game mechanics modification
- Built on Spigot/Bukkit for maximum compatibility

**Build Tool**: Apache Maven 3.x
- Dependency management through Maven Central and Paper repositories
- Plugin packaging with maven-shade-plugin for fat JAR creation
- Automated resource filtering for plugin.yml generation

## Development Environment
**Required Tools**:
- JDK 21 or higher
- Maven 3.6 or higher
- Git for version control
- IDE with Java support (IntelliJ IDEA, Eclipse, VS Code)

**Recommended Setup**:
- Paper test server (1.21+) for local development
- MockBukkit for unit testing
- JUnit 5 for test framework

## Common Commands
```bash
# Build the plugin
mvn clean package

# Run tests
mvn test

# Install to local Maven repository
mvn install

# Clean build artifacts
mvn clean

# Compile without packaging
mvn compile

# Generate project documentation
mvn javadoc:javadoc
```

## Dependencies
**Core Dependencies**:
- `paper-api`: 1.21-R0.1-SNAPSHOT (provided)
- Minecraft server runtime libraries (provided by server)

**Test Dependencies**:
- `mockbukkit-v1.21`: 4.0.0 - Minecraft server mocking framework
- `junit-jupiter`: 5.13.4 - Modern testing framework

**Build Dependencies**:
- `maven-compiler-plugin`: 3.13.0 - Java compilation
- `maven-surefire-plugin`: 3.5.3 - Test execution
- `maven-shade-plugin`: 3.5.3 - JAR packaging with dependencies

## Environment Variables
No specific environment variables required for basic development. Server administrators may configure:
- `JAVA_OPTS`: JVM options for server performance
- `MINECRAFT_OPTS`: Additional Minecraft server parameters

## Port Configuration
**Default Minecraft Server Ports**:
- `25565`: Default Minecraft server port (TCP)
- `25575`: RCON port for remote administration (optional)
- `8123`: Dynmap web interface (if installed)

## Repository Configuration
**Maven Repositories**:
- Paper Repository: https://repo.papermc.io/repository/maven-public/
- Sonatype OSS: https://oss.sonatype.org/content/groups/public/
- Maven Central: Default repository for standard dependencies

## Plugin Integration Points
- **Bukkit Event API**: Core event handling system
- **Command API**: Player and console command processing with tab completion
- **Scoreboard API**: Native Minecraft scoreboard manipulation for handicap values
- **Data Pack API**: File system access for generating Minecraft data packs
- **Configuration API**: YAML-based configuration management
- **Scheduler API**: Task scheduling and asynchronous execution
- **Player Data API**: Access to player statistics and properties

## Key APIs Used
**Scoreboard Management**:
- `Scoreboard`: Main interface for scoreboard operations
- `Objective`: Represents scoreboard objectives (handicap, handi_params)
- `Score`: Individual player scores within objectives
- `ScoreboardManager`: Server-wide scoreboard management

**Data Pack Generation**:
- Java NIO for file operations
- JSON generation for pack.mcmeta files
- Minecraft function (.mcfunction) file creation
- Directory structure management for data pack compliance