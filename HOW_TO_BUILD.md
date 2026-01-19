# How to Build the PersonalKeepInventory JAR

Since this system doesn't have internet access to download the Spigot API, you'll need to build the JAR on your computer. Don't worry - it's really simple!

## ✅ Method 1: Build on Your Windows PC (5 Minutes)

### Requirements:
- ✅ Git (already installed - you have it!)
- ✅ Java 17+ 
- ✅ Maven

### Step 1: Install Java (if needed)

Check if you have Java:
```powershell
java -version
```

If you don't have Java 17 or higher:
1. Download from: https://adoptium.net/
2. Choose **Temurin 17 (LTS)**
3. Download Windows x64 installer
4. Run it and install with defaults

### Step 2: Install Maven

Check if you have Maven:
```powershell
mvn -version
```

If you don't have Maven:
1. Download from: https://maven.apache.org/download.cgi
2. Get the **Binary zip archive** (apache-maven-3.9.x-bin.zip)
3. Extract to `C:\Program Files\Maven`
4. Add to PATH:
   - Press `Windows + X`, select "System"
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", find "Path", click "Edit"
   - Click "New"
   - Add: `C:\Program Files\Maven\bin`
   - Click OK on everything
5. **Restart PowerShell**

### Step 3: Build the Plugin

```powershell
# Navigate to your plugin folder
cd Desktop\PersonalKeepInventory

# Build it!
mvn clean package

# Wait 1-2 minutes while Maven downloads dependencies and builds...
```

### Step 4: Get Your JAR!

After build completes, your JAR is here:
```
PersonalKeepInventory\target\PersonalKeepInventory-1.0.0.jar
```

**Copy this file to your Minecraft server's plugins folder!**

---

## ✅ Method 2: Build on Your Proxmox Server (Recommended!)

Your Proxmox server already has Maven and Java installed. This is actually the easiest method!

### Step 1: Transfer Files to Proxmox

```powershell
# On your Windows PC, zip the project
# (Or just upload the ZIP you already have)

# Transfer to Proxmox (via Twingate)
scp PersonalKeepInventory.zip root@192.168.0.20:/root/
```

### Step 2: SSH to Proxmox and Build

```bash
# SSH to Proxmox
ssh root@192.168.0.20

# Extract
cd /root
unzip PersonalKeepInventory.zip

# Build
cd PersonalKeepInventory
mvn clean package

# Your JAR is ready!
ls -lh target/*.jar
```

### Step 3: Deploy to Minecraft Server

```bash
# Copy to your Minecraft VM
scp target/PersonalKeepInventory-1.0.0.jar minecraft@192.168.0.60:/opt/minecraft/plugins/

# Or copy to your user first, then move
scp target/PersonalKeepInventory-1.0.0.jar your_user@192.168.0.60:/home/your_user/
ssh your_user@192.168.0.60
sudo mv PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar
```

### Step 4: Restart Minecraft

```bash
sudo systemctl restart minecraft
```

---

## ✅ Method 3: Build on VM 100 (Minecraft Server)

If you want to build directly on your Minecraft server:

```bash
# SSH to VM 100
ssh your_user@192.168.0.60

# Install Maven and Java
sudo apt update
sudo apt install -y maven openjdk-17-jdk

# Upload your plugin source or clone from GitHub
# ... get source here ...

# Build
cd PersonalKeepInventory
mvn clean package

# Copy to plugins
sudo cp target/PersonalKeepInventory-1.0.0.jar /opt/minecraft/plugins/
sudo chown minecraft:minecraft /opt/minecraft/plugins/PersonalKeepInventory-1.0.0.jar

# Restart
sudo systemctl restart minecraft
```

---

## 🎯 Expected Build Output

When Maven builds successfully, you'll see:

```
[INFO] Scanning for projects...
[INFO] 
[INFO] -----------------< com.yourname:PersonalKeepInventory >-----------------
[INFO] Building PersonalKeepInventory 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- maven-clean-plugin:3.1.0:clean (default-clean) @ PersonalKeepInventory ---
[INFO] --- maven-resources-plugin:3.0.2:resources (default-resources) @ PersonalKeepInventory ---
[INFO] --- maven-compiler-plugin:3.11.0:compile (default-compile) @ PersonalKeepInventory ---
[INFO] --- maven-resources-plugin:3.0.2:testResources (default-testResources) @ PersonalKeepInventory ---
[INFO] --- maven-compiler-plugin:3.11.0:testCompile (default-testCompile) @ PersonalKeepInventory ---
[INFO] --- maven-surefire-plugin:2.22.1:test (default-test) @ PersonalKeepInventory ---
[INFO] --- maven-jar-plugin:3.0.2:jar (default-jar) @ PersonalKeepInventory ---
[INFO] --- maven-shade-plugin:3.5.0:shade (default) @ PersonalKeepInventory ---
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

**Look for:** `BUILD SUCCESS` ✅

---

## 📦 What Gets Downloaded

The first time you run `mvn clean package`, Maven will download:
- Spigot API (~10MB)
- Maven plugins (~50MB)
- Dependencies (~20MB)

**Total:** ~80MB, takes 1-2 minutes on first build.

**Subsequent builds:** Much faster (30-60 seconds)!

---

## ❓ Troubleshooting

### "mvn: command not found"
- Maven not installed or not in PATH
- See installation steps above

### "java: error: invalid target release: 17"
- You have Java 8 or 11, need Java 17+
- Download Java 17 from https://adoptium.net/

### "Build FAILURE" - Unable to resolve dependencies
- No internet connection
- Maven can't reach repo.maven.apache.org
- Solution: Build on a machine with internet access

### "Package org.bukkit does not exist"
- Maven couldn't download Spigot API
- Check internet connection
- Try: `mvn clean package -U` (force update)

---

## 🚀 Quick Command Summary

**Build on Windows:**
```powershell
cd Desktop\PersonalKeepInventory
mvn clean package
# JAR is in: target\PersonalKeepInventory-1.0.0.jar
```

**Build on Linux (Proxmox/VM 100):**
```bash
cd PersonalKeepInventory
mvn clean package
# JAR is in: target/PersonalKeepInventory-1.0.0.jar
```

**Deploy to server:**
```bash
# Copy JAR to plugins folder
cp target/PersonalKeepInventory-1.0.0.jar /path/to/minecraft/plugins/

# Restart server
sudo systemctl restart minecraft
```

---

## 💡 Pro Tip

**Use the `build.sh` script for automatic building and deployment:**

```bash
chmod +x build.sh
./build.sh
```

The script will:
1. Build the plugin
2. Ask if you want to deploy
3. Copy to your server automatically

---

## 📝 After Building

Once you have the JAR file:

1. ✅ Copy to Minecraft server's `plugins/` folder
2. ✅ Restart Minecraft server
3. ✅ Test with `/pki help` in-game
4. ✅ Upload JAR to GitHub Release (optional)

---

**Need help?** See the main README.md or TROUBLESHOOTING section in GITHUB_DETAILED_SETUP.md
