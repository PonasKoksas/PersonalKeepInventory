# PersonalKeepInventory - Deployment Guide for Your Infrastructure

This guide is tailored for your specific Proxmox setup as documented in your infrastructure files.

## Your Infrastructure Context

**Minecraft Server VM:**
- VM ID: 100
- IP Address: 192.168.0.60
- OS: Ubuntu-based
- RAM: 6GB
- Remote Access: Via Twingate VPN

**Proxmox Host:**
- IP Address: 192.168.0.20
- Admin Users: root@pam, admin@pam (both with 2FA)

## Deployment Methods

### Method 1: Build on Proxmox Host, Deploy to VM (Recommended)

This method builds on your Proxmox host and copies to the Minecraft server VM.

**Step 1: Transfer plugin source to Proxmox**

From your workstation (via Twingate):
```bash
# SCP the entire directory to Proxmox
scp -r PersonalKeepInventory/ root@192.168.0.20:/root/

# Or use rsync for faster transfers
rsync -avz PersonalKeepInventory/ root@192.168.0.20:/root/PersonalKeepInventory/
```

**Step 2: SSH to Proxmox and build**

```bash
# Connect via Twingate
ssh root@192.168.0.20

# Navigate to project
cd /root/PersonalKeepInventory

# Install Maven if not present
apt update
apt install maven -y

# Build the plugin
./build.sh
# Or manually: mvn clean package
```

**Step 3: Deploy to Minecraft VM**

From Proxmox host:
```bash
# Copy to Minecraft server (adjust path as needed)
scp target/PersonalKeepInventory-1.0.0.jar minecraft@192.168.0.60:/opt/minecraft/plugins/

# Or if minecraft user doesn't have SSH, use your user and sudo
scp target/PersonalKeepInventory-1.0.0.jar your_user@192.168.0.60:/home/your_user/
ssh your_user@192.168.0.60
sudo mv /home/your_user/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar
```

**Step 4: Restart Minecraft server**

```bash
# SSH to VM 100
ssh your_user@192.168.0.60

# Restart Minecraft server (adjust command to your setup)
sudo systemctl restart minecraft
# Or if using screen/tmux, stop and start manually
```

### Method 2: Build on VM 100 Directly

If you have development tools on the Minecraft VM:

```bash
# SSH to Minecraft server
ssh your_user@192.168.0.60

# Navigate to a build directory
cd /home/your_user/

# Transfer or clone source code
# ... (get source here)

# Install Maven
sudo apt update
sudo apt install maven -y

# Build
cd PersonalKeepInventory
mvn clean package

# Copy to plugins folder
sudo cp target/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar

# Restart server
sudo systemctl restart minecraft
```

### Method 3: Build Locally, Transfer via Twingate

Build on your local machine and transfer through Twingate VPN:

```bash
# Build locally
cd PersonalKeepInventory
mvn clean package

# Connect to Twingate first, then transfer directly to VM 100
scp target/PersonalKeepInventory-1.0.0.jar your_user@192.168.0.60:/home/your_user/

# SSH to VM and move to plugins
ssh your_user@192.168.0.60
sudo mv /home/your_user/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar

# Restart Minecraft
sudo systemctl restart minecraft
```

## Post-Installation Verification

1. **Check plugin loaded successfully**

```bash
# View server logs
sudo tail -f /opt/minecraft/logs/latest.log
# Or wherever your logs are located

# Look for:
# [Server] [PersonalKeepInventory] PersonalKeepInventory has been enabled!
# [Server] [PersonalKeepInventory] Loaded 0 players with keep inventory enabled
```

2. **Test in-game**

Connect to your server via Minecraft and run:
```
/pki help
```

You should see the help menu if the plugin loaded correctly.

3. **Test functionality**

```
/pki enable <your_username>
/pki check <your_username>
# Should show: "Your username has keep inventory ENABLED"
```

## Integration with Your Backup System

Your infrastructure has automated daily backups at 3 AM. The plugin's data files will be included:

**Backed up files:**
- `/opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar` (plugin itself)
- `/opt/minecraft/plugins/PersonalKeepInventory/config.yml` (configuration)
- `/opt/minecraft/plugins/PersonalKeepInventory/players.yml` (player data)

These are automatically included in your VM 100 backups to:
- Local: `/mnt/StorageBig/dump` (7 days retention)
- Cloud: `onedrive:MinecraftBackups` (30 days retention)

No additional backup configuration needed! ✅

## Troubleshooting for Your Setup

### Cannot connect to VM 100
```bash
# Verify Twingate is connected
# Check Twingate app on your device

# Verify VM is running
ssh root@192.168.0.20
qm status 100
# Should show "status: running"

# Check VM network
qm config 100 | grep net
# Verify IP is 192.168.0.60
```

### Plugin not loading
```bash
# SSH to Minecraft VM
ssh your_user@192.168.0.60

# Check Java version (needs 17+)
java -version

# Check file permissions
ls -la /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar
# Should be readable by minecraft user

# Check server logs
sudo tail -100 /opt/minecraft/logs/latest.log | grep -i "personalkeepinventory\|error"
```

### Build fails on Proxmox
```bash
# Check Java version
java -version
# Need Java 17+

# Update if needed
apt update
apt install openjdk-17-jdk -y

# Set default Java version
update-alternatives --config java
```

## Updating the Plugin

When you make changes to the plugin code:

```bash
# 1. SSH to Proxmox (or wherever you build)
ssh root@192.168.0.20

# 2. Update source code
cd /root/PersonalKeepInventory
# Make your changes...

# 3. Rebuild
mvn clean package

# 4. Backup old version (optional but recommended)
ssh minecraft@192.168.0.60 "cp /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/PersonalKeepInventory-backup-$(date +%Y%m%d).jar"

# 5. Deploy new version
scp target/PersonalKeepInventory-1.0.0.jar your_user@192.168.0.60:/home/your_user/
ssh your_user@192.168.0.60
sudo mv /home/your_user/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar

# 6. Restart Minecraft server
sudo systemctl restart minecraft
```

## Security Considerations

✅ Your security posture already covers this plugin:

1. **Network Security**
   - Plugin doesn't open any ports
   - Access via in-game commands only
   - Protected by your Twingate VPN setup

2. **Permissions**
   - Only OPs can use admin commands
   - No player-facing exploits

3. **Data Storage**
   - Stores only UUIDs (no sensitive data)
   - Included in your automated backups

4. **Firewall**
   - No changes needed to your Proxmox or MikroTik firewalls
   - Plugin runs entirely within VM 100

## Quick Reference

**Build command:**
```bash
mvn clean package
```

**Deploy to VM 100:**
```bash
scp target/PersonalKeepInventory-1.0.0.jar your_user@192.168.0.60:/home/your_user/
```

**In-game test:**
```
/pki help
/pki enable Steve
/pki list
```

**Check logs:**
```bash
ssh your_user@192.168.0.60
sudo tail -f /opt/minecraft/logs/latest.log | grep PersonalKeep
```

## Support Resources

Your infrastructure documentation:
- Network topology: See infrastructure-diagram.md
- VM configuration: See infrastructure-documentation.md
- Backup procedures: See backup-system-guide.md
- Security: See proxmox-security-hardening-guide.md

Happy plugin deployment! 🎮
