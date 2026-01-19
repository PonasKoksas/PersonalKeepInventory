# GitHub Repository Setup Guide

Complete guide to creating a GitHub repository for PersonalKeepInventory plugin.

## 📋 Prerequisites

- [ ] GitHub account (free) - Create at https://github.com/signup
- [ ] Git installed on your computer
- [ ] Plugin source code (you already have this!)

---

## 🚀 Quick Setup (10 Minutes)

### Step 1: Create GitHub Account (2 minutes)

1. Go to https://github.com/signup
2. Enter your email address
3. Create a password
4. Choose a username (e.g., "julius-homelab", "your-name-mc", etc.)
5. Verify your email
6. Complete the setup

**Recommended username ideas:**
- `julius-minecraft`
- `homelab-plugins`
- `yourname-mc-plugins`
- Keep it simple and professional!

---

### Step 2: Install Git (3 minutes)

**On Windows:**
```powershell
# Download from: https://git-scm.com/download/win
# Or use winget:
winget install Git.Git
```

**On macOS:**
```bash
# Install with Homebrew:
brew install git

# Or download from: https://git-scm.com/download/mac
```

**On Linux (Proxmox/VM 100):**
```bash
sudo apt update
sudo apt install git -y
```

**Verify installation:**
```bash
git --version
# Should show: git version 2.x.x
```

---

### Step 3: Configure Git (1 minute)

```bash
# Set your name (will appear in commits)
git config --global user.name "Your Name"

# Set your email (use GitHub email)
git config --global user.email "your-email@example.com"

# Verify
git config --global --list
```

---

### Step 4: Create GitHub Repository (2 minutes)

1. **Login to GitHub** - https://github.com/login

2. **Create new repository:**
   - Click the **+** icon (top right) → "New repository"
   - Or go to: https://github.com/new

3. **Repository settings:**
   ```
   Repository name: PersonalKeepInventory
   Description: Per-player keep inventory management plugin for Minecraft
   Visibility: ☑ Public (recommended for open source)
             or
             ☐ Private (if you want to keep it private)
   
   ☐ Add a README file (we already have one)
   ☐ Add .gitignore (we'll create a custom one)
   ☐ Choose a license (we'll add one)
   ```

4. **Click "Create repository"**

5. **Copy the repository URL** - You'll see something like:
   ```
   https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
   ```

---

### Step 5: Prepare Repository Files (1 minute)

Create a `.gitignore` file to exclude build files:

```bash
cd PersonalKeepInventory

# Create .gitignore
cat > .gitignore << 'EOF'
# Maven build files
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties
dependency-reduced-pom.xml
buildNumber.properties
.mvn/timing.properties

# IDE files
.idea/
*.iml
.eclipse/
.settings/
.classpath
.project
*.swp
*.swo
*~

# OS files
.DS_Store
Thumbs.db
*.log

# Plugin generated files
plugins/PersonalKeepInventory/players.yml
plugins/PersonalKeepInventory/config.yml
EOF
```

---

### Step 6: Initialize Git and Push (2 minutes)

```bash
# Make sure you're in the PersonalKeepInventory directory
cd PersonalKeepInventory

# Initialize git repository
git init

# Add all files
git add .

# Create first commit
git commit -m "Initial commit: PersonalKeepInventory plugin v1.0.0"

# Add GitHub remote (replace YOUR-USERNAME with your actual username)
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git

# Push to GitHub
git branch -M main
git push -u origin main
```

**Authentication:**
- GitHub will ask for credentials
- Use your **GitHub username**
- For password, use a **Personal Access Token** (not your account password)

---

### Step 7: Create Personal Access Token (if needed)

If GitHub asks for authentication:

1. Go to: https://github.com/settings/tokens
2. Click **"Generate new token"** → **"Generate new token (classic)"**
3. Give it a name: "PersonalKeepInventory Plugin"
4. Select scopes:
   - ☑ `repo` (full control of private repositories)
5. Click **"Generate token"**
6. **Copy the token** (you won't see it again!)
7. Use this token as your password when pushing

**Save this token securely!** You'll need it for future pushes.

---

## ✅ Verify Everything Works

1. **Go to your GitHub repository:**
   ```
   https://github.com/YOUR-USERNAME/PersonalKeepInventory
   ```

2. **You should see:**
   - ✅ All source code files
   - ✅ Documentation (README.md, etc.)
   - ✅ Build files (pom.xml, build.sh)
   - ✅ Green checkmark on latest commit

3. **Test download:**
   - Click the green **"Code"** button
   - Click **"Download ZIP"**
   - Should download complete project

---

## 📥 Downloading from GitHub (For Others or Fresh Setup)

### Method 1: Download ZIP (Easiest)

1. Go to: `https://github.com/YOUR-USERNAME/PersonalKeepInventory`
2. Click green **"Code"** button
3. Click **"Download ZIP"**
4. Extract and use!

### Method 2: Git Clone (Better)

```bash
# Clone the repository
git clone https://github.com/YOUR-USERNAME/PersonalKeepInventory.git

# Enter directory
cd PersonalKeepInventory

# Build and use
mvn clean package
```

### Method 3: Download Specific File

Direct download link for JAR (after building):
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/raw/main/target/PersonalKeepInventory-1.0.0.jar
```

**Note:** The target folder won't be in GitHub (it's in .gitignore). Users need to build it themselves OR you can create a Release with pre-built JAR.

---

## 🎁 Creating Releases (Recommended!)

Releases let users download pre-built JARs without building.

### Step 1: Build the Plugin Locally

```bash
cd PersonalKeepInventory
mvn clean package
```

### Step 2: Create a Release on GitHub

1. Go to your repository on GitHub
2. Click **"Releases"** (right sidebar)
3. Click **"Create a new release"**

4. **Fill in release details:**
   ```
   Tag version: v1.0.0
   Release title: PersonalKeepInventory v1.0.0 - Initial Release
   
   Description:
   ## PersonalKeepInventory v1.0.0
   
   First official release of PersonalKeepInventory plugin!
   
   ### Features
   - Per-player keep inventory management
   - Works independently of global gamerule
   - Persistent across server restarts
   - Simple admin commands
   - Configurable notifications
   
   ### Installation
   1. Download `PersonalKeepInventory-1.0.0.jar`
   2. Place in your server's `plugins/` folder
   3. Restart server
   4. Use `/pki help` to get started
   
   ### Requirements
   - Spigot/Paper/Bukkit 1.16+
   - Java 17+
   
   ### Documentation
   See README.md for complete documentation.
   ```

5. **Attach JAR file:**
   - Click **"Attach binaries"** at bottom
   - Upload `target/PersonalKeepInventory-1.0.0.jar`

6. **Click "Publish release"**

Now users can download the JAR directly without building! 🎉

---

## 📝 Add a License (Optional but Recommended)

1. In your repository, click **"Add file"** → **"Create new file"**
2. Name it: `LICENSE`
3. Click **"Choose a license template"** (right side)
4. Pick a license:
   - **MIT** - Most permissive, recommended for plugins
   - **Apache 2.0** - Similar to MIT with patent protection
   - **GPL-3.0** - Open source, requires derivatives to be open source

**For MIT License:**
```
MIT License

Copyright (c) 2025 [Your Name]

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 🎨 Customize Your Repository

### Add Repository Topics

1. Go to your repository
2. Click **⚙️ Settings** → (not the gear at top, the "About" section gear on right)
3. Add topics:
   - `minecraft`
   - `minecraft-plugin`
   - `spigot`
   - `bukkit`
   - `paper`
   - `keep-inventory`
   - `server-plugin`

### Add a Repository Description

In the "About" section (top right), click the gear icon:
```
Description: Per-player keep inventory management plugin for Minecraft (Spigot/Bukkit/Paper)
Website: [Leave blank or add your server website]
Topics: (add topics as above)
☑ Releases
☑ Packages
```

### Create a Nice README Badge

Add to top of README.md:
```markdown
# PersonalKeepInventory Plugin

[![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)](https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases)
[![Minecraft](https://img.shields.io/badge/minecraft-1.16%2B-green.svg)](https://www.spigotmc.org/)
[![License](https://img.shields.io/badge/license-MIT-yellow.svg)](LICENSE)

Per-player keep inventory management plugin for Minecraft servers.
```

---

## 🔄 Updating Your Plugin

When you make changes:

```bash
# Make your code changes...

# Check what changed
git status

# Add changed files
git add .

# Commit with message
git commit -m "Add new feature: XYZ"

# Push to GitHub
git push origin main

# For a new version, create a new release on GitHub
```

---

## 🌐 Sharing Your Plugin

Once on GitHub, you can share:

**Direct Repository Link:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory
```

**Download ZIP Link:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/archive/refs/heads/main.zip
```

**Latest Release JAR:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases/latest
```

**Clone Command:**
```bash
git clone https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

---

## 📊 GitHub Repository Checklist

After setup, verify you have:

- [ ] Repository created on GitHub
- [ ] All code files pushed
- [ ] .gitignore configured
- [ ] README.md displays properly
- [ ] LICENSE file added
- [ ] First release created with JAR
- [ ] Repository topics added
- [ ] Description added
- [ ] Repository is public (or private, your choice)
- [ ] Can download ZIP successfully
- [ ] Can clone repository

---

## 🎯 Benefits of GitHub

**For You:**
- ✅ Version control (track all changes)
- ✅ Easy updates and bug fixes
- ✅ Backup of your code
- ✅ Access from anywhere
- ✅ Professional portfolio piece

**For Others:**
- ✅ Easy download
- ✅ See update history
- ✅ Report issues
- ✅ Contribute improvements
- ✅ Fork and customize

---

## 🛠️ Advanced: GitHub Actions (Optional)

Automate building with GitHub Actions:

Create `.github/workflows/build.yml`:

```yaml
name: Build Plugin

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
        
    - name: Build with Maven
      run: mvn clean package
      
    - name: Upload artifact
      uses: actions/upload-artifact@v3
      with:
        name: PersonalKeepInventory
        path: target/PersonalKeepInventory-*.jar
```

This automatically builds your plugin on every commit! 🚀

---

## 📞 Troubleshooting

### "Authentication failed"
- Use Personal Access Token, not password
- Generate at: https://github.com/settings/tokens

### "Permission denied"
- Check repository URL is correct
- Verify you're the owner or have write access

### "Remote already exists"
```bash
# Remove and re-add
git remote remove origin
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

### "Nothing to commit"
```bash
# Make sure files are added
git add .
git status  # Check what's staged
```

---

## 🎓 Git Resources

**Learn Git:**
- https://try.github.io/
- https://learngitbranching.js.org/
- https://git-scm.com/doc

**GitHub Docs:**
- https://docs.github.com/en

**Git Cheat Sheet:**
```bash
git status          # Check status
git add .           # Add all files
git commit -m "msg" # Commit changes
git push            # Push to GitHub
git pull            # Pull from GitHub
git log             # View history
git diff            # See changes
```

---

## 🎉 You're Done!

Your plugin is now on GitHub and ready to share with the world! 🌍

**Next Steps:**
1. ✅ Share repository link with friends
2. ✅ Add to Spigot/Bukkit forums
3. ✅ Keep improving and pushing updates
4. ✅ Respond to issues and contributions

**Your Repository URL:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory
```

Happy coding! 🚀
