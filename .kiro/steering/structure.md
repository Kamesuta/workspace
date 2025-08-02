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
  - `commands` - Command handlers and executors for /handi commands
  - `models` - Data models (HandicapData, ParameterData records)
  - `services` - Business logic services
    - `HandicapManager` - Scoreboard handicap management
    - `ParameterManager` - Parameter system management
    - `DataPackGenerator` - Data pack file generation
  - `utils` - Utility classes and helpers

### Class Organization
- **Main Plugin Class**: `PvPHandicapBalancer` extends `JavaPlugin`
- **Command Handler**: `HandicapCommandHandler` implements `TabExecutor` for `/handi` commands
- **Data Models**: Java 21 records for immutable data
  - `HandicapData` - Player handicap information
  - `ParameterData` - System parameter configuration
  - `DataPackFile` - Data pack file structure
- **Service Classes**: Business logic components
  - `HandicapManager` - Manages handicap scoreboard
  - `ParameterManager` - Manages parameter scoreboard and commands
  - `DataPackGenerator` - Generates and updates data packs
  - `PlayerInfoService` - Handles player information display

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

## Generated Data Pack Structure
The plugin generates two data packs in the world folder:

### System Data Pack (`world/datapacks/pvphandi/`)
```
pvphandi/
├── pack.mcmeta                             # Data pack metadata
└── data/
    └── pvphandi/
        └── functions/
            ├── param.mcfunction            # Parameter initialization
            ├── tick.mcfunction             # Per-tick execution
            └── commands/                   # Parameter command functions
                └── <param_name>.mcfunction # Individual parameter commands
```

### Player Data Pack (`world/datapacks/pvphandi_players/`)
```
pvphandi_players/
├── pack.mcmeta                             # Data pack metadata
└── data/
    └── pvphandi_players/
        └── functions/
            └── init.mcfunction             # Player handicap initialization
```

### Data Pack Integration
- **Automatic Generation**: Created on plugin enable, updated on changes
- **Persistence**: Survives plugin removal, portable between servers
- **Manual Editing**: Administrators can modify .mcfunction files directly
- **Hot Reload**: Changes apply with `/reload` or `/handi reload`