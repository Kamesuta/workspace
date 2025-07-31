# Project Structure - PvP Handicap Balancer

## Root Directory Organization
```
/workspace/
├── .kiro/                    # Kiro spec-driven development files
│   ├── specs/               # Feature specifications
│   └── steering/            # Project steering documents
├── .claude/                  # Claude AI assistant configuration
│   └── commands/            # Custom slash commands
├── src/                      # Source code directory
├── target/                   # Build output directory (generated)
├── pom.xml                   # Maven project configuration
└── CLAUDE.md                 # AI assistant instructions
```

## Subdirectory Structures

### Source Code (`src/`)
```
src/
├── main/
│   ├── java/                 # Java source files
│   │   └── com/
│   │       └── kamesuta/
│   │           └── pvphandi/
│   │               └── PvPHandicapBalancer.java  # Main plugin class
│   └── resources/            # Plugin resources
│       └── plugin.yml        # Bukkit plugin descriptor
└── test/                     # Test directory (future)
    ├── java/                # Java test files
    └── resources/           # Test resources
```

### Build Output (`target/`) - Generated
```
target/
├── classes/                  # Compiled Java classes
├── generated-sources/        # Auto-generated source files
├── maven-archiver/          # Maven archive metadata
├── maven-status/            # Maven build status
├── test-classes/            # Compiled test classes
└── pvphandi-1.0-SNAPSHOT.jar  # Final plugin JAR
```

## Code Organization Patterns

### Package Structure
- **Root Package**: `com.kamesuta.pvphandi`
- **Sub-packages** (planned):
  - `commands` - Command handlers and executors
  - `listeners` - Event listeners for game mechanics
  - `handicap` - Core handicap calculation logic
  - `storage` - Player data persistence
  - `config` - Configuration management
  - `utils` - Utility classes and helpers
  - `api` - Public API for other plugins

### Class Organization
- **Main Plugin Class**: `PvPHandicapBalancer` extends `JavaPlugin`
- **Listeners**: Implement `Listener` interface, one per feature area
- **Commands**: Implement `CommandExecutor` or `TabExecutor`
- **Data Classes**: Use records for immutable data structures
- **Services**: Stateless service classes for business logic

## File Naming Conventions
- **Java Classes**: PascalCase (e.g., `HandicapCalculator.java`)
- **Interfaces**: Prefixed with 'I' or descriptive (e.g., `IHandicapProvider.java`)
- **Test Classes**: Suffix with 'Test' (e.g., `HandicapCalculatorTest.java`)
- **Configuration Files**: lowercase with hyphens (e.g., `handicap-config.yml`)
- **Resource Files**: lowercase with underscores (e.g., `default_messages.yml`)

## Import Organization
Standard import order:
1. Java standard library (`java.*`, `javax.*`)
2. Third-party libraries (`org.bukkit.*`, `io.papermc.*`)
3. Project imports (`com.kamesuta.pvphandi.*`)

Imports are organized alphabetically within each group, with static imports at the end.

## Key Architectural Principles

### Separation of Concerns
- **Plugin Lifecycle**: Main class handles only initialization and shutdown
- **Event Handling**: Dedicated listener classes for each feature area
- **Business Logic**: Separate service classes independent of Bukkit API
- **Data Access**: Repository pattern for player data persistence

### Dependency Management
- **Minimal External Dependencies**: Rely primarily on Paper API
- **Provided Dependencies**: Server libraries marked as 'provided' scope
- **Test Dependencies**: Isolated to test scope only

### Performance Considerations
- **Async Operations**: Database and file I/O on separate threads
- **Event Priority**: Careful ordering to avoid conflicts with other plugins
- **Caching Strategy**: In-memory caches for frequently accessed data
- **Resource Management**: Proper cleanup in onDisable()

### Configuration Philosophy
- **Sensible Defaults**: Works out-of-the-box without configuration
- **Incremental Complexity**: Basic options visible, advanced options documented
- **Hot Reload**: Configuration changes without server restart where possible
- **Validation**: Comprehensive validation with helpful error messages

### Testing Strategy
- **Unit Tests**: Core logic tested independently of Minecraft
- **Integration Tests**: MockBukkit for plugin functionality
- **Manual Testing**: Documented test scenarios for in-game verification
- **Performance Tests**: Benchmarks for handicap calculations