# GIFT FLIP

Android-first TON NFT marketplace concept focused on discovering and flipping Telegram NFT gifts.

## Current status

The repository now contains an initial **Android / Jetpack Compose starter**:
- Dark premium marketplace home screen
- Sample gift listings (demo data only)
- Gradle project configuration
- GitHub Actions workflow that builds a debug APK on every push to `main`

## Important

This is an early UI scaffold. It does **not** yet connect to TON, a wallet, a marketplace indexer, or real NFT trading. Demo prices and listings are placeholders. No funds or NFTs can be bought or sold in this version.

## Build an APK

1. Open the repository's **Actions** tab.
2. Select **Android APK**.
3. Tap **Run workflow** (or wait for the build after a push).
4. Open the completed workflow run and download the `gift-flip-debug-apk` artifact.

The app uses Kotlin, Jetpack Compose, Android Gradle Plugin, and Java 17.

## Planned milestones

1. Verify the Android build and refine the marketplace UI.
2. Add TON network data and verified NFT collection/listing sources.
3. Integrate a non-custodial wallet connection and transaction signing.
4. Add safe buy/sell flows, fees, history, and trader rankings.

Security-sensitive wallet and transaction features will be implemented only after the data sources and signing flow are verified.
