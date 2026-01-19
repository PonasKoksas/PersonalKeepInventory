# Complete GitHub Setup Guide - Step by Step

This guide walks you through EVERY step of setting up GitHub for your plugin, from creating an account to sharing your code with the world.

---

## Table of Contents

1. [What is GitHub?](#what-is-github)
2. [Creating a GitHub Account](#creating-a-github-account)
3. [Installing Git on Your Computer](#installing-git)
4. [Configuring Git](#configuring-git)
5. [Creating Your First Repository](#creating-your-first-repository)
6. [Understanding Git Basics](#understanding-git-basics)
7. [Pushing Your Plugin to GitHub](#pushing-your-plugin-to-github)
8. [Creating a Release](#creating-a-release)
9. [Sharing Your Plugin](#sharing-your-plugin)
10. [Making Updates](#making-updates)
11. [Troubleshooting](#troubleshooting)

---

## What is GitHub?

**GitHub** is a website where programmers store and share code. Think of it like:
- **Dropbox/Google Drive** - but specifically designed for code
- **Facebook** - but for programmers to show their projects
- **Time Machine** - it saves every version of your code so you can go back in time

**Why use it for your plugin?**
- ✅ **Backup** - Your code is safe even if your computer dies
- ✅ **Version Control** - See what you changed and when
- ✅ **Easy Sharing** - Send one link instead of emailing files
- ✅ **Professional** - Shows you know modern development practices
- ✅ **Collaboration** - Others can help improve your plugin

**Git vs GitHub:**
- **Git** = The program on your computer (like Microsoft Word)
- **GitHub** = The website (like OneDrive where you store Word docs)

---

## Creating a GitHub Account

### Step 1: Go to GitHub

Open your web browser and go to: **https://github.com**

You'll see the GitHub homepage with a big "Sign up" button.

### Step 2: Click "Sign up"

Click the **"Sign up"** button in the top right corner.

### Step 3: Enter Your Email

GitHub will ask for your email address.

**Important Tips:**
- Use a **personal email** you'll always have access to
- Don't use a temporary or school email that might expire
- Example: `yourname@gmail.com`

Type your email and click **Continue**.

### Step 4: Create a Password

Choose a strong password:
- At least 15 characters, OR
- At least 8 characters with a number and lowercase letter

**Tips:**
- Use a password manager (like Bitwarden, 1Password, or LastPass)
- Make it unique (don't reuse from other sites)
- Save it securely!

Click **Continue**.

### Step 5: Choose a Username

This is your public identity on GitHub. Choose carefully!

**Good username examples:**
- `julius-minecraft` (your name + topic)
- `homelab-dev` (your project focus)
- `julius-plugins` (your name + what you make)
- `your-actual-name` (simple and professional)

**Username rules:**
- Only letters, numbers, and hyphens (-)
- Can't start or end with a hyphen
- Between 3-39 characters
- Will be part of your project URLs: `github.com/YOUR-USERNAME`

**Tips:**
- Keep it professional (this could be on your resume!)
- Don't use numbers unless meaningful (julius-mc-2025 ❌, julius-mc ✅)
- Shorter is better
- Easy to spell and remember

Type your username and click **Continue**.

### Step 6: Email Preferences

GitHub asks if you want product updates and announcements.

**Recommendation:** Choose **"n"** (no) unless you want marketing emails.

Press **Enter** or click **Continue**.

### Step 7: Verify You're Human

GitHub will show a puzzle to verify you're not a robot.

**You might see:**
- Spinning a picture to match orientation
- Clicking on specific images
- Solving a simple puzzle

Complete it and click **Continue**.

### Step 8: Verify Your Email

GitHub sends a verification code to your email.

1. **Check your email inbox** (the one you used in Step 3)
2. Look for email from GitHub (subject: "Your GitHub launch code")
3. **Copy the 6-digit code** (example: 123456)
4. **Paste it into GitHub** on the verification page

**If you don't see the email:**
- Check spam/junk folder
- Wait 2-3 minutes (sometimes delayed)
- Click "Resend code" if needed

### Step 9: Personalize Your Account (Optional)

GitHub asks some questions about how you'll use it:

**Question 1: "How many team members will be working with you?"**
- Select: **"Just me"** (unless you have a team)

**Question 2: "What do you want to do with GitHub?"**
- Select: **"Learn to code"** and/or **"Work on personal projects"**

**Question 3: "What are you interested in?"**
- Select: **"Gaming and game development"**
- Or skip this

Click **Continue** (or **Skip** if you want).

### Step 10: Choose Free Plan

GitHub offers two plans:

1. **Free** - Perfect for you! Includes:
   - Unlimited public repositories
   - Unlimited private repositories
   - Community support
   - **This is all you need!**

2. **Pro** - Paid plan with extra features (you don't need this)

Select **"Continue for free"** or **"Free"**.

### 🎉 Success! You now have a GitHub account!

You'll see your GitHub dashboard. It looks empty right now - that's normal!

**Your profile URL is:** `https://github.com/YOUR-USERNAME`

---

## Installing Git on Your Computer

Git is the program that talks to GitHub. You need it installed on your computer.

### For Windows

#### Option 1: Direct Download (Recommended)

1. **Go to:** https://git-scm.com/download/win
2. **Click** the blue download button (downloads automatically)
3. **Run the installer** (file named like `Git-2.43.0-64-bit.exe`)

**Installation steps:**
1. Click **"Next"** on the welcome screen
2. Choose installation location (default is fine) → **"Next"**
3. Select components:
   - ✅ Windows Explorer integration
   - ✅ Git Bash Here
   - ✅ Git GUI Here
   - ✅ Associate .git* files with default text editor
   - Click **"Next"**
4. Start menu folder (default is fine) → **"Next"**
5. Choose default editor:
   - Select **"Use Visual Studio Code"** (if you have it)
   - Or **"Use Notepad"** (simplest)
   - Click **"Next"**
6. Adjusting PATH environment:
   - Select **"Git from the command line and also from 3rd-party software"** (IMPORTANT!)
   - Click **"Next"**
7. HTTPS backend:
   - Select **"Use the OpenSSL library"** (default)
   - Click **"Next"**
8. Line ending conversions:
   - Select **"Checkout Windows-style, commit Unix-style"** (default)
   - Click **"Next"**
9. Terminal emulator:
   - Select **"Use MinTTY"** (default)
   - Click **"Next"**
10. Default behavior of `git pull`:
    - Select **"Default (fast-forward or merge)"** 
    - Click **"Next"**
11. Credential helper:
    - Select **"Git Credential Manager"** (default)
    - Click **"Next"**
12. Extra options:
    - ✅ Enable file system caching
    - ✅ Enable symbolic links
    - Click **"Next"**
13. Experimental options:
    - Don't check anything here
    - Click **"Install"**

14. Wait for installation (takes 1-2 minutes)
15. Click **"Finish"**

#### Option 2: Using Windows Package Manager

If you have `winget` (Windows 11, or Windows 10 with App Installer):

1. **Open Command Prompt or PowerShell**
   - Press `Windows + R`
   - Type `cmd` and press Enter

2. **Run this command:**
   ```powershell
   winget install Git.Git
   ```

3. Wait for installation to complete

#### Verify Installation on Windows

1. **Open Command Prompt:**
   - Press `Windows + R`
   - Type `cmd`
   - Press Enter

2. **Type this command:**
   ```bash
   git --version
   ```

3. **You should see:**
   ```
   git version 2.43.0 (or similar)
   ```

**If you see this, Git is installed! ✅**

---

### For macOS

#### Option 1: Using Homebrew (Recommended)

**First, check if you have Homebrew:**

1. **Open Terminal:**
   - Press `Command + Space`
   - Type `terminal`
   - Press Enter

2. **Type:**
   ```bash
   brew --version
   ```

**If you see a version number**, you have Homebrew! Skip to step 3.

**If you see "command not found"**, install Homebrew:

1. **Run this command in Terminal:**
   ```bash
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   ```

2. **Enter your Mac password** when prompted (you won't see it typing - that's normal)
3. **Wait for installation** (takes 5-10 minutes)
4. **Follow the "Next steps"** that appear after installation

**Now install Git:**

3. **Run this command:**
   ```bash
   brew install git
   ```

4. **Wait for installation** (takes 1-2 minutes)

#### Option 2: Direct Download

1. **Go to:** https://git-scm.com/download/mac
2. **Click** on the download link (Intel or Apple Silicon, depending on your Mac)
3. **Open the downloaded file** (`.dmg` file)
4. **Run the package installer** (`.pkg` file inside)
5. **Follow the installation wizard** (keep clicking "Continue" and "Install")
6. **Enter your Mac password** when prompted

#### Option 3: Xcode Command Line Tools

1. **Open Terminal**
2. **Run this command:**
   ```bash
   xcode-select --install
   ```
3. **Click "Install"** in the popup window
4. **Wait for installation** (takes 5-10 minutes)

#### Verify Installation on macOS

1. **Open Terminal** (if not already open)

2. **Type:**
   ```bash
   git --version
   ```

3. **You should see:**
   ```
   git version 2.43.0 (or similar)
   ```

**If you see this, Git is installed! ✅**

---

### For Linux (Ubuntu/Debian - like your Proxmox)

#### Installation

1. **Open Terminal** (or SSH into your server)

2. **Update package list:**
   ```bash
   sudo apt update
   ```

3. **Install Git:**
   ```bash
   sudo apt install git -y
   ```

4. **Wait for installation** (takes 1-2 minutes)

#### Verify Installation on Linux

**Type:**
```bash
git --version
```

**You should see:**
```
git version 2.34.1 (or similar)
```

**If you see this, Git is installed! ✅**

---

## Configuring Git

After installing Git, you need to tell it who you are. This information appears in your code history.

### Step 1: Open Terminal/Command Prompt

**Windows:**
- Press `Windows + R`
- Type `cmd`
- Press Enter

**macOS:**
- Press `Command + Space`
- Type `terminal`
- Press Enter

**Linux:**
- Already open, or SSH to your server

### Step 2: Set Your Name

This is your real name (or nickname) that will appear on commits.

**Type this command** (replace "Your Name" with your actual name):

```bash
git config --global user.name "Julius"
```

**Press Enter**

**Examples:**
```bash
git config --global user.name "Julius"
git config --global user.name "John Smith"
git config --global user.name "Homelab Admin"
```

### Step 3: Set Your Email

Use the **same email you used for GitHub**.

**Type this command** (replace with your email):

```bash
git config --global user.email "your-email@gmail.com"
```

**Press Enter**

**Example:**
```bash
git config --global user.email "julius@example.com"
```

### Step 4: Set Default Branch Name (Optional but Recommended)

GitHub uses "main" as the default branch name. Tell Git to use the same:

```bash
git config --global init.defaultBranch main
```

**Press Enter**

### Step 5: Verify Your Configuration

**Type:**
```bash
git config --global --list
```

**You should see:**
```
user.name=Julius
user.email=your-email@gmail.com
init.defaultbranch=main
```

**If you see this, Git is configured! ✅**

---

## Creating Your First Repository

A **repository** (or "repo") is like a project folder that Git tracks. Let's create one for your plugin.

### Step 1: Log into GitHub

1. Go to **https://github.com**
2. Click **"Sign in"** (top right)
3. Enter your username/email and password
4. Enter 2FA code if you set it up

### Step 2: Start Creating a Repository

Click the **"+"** button in the top right corner, then select **"New repository"**.

**Alternative:** Go directly to https://github.com/new

### Step 3: Fill in Repository Details

You'll see a form with several fields:

#### Repository Name
```
PersonalKeepInventory
```

**Rules:**
- No spaces (use hyphens: `My-Plugin`, not `My Plugin`)
- Letters, numbers, hyphens, underscores only
- Try to match your plugin name

#### Description (Optional but recommended)
```
Per-player keep inventory management plugin for Minecraft (Spigot/Bukkit/Paper)
```

This shows up under your repo name on GitHub. Make it descriptive!

#### Public or Private?

**Public (Recommended):**
- ✅ Anyone can see and download your code
- ✅ Free for unlimited repos
- ✅ Good for open source projects
- ✅ Shows on your profile (looks good professionally)
- ❌ Everyone can see your code (not a problem for plugins)

**Private:**
- ✅ Only you (and people you invite) can see it
- ✅ Free for unlimited repos
- ❌ Doesn't show on your public profile
- ❌ Less collaboration opportunities

**For your plugin, choose: Public** ✅

#### Initialize Repository

**IMPORTANT:** Leave ALL these unchecked:
- ☐ Add a README file
- ☐ Add .gitignore
- ☐ Choose a license

**Why?** Because you already have these files in your plugin folder! If you check these, GitHub creates its own files and they'll conflict with yours.

### Step 4: Create Repository

Click the big green **"Create repository"** button at the bottom.

### Step 5: Note Your Repository URL

You'll see a page with setup instructions. At the top, you'll see a URL like:

```
https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

**Keep this page open!** You'll need this URL in the next section.

---

## Understanding Git Basics

Before we push code, let's understand what Git does.

### Key Concepts

#### 1. Repository (Repo)
A folder that Git tracks. Contains all your code and history.

#### 2. Commit
A "snapshot" of your code at a specific time.
- Like saving your game progress
- Has a message describing what changed
- Example: "Added toggle command feature"

#### 3. Branch
A version of your code.
- **main** - Your primary, stable code
- Can create other branches for experiments

#### 4. Remote
The GitHub version of your repo (online copy)
- **origin** - Nickname for your GitHub repository

#### 5. Push
Sending your commits from your computer to GitHub

#### 6. Pull
Getting updates from GitHub to your computer

### Basic Workflow

```
1. Work on code
   ↓
2. Add files (git add)
   ↓
3. Commit changes (git commit)
   ↓
4. Push to GitHub (git push)
```

### Common Commands

```bash
git status          # What's changed?
git add .           # Stage all changes
git commit -m "msg" # Save snapshot with message
git push            # Upload to GitHub
git pull            # Download from GitHub
git log             # View history
```

---

## Pushing Your Plugin to GitHub

Now let's actually upload your plugin code to GitHub!

### Step 1: Open Terminal in Your Plugin Folder

**Windows:**
1. Open File Explorer
2. Navigate to your `PersonalKeepInventory` folder
3. Click in the address bar (top)
4. Type `cmd` and press Enter
   - This opens Command Prompt in that folder

**macOS:**
1. Open Finder
2. Navigate to your `PersonalKeepInventory` folder
3. Right-click the folder
4. Hold `Option` key
5. Select "Copy 'PersonalKeepInventory' as Pathname"
6. Open Terminal
7. Type `cd ` (with a space after cd)
8. Paste the path
9. Press Enter

**Linux:**
```bash
cd /path/to/PersonalKeepInventory
```

### Step 2: Verify You're in the Right Place

**Type:**
```bash
pwd     # (macOS/Linux) Shows current directory
cd      # (Windows) Shows current directory
```

**Type:**
```bash
ls      # (macOS/Linux) Lists files
dir     # (Windows) Lists files
```

**You should see:**
- `pom.xml`
- `build.sh`
- `README.md`
- `src` folder
- etc.

**If you don't see these files, you're in the wrong folder!**

### Step 3: Initialize Git Repository

**Type:**
```bash
git init
```

**You should see:**
```
Initialized empty Git repository in /path/to/PersonalKeepInventory/.git/
```

**What this does:** Creates a hidden `.git` folder that tracks everything.

### Step 4: Add All Files

**Type:**
```bash
git add .
```

**Note:** That's `git add` followed by a **space** and a **period (dot)**.

**What this does:** Tells Git to track all files in the folder.

**You should see:** Nothing (no output is good!)

### Step 5: Create Your First Commit

**Type:**
```bash
git commit -m "Initial commit: PersonalKeepInventory v1.0.0"
```

**Note:** The message in quotes can be anything, but be descriptive!

**You should see:**
```
[main (root-commit) abc1234] Initial commit: PersonalKeepInventory v1.0.0
 12 files changed, 500 insertions(+)
 create mode 100644 README.md
 create mode 100644 pom.xml
 ... (more files listed)
```

**What this does:** Creates a snapshot of your code with a description.

### Step 6: Add GitHub as Remote

Remember that GitHub URL from earlier? Now we use it!

**Type** (replace YOUR-USERNAME with your actual GitHub username):
```bash
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

**Example:**
```bash
git remote add origin https://github.com/julius-minecraft/PersonalKeepInventory.git
```

**You should see:** Nothing (no output is good!)

**What this does:** Connects your local folder to GitHub repository.

### Step 7: Verify Remote is Added

**Type:**
```bash
git remote -v
```

**You should see:**
```
origin  https://github.com/YOUR-USERNAME/PersonalKeepInventory.git (fetch)
origin  https://github.com/YOUR-USERNAME/PersonalKeepInventory.git (push)
```

**If you see this, remote is configured! ✅**

### Step 8: Set Main Branch

**Type:**
```bash
git branch -M main
```

**You should see:** Nothing (no output is good!)

**What this does:** Renames your branch to "main" (GitHub's default).

### Step 9: Push to GitHub (First Time)

This is the big moment! Let's upload your code!

**Type:**
```bash
git push -u origin main
```

**What happens next:**

#### Option A: You See a Browser Window

Some Git installations open a browser for authentication:

1. **Browser opens** with GitHub login
2. **Log in to GitHub** if not already
3. **Click "Authorize"** when asked
4. **Browser shows "Success!"**
5. **Return to Terminal**
6. Upload continues automatically

#### Option B: Terminal Asks for Username/Password

If Terminal asks for credentials:

1. **Username:** Type your GitHub username and press Enter
   ```
   Username for 'https://github.com': julius-minecraft
   ```

2. **Password:** Here's the tricky part...
   
   **DO NOT use your GitHub account password!**
   
   You need a **Personal Access Token**. See [Getting a Personal Access Token](#getting-a-personal-access-token) below.

### Getting a Personal Access Token

GitHub no longer accepts passwords for command-line authentication. You need a token instead.

#### Step-by-Step Token Creation:

1. **Go to:** https://github.com/settings/tokens

2. **Click** "Generate new token" → "Generate new token (classic)"

3. **Fill in the form:**
   - **Note:** `PersonalKeepInventory Plugin` (what this token is for)
   - **Expiration:** Choose your preference
     - `30 days` - Most secure (but you'll need to create new tokens)
     - `90 days` - Balanced
     - `No expiration` - Convenient (less secure)
   
4. **Select scopes (permissions):**
   - ✅ **repo** (Full control of private repositories)
     - This automatically checks all sub-items
   - Leave everything else unchecked
   
5. **Scroll down** and click **"Generate token"**

6. **Copy the token!** It looks like:
   ```
   ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   ```
   
   **IMPORTANT:** You'll only see this token ONCE! If you lose it, you must create a new one.

7. **Save it somewhere safe:**
   - Password manager (best option)
   - Secure note on your computer
   - Encrypted file
   - **NOT** in plain text on your desktop!

8. **Return to Terminal** and paste this token as the password

### After Entering Token

Upload begins! You'll see:

```
Enumerating objects: 15, done.
Counting objects: 100% (15/15), done.
Delta compression using up to 8 threads
Compressing objects: 100% (12/12), done.
Writing objects: 100% (15/15), 8.50 KiB | 8.50 MiB/s, done.
Total 15 (delta 0), reused 0 (delta 0)
To https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
 * [new branch]      main -> main
Branch 'main' set up to track remote branch 'main' from 'origin'.
```

### 🎉 Success! Your code is on GitHub!

### Step 10: Verify on GitHub

1. **Go to:** `https://github.com/YOUR-USERNAME/PersonalKeepInventory`

2. **You should see:**
   - ✅ Your README.md displayed
   - ✅ All your folders (src, etc.)
   - ✅ All your files
   - ✅ Your commit message
   - ✅ "1 commit" badge

**If you see all this, congratulations! 🎉**

---

## Creating a Release

A **release** is a packaged version of your plugin that users can download without building it themselves.

### Why Create Releases?

- ✅ Users can download the JAR directly
- ✅ No need for Maven or building
- ✅ Professional presentation
- ✅ Version tracking
- ✅ Change logs for each version

### Step 1: Build Your Plugin Locally

First, create the JAR file:

```bash
cd PersonalKeepInventory
mvn clean package
```

Wait for build to complete. You should see:
```
[INFO] BUILD SUCCESS
```

The JAR file is in: `target/PersonalKeepInventory-1.0.0.jar`

### Step 2: Go to Your Repository on GitHub

1. **Go to:** `https://github.com/YOUR-USERNAME/PersonalKeepInventory`

2. **Look at the right sidebar**

3. **Find "Releases"** (under the About section)

4. **Click on "Releases"**

### Step 3: Create a New Release

1. **Click** the big button **"Create a new release"** or **"Draft a new release"**

### Step 4: Choose a Tag

Tags mark specific versions of your code.

**Click** "Choose a tag"

**Type:** `v1.0.0`

**Click** "Create new tag: v1.0.0 on publish"

**Tag naming convention:**
- Use `v` followed by version number
- Follow semantic versioning: `v1.0.0`
  - First number: Major version (big changes)
  - Second number: Minor version (new features)
  - Third number: Patch version (bug fixes)

**Examples:**
- `v1.0.0` - First release
- `v1.1.0` - Added new feature
- `v1.1.1` - Fixed a bug
- `v2.0.0` - Major rewrite

### Step 5: Target Branch

Leave as **"main"** (default)

### Step 6: Release Title

Make it descriptive:

```
PersonalKeepInventory v1.0.0 - Initial Release
```

**Examples for future releases:**
- `PersonalKeepInventory v1.1.0 - Added Group Support`
- `PersonalKeepInventory v1.0.1 - Bug Fixes`
- `PersonalKeepInventory v2.0.0 - Complete Rewrite`

### Step 7: Describe the Release

In the big text box, write release notes:

**Example:**

```markdown
## PersonalKeepInventory v1.0.0

First official release of PersonalKeepInventory plugin!

### ✨ Features
- Per-player keep inventory management
- Works independently of global keepInventory gamerule
- Persistent settings across server restarts
- Simple admin commands (/pki enable/disable/toggle/check/list)
- Configurable player notifications
- UUID-based storage (survives username changes)
- Lightweight and efficient

### 📋 Requirements
- Minecraft Server (Spigot/Paper/Bukkit) 1.16+
- Java 17 or higher

### 📦 Installation
1. Download `PersonalKeepInventory-1.0.0.jar` below
2. Place in your server's `plugins/` folder
3. Restart your server
4. Test with `/pki help`

### 📚 Documentation
- Full documentation: See [README.md](https://github.com/YOUR-USERNAME/PersonalKeepInventory#readme)
- Quick start: See [QUICKSTART.md](https://github.com/YOUR-USERNAME/PersonalKeepInventory/blob/main/QUICKSTART.md)
- Deployment: See [DEPLOYMENT.md](https://github.com/YOUR-USERNAME/PersonalKeepInventory/blob/main/DEPLOYMENT.md)

### 🐛 Known Issues
None reported yet!

### 💬 Support
- [Report issues](https://github.com/YOUR-USERNAME/PersonalKeepInventory/issues)
- [View documentation](https://github.com/YOUR-USERNAME/PersonalKeepInventory#readme)

---

**Full Changelog**: https://github.com/YOUR-USERNAME/PersonalKeepInventory/commits/v1.0.0
```

### Step 8: Upload the JAR File

1. **Scroll down** to "Attach binaries by dropping them here or selecting them."

2. **Click** "selecting them" (or drag and drop)

3. **Navigate** to your `PersonalKeepInventory/target/` folder

4. **Select** `PersonalKeepInventory-1.0.0.jar`

5. **Open/Upload**

6. **Wait** for upload (progress bar shows)

7. **You should see** the file listed under "Assets"

### Step 9: Publish the Release

**Options:**

1. **"Publish release"** (main button)
   - ✅ Immediately visible to everyone
   - ✅ Sends notifications to watchers
   - ✅ Shows in releases list
   - **Choose this for your first release!**

2. **"Save draft"** (smaller button)
   - Saves but doesn't publish
   - You can edit and publish later
   - Good for preparing releases in advance

**Click** "Publish release"

### 🎉 Release Published!

You'll be redirected to your release page.

**You should see:**
- ✅ Release title and tag (v1.0.0)
- ✅ Your description
- ✅ Download count (starts at 0)
- ✅ JAR file under "Assets"
- ✅ "Latest" badge if it's your newest release

### Step 10: Test Downloading

1. **Scroll to "Assets"**

2. **Click** on `PersonalKeepInventory-1.0.0.jar`

3. **File downloads** to your computer

4. **Verify** it's the correct file (check size, open with archive tool)

**Now anyone can download your plugin without building! 🎉**

---

## Sharing Your Plugin

Now that your plugin is on GitHub with a release, you can share it!

### Direct Links

**Repository:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory
```

**Latest Release:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases/latest
```

**Specific Version:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases/tag/v1.0.0
```

**Direct JAR Download:**
```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases/download/v1.0.0/PersonalKeepInventory-1.0.0.jar
```

### Clone Command (For Developers)

```bash
git clone https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

### Download ZIP (For Non-Developers)

```
https://github.com/YOUR-USERNAME/PersonalKeepInventory/archive/refs/heads/main.zip
```

### Adding to Your Server

**Easy Installation Instructions You Can Share:**

```
1. Download PersonalKeepInventory-1.0.0.jar from:
   https://github.com/YOUR-USERNAME/PersonalKeepInventory/releases

2. Place in your server's plugins/ folder

3. Restart your server

4. Test with: /pki help
```

### Promoting Your Plugin

**On Spigot Forums:**

1. Go to: https://www.spigotmc.org/resources/
2. Click "Post a resource"
3. Link to your GitHub repository
4. Include download links

**On Discord:**

Share in Minecraft development servers:
- Spigot Discord
- Paper Discord
- Your server's Discord

**On Reddit:**

- r/admincraft (server admin subreddit)
- r/Minecraft (general Minecraft)
- Include a good description and screenshots

---

## Making Updates

When you improve your plugin, you'll want to push updates to GitHub.

### Typical Update Workflow

#### Step 1: Make Your Code Changes

Edit your plugin files as needed:
- Fix bugs
- Add features
- Update documentation
- etc.

#### Step 2: Check What Changed

Open Terminal in your plugin folder and type:

```bash
git status
```

**You'll see:**
```
On branch main
Your branch is up to date with 'origin/main'.

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   src/main/java/.../PersonalKeepInventory.java

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        CHANGELOG.md
```

**Red text** = Files changed or added

#### Step 3: Add Changed Files

**Add all changes:**
```bash
git add .
```

**Or add specific files:**
```bash
git add src/main/java/com/yourname/personalkeepinventory/PersonalKeepInventory.java
git add CHANGELOG.md
```

#### Step 4: Commit Changes

```bash
git commit -m "Add toggle command feature"
```

**Good commit messages:**
- ✅ "Fix inventory not persisting after restart"
- ✅ "Add /pki toggle command"
- ✅ "Update README with new features"
- ✅ "Version bump to 1.1.0"

**Bad commit messages:**
- ❌ "update"
- ❌ "fix bug"
- ❌ "changes"
- ❌ "asdfasdf"

#### Step 5: Push to GitHub

```bash
git push
```

**You'll see:**
```
Enumerating objects: 7, done.
Counting objects: 100% (7/7), done.
Delta compression using up to 8 threads
Compressing objects: 100% (4/4), done.
Writing objects: 100% (4/4), 1.05 KiB | 1.05 MiB/s, done.
Total 4 (delta 2), reused 0 (delta 0)
remote: Resolving deltas: 100% (2/2), completed with 2 local objects.
To https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
   abc1234..def5678  main -> main
```

#### Step 6: Create New Release (For Major Updates)

When you have significant changes:

1. **Update version in `pom.xml`:**
   ```xml
   <version>1.1.0</version>
   ```

2. **Build new JAR:**
   ```bash
   mvn clean package
   ```

3. **Create new release on GitHub:**
   - Go to Releases
   - "Draft a new release"
   - Tag: `v1.1.0`
   - Title: `PersonalKeepInventory v1.1.0 - New Features`
   - Upload new JAR: `target/PersonalKeepInventory-1.1.0.jar`
   - Write release notes
   - Publish

### Complete Update Example

```bash
# 1. Make changes to code
# ... edit files ...

# 2. Check what changed
git status

# 3. Add all changes
git add .

# 4. Commit with descriptive message
git commit -m "Add toggle command and improve error messages"

# 5. Push to GitHub
git push

# 6. Build new version (if creating release)
mvn clean package

# 7. Create release on GitHub
# ... (follow release steps above)
```

---

## Troubleshooting

### Common Issues and Solutions

#### "fatal: not a git repository"

**Problem:** You're not in a Git repository folder.

**Solution:**
```bash
# Navigate to your plugin folder first
cd /path/to/PersonalKeepInventory

# Then try git commands
git status
```

#### "fatal: remote origin already exists"

**Problem:** You already added the remote and are trying to add it again.

**Solution:**
```bash
# Remove the remote
git remote remove origin

# Add it again with correct URL
git remote add origin https://github.com/YOUR-USERNAME/PersonalKeepInventory.git
```

#### "Permission denied (publickey)" or "Authentication failed"

**Problem:** GitHub can't verify it's you.

**Solution:**

1. Use Personal Access Token (see [Getting a Personal Access Token](#getting-a-personal-access-token))

2. Or set up SSH keys (advanced):
   - https://docs.github.com/en/authentication/connecting-to-github-with-ssh

#### "Updates were rejected because the remote contains work..."

**Problem:** GitHub has changes you don't have locally.

**Solution:**
```bash
# Pull changes first
git pull origin main

# Then push
git push
```

#### "Nothing to commit, working tree clean"

**Problem:** You haven't made any changes since last commit.

**Solution:**
- Make some changes first, then commit
- Or this is actually fine - means everything is saved!

#### Can't See Files on GitHub

**Problem:** Files not appearing on GitHub after push.

**Check:**
```bash
# Make sure you added files
git status

# Should say "nothing to commit" if everything is added
```

**Solution:**
```bash
# Add all files
git add .

# Commit
git commit -m "Add all files"

# Push
git push
```

#### Accidentally Committed Sensitive Information

**Problem:** You committed passwords, API keys, or tokens.

**Solution (before pushing):**
```bash
# Undo last commit, keep changes
git reset HEAD~1

# Remove sensitive data from files
# Edit files to remove sensitive info

# Commit again
git add .
git commit -m "Corrected files"
```

**Solution (after pushing):**
1. **Immediately change the password/key/token**
2. **Remove from GitHub:**
   ```bash
   # This is complex - see:
   # https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/removing-sensitive-data-from-a-repository
   ```
3. **Consider making repository private temporarily**

#### "Large files detected"

**Problem:** Git doesn't like files over 100MB.

**Solution:**
- Don't commit large files (JARs, builds, etc.)
- Add them to `.gitignore`
- Keep repository light (code only)

---

## Git Command Reference

### Basic Commands

```bash
git init                    # Create new repository
git status                  # Check what's changed
git add .                   # Add all files
git add filename.txt        # Add specific file
git commit -m "message"     # Save snapshot
git push                    # Upload to GitHub
git pull                    # Download from GitHub
git log                     # View history
git diff                    # See changes
```

### Branch Commands

```bash
git branch                  # List branches
git branch feature-name     # Create new branch
git checkout branch-name    # Switch branches
git merge branch-name       # Merge branch into current
```

### Remote Commands

```bash
git remote -v               # List remotes
git remote add origin URL   # Add remote
git remote remove origin    # Remove remote
```

### Undo Commands

```bash
git restore filename        # Discard changes to file
git reset HEAD~1            # Undo last commit
git reset --hard HEAD       # Discard all changes (CAREFUL!)
```

---

## Next Steps

### Now That You Have GitHub Set Up:

1. ✅ **Keep Committing**
   - Commit after every significant change
   - Good commit messages help future you
   
2. ✅ **Create Releases for Major Updates**
   - Version 1.1.0, 1.2.0, etc.
   - Include changelog in description

3. ✅ **Share Your Plugin**
   - Post on Spigot forums
   - Share in Discord servers
   - Tell your friends!

4. ✅ **Learn More Git**
   - Branching for experimental features
   - Pull requests for collaboration
   - GitHub Issues for bug tracking

5. ✅ **Improve Your Repository**
   - Add screenshots to README
   - Create a Wiki
   - Add badges to README
   - Set up GitHub Actions (automated builds)

### Resources to Learn More

**Git:**
- https://try.github.io/ (Interactive tutorial)
- https://learngitbranching.js.org/ (Visual learning)
- https://git-scm.com/doc (Official docs)

**GitHub:**
- https://docs.github.com/ (Complete documentation)
- https://guides.github.com/ (Step-by-step guides)
- https://skills.github.com/ (Interactive courses)

---

## 🎉 Congratulations!

You now know:
- ✅ What GitHub is and why it's useful
- ✅ How to create a GitHub account
- ✅ How to install and configure Git
- ✅ How to create a repository
- ✅ How to push code to GitHub
- ✅ How to create releases
- ✅ How to share your plugin
- ✅ How to make updates

**You're now a GitHub user!** 🚀

Your plugin is backed up, version controlled, and ready to share with the world.

---

**Need help?** 
- Check the [Troubleshooting](#troubleshooting) section
- Search on Google: "git [your problem]"
- Ask on Stack Overflow: https://stackoverflow.com/questions/tagged/git

Happy coding! 🎮
