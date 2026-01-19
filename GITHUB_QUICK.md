# GitHub Quick Setup Commands

Copy and paste these commands to quickly set up your GitHub repository.

## 🚀 One-Time Setup

### 1. Install Git (if needed)

**Linux/Proxmox:**
```bash
sudo apt update && sudo apt install git -y
```

**macOS:**
```bash
brew install git
```

**Windows:** Download from https://git-scm.com/download/win

### 2. Configure Git (First time only)

```bash
# Replace with your actual name and email
git config --global user.name "Your Name"
git config --global user.email "your-email@example.com"
```

## 📦 Initialize and Push to GitHub

### Step 1: Create Repository on GitHub

1. Go to https://github.com/new
2. Repository name: `PersonalKeepInventory`
3. Description: `Per-player keep inventory management plugin for Minecraft`
4. Public or Private (your choice)
5. **Don't** initialize with README (we have one)
6. Click "Create repository"
7. **Copy the repository URL** (shown on next page)

### Step 2: Run These Commands

```bash
# Navigate to your plugin directory
cd PersonalKeepInventory

# Initialize git repository
git init

# Add all files
git add .

# Create first commit
git commit -m "Initial commit: PersonalKeepInventory v1.0.0"

# Add your GitHub repository as remote
# REPLACE 'YOUR-USERNAME' with your actual GitHub username!
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git

# Set main branch
git branch -M main

# Push to GitHub
git push -u origin main
```

### Step 3: Authenticate

When prompted for credentials:
- **Username:** Your GitHub username
- **Password:** Use a Personal Access Token (NOT your account password)

**Get a Personal Access Token:**
1. Go to: https://github.com/settings/tokens
2. Click "Generate new token" → "Generate new token (classic)"
3. Name: "PersonalKeepInventory"
4. Select: ☑ `repo` (full control)
5. Generate and copy the token
6. Use this token as your password

## ✅ Verify Success

Check your repository online:
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory
```

You should see all your files there! 🎉

## 🔄 Future Updates

When you make changes:

```bash
# Check what changed
git status

# Add changed files
git add .

# Commit with descriptive message
git commit -m "Add feature: XYZ"

# Push to GitHub
git push
```

## 📦 Create a Release (With Pre-built JAR)

### Build the plugin first:
```bash
mvn clean package
```

### Then on GitHub:
1. Go to your repository
2. Click "Releases" → "Create a new release"
3. Tag: `v1.0.0`
4. Title: `PersonalKeepInventory v1.0.0`
5. Upload `target/PersonalKeepInventory-1.0.0.jar`
6. Click "Publish release"

Now people can download the JAR without building!

## 🌐 Share Your Plugin

**Repository URL:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory
```

**Clone command:**
```bash
git clone https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

**Download ZIP:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/archive/refs/heads/main.zip
```

## 🆘 Common Issues

### "fatal: remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

### "Authentication failed"
- Use Personal Access Token, not account password
- Get token at: https://github.com/settings/tokens

### "Nothing to commit"
```bash
git add .
git status  # Check what's staged
```

### Reset and start over
```bash
rm -rf .git
# Then start from "Initialize git repository" step
```

## 📝 Quick Git Commands

```bash
git status              # See what changed
git log                 # View commit history
git add .               # Stage all changes
git commit -m "msg"     # Commit with message
git push                # Push to GitHub
git pull                # Pull from GitHub
git diff                # See changes
```

## 🎯 Full Setup in 5 Commands

```bash
cd PersonalKeepInventory
git init
git add .
git commit -m "Initial commit: PersonalKeepInventory v1.0.0"
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
git branch -M main
git push -u origin main
```

**Remember:** Replace `YOUR-USERNAME` with your actual GitHub username!

---

**Need more help?** See [GITHUB_SETUP.md](GITHUB_SETUP.md) for detailed instructions.
