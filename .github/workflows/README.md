# Pet Screensaver

A live 3D screensaver for Android. Choose a dog and throw a frisbee, or choose a cat and throw a ball of string.

## Put it on GitHub

1. Unzip the download first. GitHub does not unzip files for you.
2. Make a new repository, then **Add file > Upload files**, and drag in everything from **inside** the `pet-screensaver` folder.
3. Check that a `.github` folder is there. It is often hidden or skipped. If it is missing, choose **Add file > Create new file**, name it `.github/workflows/build-android.yml`, and paste in everything from `workflow-copy.txt`.
4. Open the **Actions** tab. The build starts by itself. When it has a green tick, open it and download **pet-screensaver-test-apk**.

Each test APK is signed with a different temporary key. If a new one won't install, uninstall the old one first.

## Turn it on as your screensaver

1. Open the app and tap **Set as my screensaver**.
2. Pick **Pet Screensaver**, then choose when it starts (usually while charging or docked).

On most phones the setting is under Display > Screen saver. A few phones leave it out, but the app still works when you open it. While the screensaver is running, tap the screen, then the X, to close it.

## Google Play

Google Play needs a signed AAB. In the repository, open **Settings > Secrets and variables > Actions** and add:

| Secret | What it is |
|---|---|
| `KEYSTORE_BASE64` | your `.jks` signing key as base64 text |
| `KEYSTORE_PASSWORD` | the keystore password |
| `KEY_ALIAS` | the key's alias |
| `KEY_PASSWORD` | the key's password |

To make a new key and its base64 text on a computer with Java:

    keytool -genkeypair -v -keystore petscreensaver.jks -alias petscreensaver -keyalg RSA -keysize 2048 -validity 10000
    base64 -w 0 petscreensaver.jks > key.txt      # on a Mac: base64 -i petscreensaver.jks -o key.txt

Keep the `.jks` file and its passwords safe, and never upload them to the repository. Run the workflow again and download **pet-screensaver-google-play-aab**.

The package name is `com.petscreensaver.live`. It can't be changed after the first upload to Google Play. To change it before then, edit `applicationId` in `app/build.gradle` and the name before the `/` in `app/src/main/res/xml/pet_dream.xml`.

## What is where

- `app/src/main/assets/index.html`: the whole scene, pets, toys and sounds
- `app/src/main/java/`: the app, and the Android screensaver
- `store/`: Google Play icon, feature graphic, screenshots, listing text and privacy policy
