# Cubixia — Google Play Store Branding & Listing Kit

All store graphics and copy below are tailored to **Cubixia** (`com.mjgames.cubixia.enwqhd`) and follow Google Play Developer Program metadata policies (no emojis in app title, no ALL CAPS, no prohibited buzzwords like "Free", "Best", or "#1").

---

## 1. Visual Branding Assets (`public/play_store_branding/`)

| Asset | File Path | Dimensions | Format | Play Console Slot |
|---|---|---|---|---|
| **App Icon** | `public/play_store_branding/01_app_icon_512x512.png` | `512 × 512 px` | PNG (RGBA) | App icon |
| **Feature Graphic** | `public/play_store_branding/02_feature_graphic_1024x500.png` | `1024 × 500 px` | PNG (RGBA) | Feature graphic |
| **Screenshot 1 (Classic)** | `public/play_store_branding/03_screenshot_classic_1080x1920.png` | `1080 × 1920 px` | PNG (9:16) | Phone screenshots |
| **Screenshot 2 (Adventure)** | `public/play_store_branding/04_screenshot_adventure_1080x1920.png` | `1080 × 1920 px` | PNG (9:16) | Phone screenshots |
| **Screenshot 3 (Modes)** | `public/play_store_branding/05_screenshot_modes_1080x1920.png` | `1080 × 1920 px` | PNG (9:16) | Phone screenshots |
| **Screenshot 4 (Boosters & Themes)** | `public/play_store_branding/06_screenshot_boosters_1080x1920.png` | `1080 × 1920 px` | PNG (9:16) | Phone screenshots |

### Brand Color Palette
- **Primary Deep Midnight Navy:** `#0B0F1A`
- **Electric Cyan Accent:** `#00E5FF`
- **Emerald Cube Accent:** `#00BFA5`
- **Champagne Gold Accent:** `#FFD54F`

---

## 2. Google Play Store Listing Copy

### App Name (Max 30 characters)
- **Recommended:** `Cubixia` *(7 chars — matches launcher `app_name`)*
- **Descriptive Option:** `Cubixia: 8x8 Block Puzzle` *(25 chars)*

### Short Description (Max 80 characters)
`Place neon blocks on an 8x8 grid, chain combos, and conquer 30 puzzle levels.`
*(77 characters)*

### Full Description (Max 4,000 characters)
```text
Master the 8x8 grid in Cubixia, a tactile block puzzle experience built for quick sessions, strategic planning, and high-score runs.

Drag and drop colorful polyomino pieces onto the board to complete full horizontal rows or vertical columns. Clear multiple lines in a single move or string together consecutive clears to build your Combo Multiplier, ignite Fever Mode, and light up the board with glowing particle bursts.

FIVE DISTINCT GAME MODES
• Classic Mode: Pure endless 8x8 strategy. Plan ahead, use your Hold slot wisely, and push your personal record higher.
• Adventure Mode: Journey through 30 handcrafted levels across 5 chapters — Neon Awakening, Frost Cavern, Crystal Vault, Obsidian Crown, and Astral Citadel. Smash multi-hit ice tiles, break chained locks, open mystery crates, collect sparkling gems, and unlock Star Chests.
• Daily Challenge: Tackle a fresh shared 8x8 puzzle every day and compare your best score on the global daily leaderboard.
• Time Attack: Race against a 60-second clock where every cleared line adds precious bonus seconds.
• Zen Mode: Relax and clear blocks at your own pace with zero pressure.

STRATEGIC BOOSTERS & POWER-UPS
Turn tight boards into massive comebacks using earned Cube Coins:
• Hammer: Smash any single block on the board.
• 3x3 Area Bomb: Clear a 3x3 zone when space gets tight.
• Color Blast: Wipe every block of one matching color from the grid.
• Piece Rotate: Turn any tray piece 90 degrees to make the perfect fit.
• Smart Hint: Highlight the highest-scoring placement available.
• Piece Shuffle & Hold Slot: Refresh your tray or save a piece for later.

CUSTOM THEMES & DAILY REWARDS
• Unlock 5 distinct board styles using Cube Coins: Neon Cyber, Classic, Cozy Wood, Candy Crystal, and Obsidian Gold.
• Complete 4 rotating Daily Missions for bonus coins and power-ups.
• Spin the Lucky Spin wheel daily and build a 7-day Daily Login Streak for escalating coin and Hammer rewards.

CLOUD SYNC & LEADERBOARDS
• Play offline anytime in Guest Mode with local session saving.
• Sign in with Google to sync your active Classic and Daily Challenge sessions across devices and compete on the Top-50 Daily and All-Time Global Leaderboards.

POLISHED ARCADE FEEL
• Crisp haptic feedback, responsive drag-and-drop placement previews, and toggleable background music and sound effects.
```

---

## 3. Google Play Console Setup Checklist

- **App Category:** Game → **Puzzle**
- **Tags:** Block Puzzle, Casual, Offline, Single Player
- **Privacy Policy URL:** Required (host a privacy policy covering Google Sign-In, Firebase Firestore cloud sync, and AdMob rewarded ads).
- **Ads Declaration:** Select **"Yes, my app contains ads"** (uses Google AdMob Rewarded Ads with Google UMP consent management and `com.google.android.gms.permission.AD_ID`).
- **Data Safety Disclosures:**
  - **Personal info (Name, User IDs):** Collected optionally via Google Sign-In for leaderboards and cloud session sync (Guest Mode plays locally without sign-in).
  - **App activity / Game progress:** Saved scores, streaks, and sessions synced to Cloud Firestore when signed in.
  - **Device or other IDs:** Advertising ID used by Google Mobile Ads (AdMob) for rewarded ads, subject to UMP user consent.
- **Pre-Release Production ID Check:** Before uploading your signed `.aab` to Play Console, replace the Google test AdMob IDs (`ca-app-pub-3940256099942544~...`) in `app/build.gradle.kts` (`admobAppId` and `ADMOB_REWARDED_AD_UNIT_ID`) with your live AdMob App ID and Rewarded Ad Unit ID.
