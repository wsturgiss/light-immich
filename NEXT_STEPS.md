# Next Steps

## Goal

Make Light Immich an independent Android backup app for Light Phone III and Immich.

## 1. Prepare the repository

1. Add a `.gitignore` for Android Studio, Gradle build output, local SDK paths, and signing files.
2. Check that `android/local.properties` and all `android/.gradle/` and `android/app/build/` files are not committed.
3. Keep `LICENSE` and `android/LIGHT_SDK_LICENSE` in the repository.
4. Add fork attribution in the README.

## 2. Remove Google Photos support

1. Delete the Google uploader and Google OAuth pairing code.
2. Remove the auth-server URL Gradle settings and `BuildConfig` fields.
3. Delete provider selection and make Immich the only backup destination.
4. Simplify setup to server URL, API key, connection check, and secure storage.
5. Update tests that refer to Google Photos or multiple providers.

## 3. Preserve backup safety

1. Keep the Room upload ledger and stable MediaStore asset identity.
2. Keep streaming uploads and SHA-256 duplicate protection.
3. Confirm an item is marked uploaded only after Immich confirms it.
4. Keep retries for temporary network and server errors.
5. Keep local media read-only. Never delete or modify photos.

## 4. Define version 1

1. Support images in `Pictures/Light/` and `Pictures/Screenshots/`.
2. Support JPEG, PNG, HEIC/HEIF, and WebP.
3. Support manual backup and periodic WorkManager backup.
4. Keep Wi-Fi-only backup as the default.
5. Provide a clear status screen with upload counts, last run, and last error.
6. Keep re-queue all photos as an explicit manual recovery action.

## 5. Write project documentation

1. Replace the README with Immich-only installation and setup instructions.
2. Explain required Immich API key permissions.
3. Document supported folders, file types, and network behavior.
4. Explain how the backup ledger, duplicate prevention, and re-queue action work.
5. State that this is an independent community project and not an official Light or Immich app.

## 6. Test before release

1. Build with JDK 17 or 21.
2. Run `./gradlew testDebugUnitTest assembleDebug` from `android/`.
3. Test first-run setup on a Light Phone III.
4. Test manual backup, Wi-Fi-only mode, and one-time cellular backup.
5. Interrupt an upload and confirm the next run retries safely.
6. Test a reboot and periodic backup scheduling.
7. Test invalid, revoked, and expired Immich API keys.
8. Test an offline or unavailable Immich server.

## 7. Release deliberately

1. Create and securely back up a release signing key.
2. Decide the first public version name and version code.
3. Build a signed APK and publish its SHA-256 checksum.
4. Test an in-place update using the same signing key.
5. Publish clear release notes and known limitations.
