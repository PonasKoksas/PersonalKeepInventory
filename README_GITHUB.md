# PersonalKeepInventory Plugin

[![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)](https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases)
[![Minecraft](https://img.shields.io/badge/minecraft-1.16%2B-green.svg)](https://www.spigotmc.org/)
[![License](https://img.shields.io/badge/license-MIT-yellow.svg)](LICENSE)
[![Java](https://img.shields.io/badge/java-17%2B-orange.svg)](https://www.oracle.com/java/)

A Minecraft Bukkit/Spigot plugin that allows server administrators to enable keep inventory for specific players independently of the global `keepInventory` gamerule.

## ✨ Features

- ✅ Per-player keep inventory settings
- ✅ Persistent across server restarts
- ✅ Works independently of the global gamerule
- ✅ Simple admin commands
- ✅ Player notifications (configurable)
- ✅ List management for tracking enabled players
- ✅ Lightweight and efficient
- ✅ UUID-based storage (survives username changes)

## 📋 Requirements

- Minecraft Server (Spigot/Paper/Bukkit) 1.16+
- Java 17 or higher
- Maven (for building from source)

## 🚀 Quick Start

### Download Pre-built Plugin

1. Go to [Releases](https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases)
2. Download `PersonalKeepInventory-1.0.0.jar`
3. Place in your server's `plugins/` folder
4. Restart your server
5. Test with `/pki help`

### Build from Source

```bash
# Clone the repository
git clone https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
cd PersonalKeepInventory

# Build with Maven
mvn clean package

# Find compiled JAR in target/
cp target/PersonalKeepInventory-1.0.0.jar /your/server/plugins/
```

## 📖 Commands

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

## 💡 Usage Examples

### Enable keep inventory for a player
```
/pki enable Steve
```
Output: `✅ Enabled keep inventory for Steve`

### Check a player's status
```
/pki check Steve
```
Output: `✅ Steve has keep inventory ENABLED`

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

### Toggle keep inventory (quick enable/disable)
```
/pki toggle Julius
```

## ⚙️ Configuration

The plugin creates a `config.yml` file in `plugins/PersonalKeepInventory/`:

```yaml
# Send a message to the player when they die and keep their inventory
notify-on-death: true

# Notify players when their keep inventory status is changed by an admin
notify-player: true
```

## 🔒 Permissions

| Permission | Description | Default |
|------------|-------------|---------|
| `personalkeepinventory.admin` | Access to all plugin commands | OP |

## 🎯 How It Works

1. When an admin enables keep inventory for a player, their UUID is stored
2. When that player dies, the plugin intercepts the death event
3. If the player has personal keep inventory enabled:
   - Prevents item drops
   - Prevents experience loss
   - Keeps inventory and levels
4. Settings persist across server restarts

## ⚠️ Important Notes

- This plugin works **independently** of the global `/gamerule keepInventory` setting
- Personal settings take precedence - if a player has it enabled here, they keep inventory even if the gamerule is off
- If the global gamerule is ON, all players keep inventory (this plugin adds granular control when gamerule is OFF)
- Player data is stored by UUID, so it persists even if players change their username

## 📁 File Structure

```
plugins/PersonalKeepInventory/
├── config.yml          # Plugin configuration
└── players.yml         # Stored player UUIDs
```

## 🔧 Building

```bash
# Clean and build
mvn clean package

# Skip tests (if any)
mvn clean package -DskipTests
```

The compiled JAR will be in the `target/` directory.

## 🐛 Troubleshooting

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

## 📚 Documentation

- **[QUICKSTART.md](QUICKSTART.md)** - 5-minute setup guide
- **[DEPLOYMENT.md](DEPLOYMENT.md)** - Deployment instructions
- **[TESTING.md](TESTING.md)** - Complete test suite
- **[GITHUB_SETUP.md](GITHUB_SETUP.md)** - GitHub repository setup
- **[PROJECT_OVERVIEW.md](PROJECT_OVERVIEW.md)** - Complete project overview

## 🤝 Contributing

Contributions are welcome! Here's how:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Built for personal Minecraft server infrastructure
- Inspired by the need for granular keep inventory control
- Thanks to the Spigot/Bukkit community

## 📞 Support

- **Issues:** [GitHub Issues](https://github.com/YOUR-USERNAME/PersonalKeepInventory/issues)
- **Documentation:** See docs folder
- **Wiki:** [GitHub Wiki](https://github.com/YOUR-USERNAME/PersonalKeepInventory/wiki) (coming soon)

## 🔮 Roadmap

Future enhancements being considered:
- [ ] Web dashboard for management
- [ ] Discord integration
- [ ] Economy plugin integration
- [ ] Group/role support
- [ ] Time-based expiration
- [ ] MySQL/SQLite backend
- [ ] Statistics tracking
- [ ] Multi-world support

## 📊 Version History

### v1.0.0 (2025-01-19)
- Initial release
- Core keep inventory functionality
- Admin commands (enable, disable, toggle, check, list)
- Persistent data storage
- Configurable notifications
- Full Bukkit/Spigot/Paper compatibility

---

**Made with ❤️ for Minecraft server administrators**

[⬆ Back to top](#personalkeepinventory-plugin)
