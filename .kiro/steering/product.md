# Product Overview - PvP Handicap Balancer

## Product Overview
PvP Handicap Balancer is a Minecraft server plugin inspired by Ultimate Chicken Horse's handicap system. It provides manual handicap multipliers that server administrators can adjust to balance skill differences between players. The plugin uses Minecraft's native scoreboard system and generates data packs for persistence, ensuring handicap settings remain active even after the plugin is removed.

## Core Features
- **Manual Handicap Multipliers**: Administrators manually set handicap values (0-200) for each player
- **Scoreboard-based System**: Uses single `handicap` scoreboard for simple, native Minecraft integration
- **Data Pack Generation**: Creates persistent data packs that work without the plugin
- **Parameter System**: Customizable parameters for fine-tuning gameplay mechanics
- **Command-based Management**: Comprehensive command system for handicap and parameter control

## Target Use Case
- **Mixed Skill Servers**: Communities with players ranging from beginners to PvP experts
- **Training Environments**: Servers focused on helping players improve their PvP skills
- **Tournament Servers**: Competitive environments where administrators manually balance matches
- **Family-Friendly Servers**: Communities wanting inclusive PvP experiences for all ages
- **Custom Game Modes**: Servers implementing unique gameplay with adjustable player attributes

## Key Value Proposition
- **Manual Control**: Full administrator control over player handicaps for precise balancing
- **Persistence**: Data pack system ensures settings survive plugin removal or server migration
- **Native Integration**: Uses Minecraft's scoreboard system for seamless compatibility
- **Customizability**: Parameter system allows for complex gameplay modifications
- **Simplicity**: Easy-to-understand percentage-based handicap system (100 = normal)

## Business Context
This plugin addresses the need for manual skill balancing in Minecraft PvP servers. By providing administrators with direct control over player handicaps through a simple percentage system, servers can create fair matches regardless of player skill differences. The data pack generation ensures that balance settings are portable and persistent, making it ideal for tournament organizers and community server administrators.

## Command Structure
The plugin provides a hierarchical command system under `/handi`:
- **Player Management**: `/handi player <player> <value>` - Set player handicaps
- **Parameter Management**: `/handi param add/remove/list/set` - Manage system parameters
- **Parameter Commands**: `/handi param_cmd <name> [command]` - Associate commands with parameters
- **System Commands**: `/handi reload` - Reload configurations
- **Information**: `/handi info [player]` - View handicap information (available to all players)