# GitHub Setup & Push Guide

## 🚀 Step-by-Step Instructions to Push to GitHub

### Prerequisites
- Git installed on your machine ([Download Git](https://git-scm.com/download/win))
- GitHub account ([Create Account](https://github.com/join))
- Project cloned locally

### Step 1: Create a GitHub Repository
1. Visit [GitHub.com](https://github.com)
2. Click `+` icon → Select **New repository**
3. Fill in repository details:
   - **Repository name**: `ai-spring-boot-hotel-booking`
   - **Description**: `A comprehensive Spring Boot 4 application implementing a multi-layered RESTful architecture for managing hotel bookings`
   - **Visibility**: Select `Public` or `Private`
   - **Initialize repository**: Do NOT check any initialization options (we'll push existing code)
4. Click **Create repository**

### Step 2: Configure Git Locally
Open PowerShell in your project directory and run:

```powershell
# Navigate to project
cd "E:\Spring Boot\ai-spring-boot-hotel-booking\ai-spring-boot-hotel-booking"

# Configure Git (first time only)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

### Step 3: Initialize Git Repository
```powershell
# Initialize git repository
git init

# Add all files
git add .

# Create initial commit
git commit -m "Initial commit: Hotel Booking System with Spring Boot 4"
```

### Step 4: Add Remote Repository
```powershell
# Replace USERNAME with your GitHub username
git remote add origin https://github.com/USERNAME/ai-spring-boot-hotel-booking.git

# Verify remote was added
git remote -v
```

### Step 5: Push to GitHub
```powershell
# Push to GitHub
git branch -M main
git push -u origin main
```

**Note**: If you get an authentication error:
- On Windows, use GitHub CLI: `gh auth login` or
- Use GitHub Personal Access Token (recommended)

### Step 6: Verify on GitHub
1. Go to your GitHub repository URL
2. You should see all project files uploaded
3. The README.md will be displayed on the main page

## 📝 Adding .gitignore (Important!)

A `.gitignore` file has already been created to exclude unnecessary files. Key exclusions:
- `target/` - Maven build artifacts
- `.classpath` - IDE specific files
- `.project` - IDE specific files
- `.springBeans` - Spring IDE extension
- `*.class` - Compiled Java files
- `*.log` - Log files
- `.DS_Store` - macOS files

## 🔑 Setting Up GitHub Authentication

### Option 1: GitHub CLI (Recommended)
```powershell
# Install GitHub CLI and authenticate
gh auth login

# Then push as usual
git push -u origin main
```

### Option 2: Personal Access Token
1. Go to GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Click **Generate new token**
3. Select scopes: `repo`, `gist`
4. Copy the token and use it as your password when git prompts

### Option 3: SSH Key (Advanced)
```powershell
# Generate SSH key
ssh-keygen -t ed25519 -C "your.email@example.com"

# Add SSH key to GitHub account
# Copy contents of ~/.ssh/id_ed25519.pub to GitHub Settings → SSH Keys

# Update remote URL to SSH
git remote set-url origin git@github.com:USERNAME/ai-spring-boot-hotel-booking.git
```

## 📤 Making Updates After Initial Push

```powershell
# After making changes to your code
git add .
git commit -m "Your commit message describing changes"
git push origin main
```

## 🏷️ Creating Releases (Recommended)

```powershell
# Tag a release
git tag -a v1.0.0 -m "Release version 1.0.0"
git push origin v1.0.0
```

Then on GitHub:
1. Go to Releases → Create a release from tag
2. Add release notes and description

## ✅ Post-Push Checklist

- [ ] Repository is visible on GitHub
- [ ] All files uploaded correctly
- [ ] README.md displays properly
- [ ] Add repository link to your portfolio
- [ ] Share with team members if needed
- [ ] Enable GitHub Pages (optional) for API documentation
- [ ] Set up branch protection rules (optional)

## 🔗 Useful GitHub Features to Set Up

### 1. Add Topics (Tags)
- `spring-boot`
- `java`
- `hotel-booking`
- `rest-api`
- `mysql`
- `jpa`
- `swagger`

### 2. Add Collaborators
Settings → Collaborators → Add people

### 3. Enable Issues & Discussions
Settings → Features → Enable Issues & Discussions

### 4. Add GitHub Actions (CI/CD)
Create `.github/workflows/maven.yml` for automatic testing on push

### 5. Protect Main Branch
Settings → Branches → Add rule for `main`:
- Require pull request reviews
- Require status checks to pass

## 📚 Useful Commands Reference

```powershell
# Clone the repository
git clone https://github.com/USERNAME/ai-spring-boot-hotel-booking.git

# Check status
git status

# View commit history
git log --oneline

# Create a new branch
git checkout -b feature/your-feature

# Merge branch to main
git checkout main
git merge feature/your-feature

# Delete a branch
git branch -d feature/your-feature

# Undo last commit (keep changes)
git reset --soft HEAD~1

# View differences
git diff
```

## 🆘 Troubleshooting

| Issue | Solution |
|-------|----------|
| "Repository not found" | Check repository URL and authentication |
| "fatal: not a git repository" | Run `git init` in project directory |
| "Everything up-to-date" | Make sure you have uncommitted changes |
| "Permission denied (publickey)" | Set up SSH keys or use HTTPS |
| "Could not read Username" | Use GitHub CLI (`gh auth login`) or Personal Access Token |

---

**Happy coding! Your project is now on GitHub! 🎉**

