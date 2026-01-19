# PersonalKeepInventory Plugin

A Minecraft Bukkit/Spigot plugin that allows server administrators to enable keep inventory for specific players independently of the global `keepInventory` gamerule.

## Features

- ✅ Per-player keep inventory settings
- ✅ Persistent across server restarts
- ✅ Works independently of the global gamerule
- ✅ Simple admin commands
- ✅ Player notifications (configurable)
- ✅ List management for tracking enabled players
- ✅ Lightweight and efficient

## Requirements

- Minecraft Server (Spigot/Paper/Bukkit) 1.16+
- Java 17 or higher
- Maven (for building from source)

## Installation

### Method 1: Pre-built JAR (Recommended)

1. Download the latest `PersonalKeepInventory-1.0.0.jar` from releases
2. Place it in your server's `plugins/` folder
3. Restart your server
4. Configure settings in `plugins/PersonalKeepInventory/config.yml` if needed

### Method 2: Build from Source

1. Clone or download this repository
2. Navigate to the project directory
3. Run Maven build:
   ```bash
   mvn clean package
   ```
4. Find the compiled JAR in `target/PersonalKeepInventory-1.0.0.jar`
5. Copy to your server's `plugins/` folder
6. Restart your server

## Commands

All commands require the `personalkeepinventory.admin` permission (default: OP).

| Command | Description | Aliases |
|---------|-------------|---------|
| `/pki enable <player>` | Enable keep inventory for a player | `/keepinv`, `/ki` |
| `/pki disable <player>` | Disable keep inventory for a player | |
| `/pki toggle <player>` | Toggle keep inventory for a player | |
| `/pki check <player>` | Check if a player has keep inventory enabled | `/pki status` |
| `/pki list` | List all players with keep inventory enabled | |
| `/pki reload` | Reload configuration | |
| `/pki help` | Show help message | |

## Usage Examples

### Enable keep inventory for a player
```
/pki enable Steve
```
Output: `Enabled keep inventory for Steve`

### Disable keep inventory for a player
```
/pki disable Steve
```
Output: `Disabled keep inventory for Steve`

### Toggle keep inventory
```
/pki toggle Alex
```
Output: `Enabled keep inventory for Alex` (or Disabled if already enabled)

### Check a player's status
```
/pki check Steve
```
Output: `Steve has keep inventory ENABLED` (or DISABLED)

### List all players with keep inventory
```
/pki list
```
Output:
```
Players with keep inventory enabled:
  - Steve (online)
  - Alex (offline)
Total: 2 players
```

## Configuration

The plugin creates a `config.yml` file in `plugins/PersonalKeepInventory/`:

```yaml
# Send a message to the player when they die and keep their inventory
notify-on-death: true

# Notify players when their keep inventory status is changed by an admin
notify-player: true
```

### Configuration Options

- `notify-on-death` (default: `true`)
  - When enabled, players receive a message when they die and keep their inventory
  - Message: "Your items were kept due to personal keep inventory!"

- `notify-player` (default: `true`)
  - When enabled, players are notified when an admin changes their keep inventory status
  - Messages: "Keep inventory has been enabled for you!" or "Keep inventory has been disabled for you!"

## Permissions

| Permission | Description | Default |
|------------|-------------|---------|
| `personalkeepinventory.admin` | Access to all plugin commands | OP |

## How It Works

1. When an admin enables keep inventory for a player, their UUID is stored in `players.yml`
2. When that player dies, the plugin intercepts the death event
3. If the player has personal keep inventory enabled:
   - Prevents item drops
   - Prevents experience loss
   - Keeps inventory and levels
4. Settings persist across server restarts

## Important Notes

- ⚠️ This plugin works **independently** of the global `/gamerule keepInventory` setting
- ⚠️ Personal settings take precedence - if a player has it enabled here, they keep inventory even if the gamerule is off
- ⚠️ If the global gamerule is ON, all players keep inventory (this plugin adds granular control when gamerule is OFF)
- ⚠️ Player data is stored by UUID, so it persists even if players change their username

## File Structure

```
plugins/PersonalKeepInventory/
├── config.yml          # Plugin configuration
└── players.yml         # Stored player UUIDs
```

## Data Storage

Player UUIDs are stored in `plugins/PersonalKeepInventory/players.yml`:

```yaml
players:
- "UUID-of-player-1"
- "UUID-of-player-2"
- "UUID-of-player-3"
```

This file is automatically managed by the plugin. Manual editing is not recommended.

## Troubleshooting

### Plugin not loading
- Check server logs for errors
- Verify you're using Java 17 or higher
- Ensure the JAR is in the `plugins/` folder
- Make sure your server is Bukkit/Spigot/Paper compatible

### Commands not working
- Check that you have OP or the `personalkeepinventory.admin` permission
- Try the full command: `/personalkeepinventory` instead of `/pki`
- Check for plugin conflicts

### Player not keeping inventory
- Verify the player is added: `/pki check <player>`
- Check if the player is online when testing
- Review server logs for any errors
- Try `/pki reload` to refresh the configuration

### Data not persisting after restart
- Check file permissions on `plugins/PersonalKeepInventory/players.yml`
- Verify the plugin saved successfully (check server logs on shutdown)
- Make sure the server shut down gracefully (not force-killed)

## Development

### Project Structure
```
PersonalKeepInventory/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/yourname/personalkeepinventory/
│       │       ├── PersonalKeepInventory.java    # Main plugin class
│       │       └── ConfigManager.java            # Data persistence
│       └── resources/
│           ├── plugin.yml                        # Plugin metadata
│           └── config.yml                        # Default configuration
├── pom.xml                                       # Maven build file
└── README.md                                     # This file
```

### Building

```bash
# Clean and build
mvn clean package

# Skip tests (if any)
mvn clean package -DskipTests

# Install to local Maven repository
mvn clean install
```

The compiled JAR will be in the `target/` directory.

### API Version

This plugin targets Spigot API version 1.20+, but should work with older versions (1.16+) as it uses standard Bukkit APIs.

## Support

For issues, questions, or suggestions:
1. Check the troubleshooting section above
2. Review server logs for error messages
3. Ensure you're using a compatible Minecraft version

## License

This plugin is provided as-is for personal and server use.

## Changelog

### Version 1.0.0
- Initial release
- Per-player keep inventory management
- Admin commands (enable, disable, toggle, check, list)
- Persistent data storage
- Configurable notifications
- Full Bukkit/Spigot/Paper compatibility

## Credits

Developed for personal Minecraft server infrastructure on Proxmox.
