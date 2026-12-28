# Immich

Immich backs up photos from a Light Phone III to a self-hosted Immich
server. It is an independent community project, not an official Light or
Immich app.

## Install with Light Phone Manager

1. Enable USB debugging on the phone and connect it by USB.
2. Open [Light Phone Manager](https://github.com/greghare/light-phone-manager).
3. Drag `Immich-0.1.0.apk` onto the manager window, or select **Install
   APK file**.
4. Allow USB debugging on the phone if prompted.

You can also add this repository to Light Phone Manager after publishing the
APK as a GitHub Release asset. The asset name must not contain `debug`.

## Connect with a setup QR code

Instead of typing the server URL and API key on the phone, scan them from a
QR code made on your computer:

1. In Immich on the web, create an API key (Account Settings > API Keys).
2. On the computer, run:

   ```bash
   scripts/make-setup-qr.sh https://photos.example.com
   ```

   It prompts for the API key without echoing it (or reads `IMMICH_API_KEY`)
   and writes `immich-setup-qr.png`. Pass `--terminal` to also draw the code
   in the terminal, and `--allow-http` for an `http://` server on a trusted
   local network. Needs `qrencode` and `python3`.
3. On the phone, open Settings > Connect Immich > Scan setup code, allow
   camera access, and point the camera at the code.
4. Check the server URL, then tap Connect.

The QR code contains the API key. Delete the PNG once you have scanned it.

## Build a release APK

The release APK must always use the same signing key. Android will reject an
update signed with a different key.

The embedded Light Keyboard dependency is downloaded from GitHub Packages. Add
these values to the ignored `android/local.properties` file, or provide them as
the `GH_PACKAGES_USER` and `GH_PACKAGES_TOKEN` environment variables:

```properties
gpr.user=your-github-username
gpr.key=github-token-with-read-packages
```

1. Create and securely back up `android/release.jks`.
2. Copy `android/keystore.properties.example` to
    `android/keystore.properties` and enter the key details.
3. Run `./gradlew assembleRelease` from `android/` with JDK 17.
4. Install `app/build/outputs/apk/release/app-release.apk`, or rename it to
    `Immich-0.1.0.apk` before publishing it as a GitHub Release asset.

Do not commit the signing key or `keystore.properties`.
