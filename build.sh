#!/bin/bash

##############################################
# PersonalKeepInventory Build & Deploy Script
# 
# This script builds the plugin and optionally
# deploys it to your Minecraft server.
##############################################

set -e  # Exit on error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Configuration
PLUGIN_NAME="PersonalKeepInventory"
VERSION="1.0.0"
JAR_NAME="${PLUGIN_NAME}-${VERSION}.jar"

# Minecraft server path (adjust this to your server location)
# Based on your infrastructure: VM 100 at 192.168.0.60
SERVER_PATH="/opt/minecraft/plugins"  # Adjust as needed
SERVER_USER="minecraft"                # Adjust as needed
SERVER_HOST="192.168.0.60"            # From your infrastructure docs

echo -e "${BLUE}╔════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║  PersonalKeepInventory Build Script   ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════╝${NC}"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo -e "${RED}❌ Error: Maven is not installed${NC}"
    echo "Please install Maven: sudo apt install maven"
    exit 1
fi

echo -e "${YELLOW}🔨 Building plugin...${NC}"

# Clean and build
if mvn clean package; then
    echo -e "${GREEN}✅ Build successful!${NC}"
else
    echo -e "${RED}❌ Build failed!${NC}"
    exit 1
fi

# Check if JAR was created
if [ ! -f "target/${JAR_NAME}" ]; then
    echo -e "${RED}❌ Error: JAR file not found in target/${NC}"
    exit 1
fi

echo ""
echo -e "${GREEN}✅ Plugin compiled successfully!${NC}"
echo -e "${BLUE}📦 JAR location: target/${JAR_NAME}${NC}"

# Get file size
JAR_SIZE=$(du -h "target/${JAR_NAME}" | cut -f1)
echo -e "${BLUE}📊 File size: ${JAR_SIZE}${NC}"

echo ""

# Ask if user wants to deploy
read -p "$(echo -e ${YELLOW}Do you want to deploy to the Minecraft server? [y/N]: ${NC})" -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo ""
    echo -e "${YELLOW}🚀 Deploying to server...${NC}"
    
    # Method 1: Local server (if running on Proxmox host or VM)
    if [ -d "$SERVER_PATH" ]; then
        echo -e "${BLUE}📁 Copying to local server: $SERVER_PATH${NC}"
        
        # Backup old plugin if exists
        if [ -f "$SERVER_PATH/${JAR_NAME}" ]; then
            echo -e "${YELLOW}📦 Backing up old plugin...${NC}"
            cp "$SERVER_PATH/${JAR_NAME}" "$SERVER_PATH/${PLUGIN_NAME}-backup-$(date +%Y%m%d_%H%M%S).jar"
        fi
        
        # Copy new plugin
        cp "target/${JAR_NAME}" "$SERVER_PATH/"
        
        echo -e "${GREEN}✅ Plugin deployed locally!${NC}"
        echo -e "${YELLOW}⚠️  Remember to restart your Minecraft server${NC}"
    
    # Method 2: Remote server (via SSH/SCP)
    else
        echo -e "${BLUE}📡 Deploying to remote server: ${SERVER_USER}@${SERVER_HOST}${NC}"
        
        # Check SSH connectivity
        if ! ssh -q -o ConnectTimeout=5 "${SERVER_USER}@${SERVER_HOST}" exit; then
            echo -e "${RED}❌ Cannot connect to server via SSH${NC}"
            echo "Please check:"
            echo "  1. Server is running"
            echo "  2. SSH access is configured"
            echo "  3. SERVER_USER and SERVER_HOST variables are correct"
            exit 1
        fi
        
        # Backup old plugin on remote server
        echo -e "${YELLOW}📦 Backing up old plugin on remote server...${NC}"
        ssh "${SERVER_USER}@${SERVER_HOST}" "
            if [ -f $SERVER_PATH/${JAR_NAME} ]; then
                cp $SERVER_PATH/${JAR_NAME} $SERVER_PATH/${PLUGIN_NAME}-backup-\$(date +%Y%m%d_%H%M%S).jar
            fi
        "
        
        # Copy new plugin to remote server
        echo -e "${BLUE}📤 Uploading plugin...${NC}"
        scp "target/${JAR_NAME}" "${SERVER_USER}@${SERVER_HOST}:${SERVER_PATH}/"
        
        echo -e "${GREEN}✅ Plugin deployed remotely!${NC}"
        echo -e "${YELLOW}⚠️  Remember to restart your Minecraft server${NC}"
    fi
    
    echo ""
    echo -e "${BLUE}📋 Post-deployment steps:${NC}"
    echo "  1. Restart Minecraft server"
    echo "  2. Check logs for successful loading"
    echo "  3. Test with: /pki help"
else
    echo ""
    echo -e "${BLUE}📋 Manual deployment:${NC}"
    echo "  1. Copy target/${JAR_NAME} to your server's plugins folder"
    echo "  2. Restart your Minecraft server"
    echo "  3. Test with: /pki help"
fi

echo ""
echo -e "${GREEN}╔════════════════════════════════════════╗${NC}"
echo -e "${GREEN}║          Build Complete! 🎉            ║${NC}"
echo -e "${GREEN}╚════════════════════════════════════════╝${NC}"
