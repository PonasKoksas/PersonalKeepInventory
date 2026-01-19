# Quick Start Guide - PersonalKeepInventory

Get the plugin running in 5 minutes!

## Prerequisites
- ✅ Maven installed
- ✅ Java 17+ installed
- ✅ Access to your Minecraft server (VM 100 at 192.168.0.60)

## Step-by-Step

### 1. Build the Plugin (2 minutes)

```bash
cd PersonalKeepInventory
mvn clean package
```

✅ Success! You'll see: `target/PersonalKeepInventory-1.0.0.jar`

### 2. Deploy to Server (1 minute)

```bash
# Copy to your Minecraft server's plugins folder
# Adjust path and user as needed:
scp target/PersonalKeepInventory-1.0.0.jar minecraft@192.168.0.60:/opt/minecraft/plugins/
```

### 3. Restart Minecraft Server (1 minute)

```bash
ssh your_user@192.168.0.60
sudo systemctl restart minecraft
```

### 4. Test In-Game (1 minute)

Join your server and run:
```
/pki help
```

You should see the plugin's help menu!

## Basic Usage

### Enable keep inventory for a player
```
/pki enable Steve
```

### Check status
```
/pki check Steve
```

### See all players with keep inventory
```
/pki list
```

### Disable for a player
```
/pki disable Steve
```

That's it! 🎉

## Need Help?

- **Full documentation:** See README.md
- **Deployment guide:** See DEPLOYMENT.md (specific to your infrastructure)
- **Troubleshooting:** Check server logs at `/opt/minecraft/logs/latest.log`

## Key Commands Reference

| Command | What it does |
|---------|--------------|
| `/pki enable <player>` | Turn on keep inventory |
| `/pki disable <player>` | Turn off keep inventory |
| `/pki toggle <player>` | Switch on/off |
| `/pki check <player>` | Check current status |
| `/pki list` | Show all enabled players |
| `/pki reload` | Reload config |

## Common Issues

**"Unknown command"**
- Plugin didn't load. Check server logs.
- Try full command: `/personalkeepinventory help`

**"You don't have permission"**
- You need OP status: `/op YourUsername`

**Player not keeping inventory**
- Enable it first: `/pki enable PlayerName`
- Check status: `/pki check PlayerName`

Ready to use! 🚀
