# TGStart - Minecraft Spigot/Paper Plugin

A comprehensive Grace Mode system that automatically activates when the server starts, providing PvP protection for a configurable duration.

## Features

### 1. Grace Mode System
- Automatically starts when the server starts
- Configurable grace duration in seconds
- PvP between players is completely disabled during Grace Mode
- Automatic PvP re-enable when Grace Mode ends

### 2. BossBar Loading System
- Dynamic BossBar displays to all online players during Grace Mode
- Progress bar fills from 0% to 100% based on elapsed time
- Fully configurable title, color, and style
- Automatically disappears when Grace Mode ends

### 3. Title and Chat Messages
- Configurable start and end messages
- Title and subtitle support with color codes
- Messages sent to all players at key moments

### 4. Mid-Time Reminder
- Configurable reminder shown at specific time before end
- Example: "3 Minutes left until Grace Mode ends"
- Fully customizable title and subtitle

### 5. Last 5 Seconds Countdown
- Dramatic countdown timer in the final 5 seconds
- Shows: 5, 4, 3, 2, 1 with customizable styling
- Configurable title and subtitle format

### 6. In-Game Settings GUI
- Full GUI-based configuration editor
- Edit grace time, BossBar settings, messages, and titles
- Live preview with save/cancel options
- Changes only saved when Save button is clicked

## Commands

All commands require the `tgstart.admin` permission.

- `/tgstart start` - Manually start Grace Mode
- `/tgstart stop` - Manually stop Grace Mode
- `/tgstart reload` - Reload configuration files
- `/tgstart settings` - Open the settings GUI

Aliases: `/tgs`

## Permissions

- `tgstart.admin` - Access to all TGStart commands (default: op)

## Configuration Files

### config.yml
Controls the main plugin behavior:
- Grace time duration
- BossBar settings (enabled, title, color, style)
- Reminder time
- Countdown settings

### messages.yml
Controls all text displayed to players:
- Plugin prefix
- Start/end messages
- Start/end titles and subtitles
- Reminder messages
- Countdown messages
- PvP blocked message

## Building the Plugin

### Requirements
- Java 17 or higher
- Maven 3.6 or higher

### Build Instructions

1. Clone or download the repository
2. Navigate to the project directory
3. Run the build command:
   ```bash
   mvn clean package
   ```
4. The compiled plugin JAR will be in the `target/` directory
5. Copy `TGStart-1.0.0.jar` to your server's `plugins/` folder

## Installation

1. Download or build the plugin JAR file
2. Place it in your server's `plugins/` folder
3. Start or restart your server
4. The plugin will automatically generate default configuration files
5. Configure the plugin using `/tgstart settings` or by editing the YAML files

## Default Configuration

The plugin comes with sensible defaults:
- Grace time: 600 seconds (10 minutes)
- BossBar: Enabled, yellow color, solid style
- Reminder: 180 seconds (3 minutes) before end
- Countdown: Enabled for last 5 seconds

## Color Codes

All messages support Minecraft color codes using `&`:
- `&0-&9, &a-&f` - Colors
- `&l` - Bold
- `&n` - Underline
- `&o` - Italic
- `&r` - Reset

Example: `&6&lGRACE MODE` = Bold yellow "GRACE MODE"

## Support

For issues, questions, or feature requests, please refer to the plugin documentation or contact the development team.

## Technical Details

### Project Structure
```
src/main/java/com/tgstart/plugin/
├── TGStart.java (Main plugin class)
├── commands/
│   └── TGStartCommand.java
├── gui/
│   ├── SettingsGUI.java
│   └── ChatInputListener.java
├── listeners/
│   └── PvPListener.java
└── managers/
    ├── BossBarManager.java
    ├── ConfigManager.java
    ├── GraceManager.java
    └── MessageManager.java
```

### Dependencies
- Paper API 1.20.4 (provided by server)

## License

This plugin is provided as-is for Minecraft server administration purposes.
