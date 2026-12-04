# NyChess for Android, built on GitHub

GitHub builds the app for you. No Android Studio needed.
The app works **fully offline** and plays **against the 15 bots only**
(online play is switched off in the app).

## One-time setup (about 10 minutes)

1. Sign in at **github.com** (create a free account if you don't have one).
2. Click **+ (top right) > New repository**. Name it `NyChess`, choose
   **Private** or **Public**, tick **Add a README file**, and click **Create repository**.
3. On the new repository page click **Add file > Upload files**.
4. Open the unzipped `NyChessAndroid` folder on your computer, select
   **everything inside it** (not the folder itself) and drag it into the
   upload box. Then click **Commit changes**.
   - The folder `.github` is hidden on some computers. If you can't see it:
     on Windows File Explorer choose **View > Show > Hidden items**; on a Mac
     press **Cmd + Shift + .** in Finder.
   - If it still didn't upload, see "Add the build file by hand" below.
5. Click the **Actions** tab. A run called **Build NyChess app** starts by itself
   (if GitHub asks, click **I understand my workflows, go ahead and enable them**).
   It takes about 5 minutes. A green tick means it worked.

## Install on your phone

1. On your phone, open your repository on github.com (sign in if it's private).
2. Tap **Releases** (on the right on a computer, or near the bottom on a phone)
   and open the newest **NyChess build**.
3. Tap **NyChess.apk** to download it, then open it.
4. If Android asks, allow **Install unknown apps** for your browser, then tap **Install**.

Updating later: upload a changed file the same way. GitHub builds a new
release automatically; install it over the old app and your progress stays.

## Add the build file by hand (only if `.github` didn't upload)

1. On the repository page click **Add file > Create new file**.
2. Type the name exactly: `.github/workflows/build-apk.yml`
3. Copy everything from the `build-apk.yml` file in this folder into the box.
4. Click **Commit changes**. The build starts on the Actions tab.

## What's in the app

- All 15 bots, every time control, hints, undo, draw offers, premoves, dragging
- Elo, orbs, streaks, shop, customization, coaches, past games and game review
- Fonts and everything else are inside the app, so it works with no internet
- Progress is saved on the phone (lost only if you uninstall or clear app data)
- Not in the app: online play (it needs internet and a game server)

## Files

- `app/src/main/assets/index.html`: the game itself
- `app/src/main/assets/fonts/`: fonts bundled for offline play
- `app/src/main/res/drawable/ic_launcher_foreground.xml`: the app icon
- `.github/workflows/build-apk.yml`: the instructions GitHub follows to build the app
