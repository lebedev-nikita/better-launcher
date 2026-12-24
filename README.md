# Better Launcher

A native Kotlin home-screen launcher for **Android 12+ (API 31)**. The project follows Niagara's interface and workflows under the Better Launcher name, using original code and assets. The home screen displays real installed apps and can become Android's default HOME launcher.

Stable release **0.3.1** accounts for non-removable Android system and restricted apps in the app management menu. It builds on 0.3.0's complete English and Russian interface resources and 0.2.0's vertical favorites, populated A–Z/# alphabet with a wave gesture, search, app menus, notifications, folders, one home widget and a separate widget page to the left. All app-owned menus share a navy and pale blue style. Apps, folders and live widgets reorder in place through one drag handle. Widgets move by their content and resize through four edge handles on a 12 dp grid, with native CLOCK_TICK feedback for each applied size change. Widget selection offers search, provider previews and a result alphabet. Full Niagara/Niagara Pro parity has not been achieved; see [feature coverage](docs/features.md).

[Repository](https://github.com/lebedev-nikita/better-launcher) · [Stable release 0.3.1 and APK](https://github.com/lebedev-nikita/better-launcher/releases/tag/v0.3.1) · [Previous stable release 0.3.0](https://github.com/lebedev-nikita/better-launcher/releases/tag/v0.3.0). The repository is private; downloads require access.

## Project documentation

| Document | Read for |
| --- | --- |
| [AGENTS.md](AGENTS.md) | Working rules, invariants and required checks |
| [PRODUCT.md](PRODUCT.md) | Product requirements and the selected platform/direction |
| [DESIGN.md](DESIGN.md) | Native UI geometry, colors, typography and scaling |
| [Home surface](docs/home-surface.md) | Home-screen layout and interactions |
| [Feature coverage](docs/features.md) | Implemented functionality and remaining work |
| [Languages](docs/localization.md) | English/Russian resources and regional formats |
| [0.3.1 release notes](docs/releases/0.3.1.md) | This patch release and its verification |

Historical release notes and verification reports:

| Document | Scope |
| --- | --- |
| [Release 0.3.0](docs/releases/0.3.0.md) | Historical release details and verification |
| [Release 0.2.0](docs/releases/0.2.0.md) | Historical release details and verification |
| [Release 0.2.0-rc.60](docs/releases/0.2.0-rc.60.md) | Historical release details and verification |
| [Release 0.2.0-rc.57](docs/releases/0.2.0-rc.57.md) | Historical release details and verification |
| [Release 0.2.0-rc.56](docs/releases/0.2.0-rc.56.md) | Historical release details and verification |
| [Release 0.2.0-rc.55](docs/releases/0.2.0-rc.55.md) | Historical release details and verification |
| [Release 0.2.0-rc.54](docs/releases/0.2.0-rc.54.md) | Historical release details and verification |
| [Release 0.2.0-rc.53](docs/releases/0.2.0-rc.53.md) | Historical release details and verification |
| [Release 0.2.0-rc.52](docs/releases/0.2.0-rc.52.md) | Historical release details and verification |
| [Release 0.2.0-rc.51](docs/releases/0.2.0-rc.51.md) | Historical release details and verification |
| [Release 0.2.0-rc.50](docs/releases/0.2.0-rc.50.md) | Historical release details and verification |
| [Release 0.2.0-rc.49](docs/releases/0.2.0-rc.49.md) | Historical release details and verification |
| [Release 0.2.0-rc.48](docs/releases/0.2.0-rc.48.md) | Historical release details and verification |
| [Release 0.2.0-rc.47](docs/releases/0.2.0-rc.47.md) | Historical release details and verification |
| [Release 0.2.0-rc.45](docs/releases/0.2.0-rc.45.md) | Historical release details and verification |
| [Release 0.2.0-rc.46](docs/releases/0.2.0-rc.46.md) | Historical release details and verification |
| [Widget search verification](docs/widget-search-verification.md) | Historical release details and verification |
| [Release 0.2.0-rc.43](docs/releases/0.2.0-rc.43.md) | Historical release details and verification |
| [Release 0.2.0-rc.42](docs/releases/0.2.0-rc.42.md) | Historical release details and verification |
| [Release 0.2.0-rc.41](docs/releases/0.2.0-rc.41.md) | Historical release details and verification |
| [Release 0.2.0-rc.40](docs/releases/0.2.0-rc.40.md) | Historical release details and verification |
| [Release 0.2.0-rc.39](docs/releases/0.2.0-rc.39.md) | Historical release details and verification |
| [Release 0.2.0-rc.38](docs/releases/0.2.0-rc.38.md) | Historical release details and verification |
| [Release 0.2.0-rc.37](docs/releases/0.2.0-rc.37.md) | Historical release details and verification |
| [Release 0.2.0-rc.36](docs/releases/0.2.0-rc.36.md) | Historical release details and verification |
| [Release 0.2.0-rc.35](docs/releases/0.2.0-rc.35.md) | Historical release details and verification |
| [Release 0.2.0-rc.34](docs/releases/0.2.0-rc.34.md) | Historical release details and verification |
| [Release 0.2.0-rc.33](docs/releases/0.2.0-rc.33.md) | Historical release details and verification |
| [Release 0.2.0-rc.32](docs/releases/0.2.0-rc.32.md) | Historical release details and verification |
| [Release 0.2.0-rc.31](docs/releases/0.2.0-rc.31.md) | Historical release details and verification |
| [Release 0.2.0-rc.30](docs/releases/0.2.0-rc.30.md) | Historical release details and verification |
| [Release 0.2.0-rc.29](docs/releases/0.2.0-rc.29.md) | Historical release details and verification |
| [Release 0.2.0-rc.28](docs/releases/0.2.0-rc.28.md) | Historical release details and verification |
| [Release 0.2.0-rc.27](docs/releases/0.2.0-rc.27.md) | Historical release details and verification |
| [Release 0.2.0-rc.26](docs/releases/0.2.0-rc.26.md) | Historical release details and verification |
| [Release 0.2.0-rc.25](docs/releases/0.2.0-rc.25.md) | Historical release details and verification |
| [Release 0.2.0-rc.24](docs/releases/0.2.0-rc.24.md) | Historical release details and verification |
| [Release 0.2.0-rc.23](docs/releases/0.2.0-rc.23.md) | Historical release details and verification |
| [Release 0.2.0-rc.22](docs/releases/0.2.0-rc.22.md) | Historical release details and verification |
| [Release 0.2.0-rc.21](docs/releases/0.2.0-rc.21.md) | Historical release details and verification |
| [Favorites order verification](docs/favorites-order-verification.md) | Historical release details and verification |
| [Release 0.2.0-rc.7](docs/releases/0.2.0-rc.7.md) | Historical release details and verification |
| [Release 0.1.8](docs/releases/0.1.8.md) | Historical release details and verification |
| [Release 0.2.0-rc.15](docs/releases/0.2.0-rc.15.md) | Historical release details and verification |
| [Release 0.2.0-rc.11](docs/releases/0.2.0-rc.11.md) | Historical release details and verification |
| [Release 0.2.0-rc.16](docs/releases/0.2.0-rc.16.md) | Historical release details and verification |
| [Release 0.1.9](docs/releases/0.1.9.md) | Historical release details and verification |
| [Release 0.2.0-rc.14](docs/releases/0.2.0-rc.14.md) | Historical release details and verification |
| [Release 0.1.7](docs/releases/0.1.7.md) | Historical release details and verification |
| [Verification 0.1.3](docs/verification-0.1.3.md) | Historical release details and verification |
| [Release 0.1.3](docs/releases/0.1.3.md) | Historical release details and verification |
| [Verification](docs/verification.md) | Historical release details and verification |
| [App navigation verification](docs/app-navigation-verification.md) | Historical release details and verification |
| [Release 0.2.0-rc.2](docs/releases/0.2.0-rc.2.md) | Historical release details and verification |
| [Release 0.1.5](docs/releases/0.1.5.md) | Historical release details and verification |
| [App menu verification](docs/app-menu-verification.md) | Historical release details and verification |
| [Release 0.1.4](docs/releases/0.1.4.md) | Historical release details and verification |
| [Widgets verification](docs/widgets-verification.md) | Historical release details and verification |
| [Verification 0.2.0 rc.1](docs/verification-0.2.0-rc.1.md) | Historical release details and verification |
| [Release 0.2.0-rc.20](docs/releases/0.2.0-rc.20.md) | Historical release details and verification |
| [Release 0.2.0-rc.17](docs/releases/0.2.0-rc.17.md) | Historical release details and verification |
| [Release 0.2.0-rc.19](docs/releases/0.2.0-rc.19.md) | Historical release details and verification |
| [Release 0.2.0-rc.1](docs/releases/0.2.0-rc.1.md) | Historical release details and verification |
| [Release 0.1.2](docs/releases/0.1.2.md) | Historical release details and verification |
| [Release 0.1.1](docs/releases/0.1.1.md) | Historical release details and verification |
| [Release 0.1.0](docs/releases/0.1.0.md) | Historical release details and verification |
| [Shortcut icons verification](docs/shortcut-icons-verification.md) | Historical release details and verification |
| [App menu motion verification](docs/app-menu-motion-verification.md) | Historical release details and verification |
| [Release 0.2.0-rc.8](docs/releases/0.2.0-rc.8.md) | Historical release details and verification |

## Stack and environment

The project has one Android module, `app`. Native Views are constructed in Kotlin; settings use Material 3. Application logic lives in `app.better.launcher`. There is no separate server, account system or deployment infrastructure.

| Parameter | Value | Source |
| --- | --- | --- |
| Minimum Android version | API 31 / Android 12 | [app Gradle](app/build.gradle.kts) |
| Compile SDK / Target SDK | 36 / 36 | [app Gradle](app/build.gradle.kts) |
| Application ID / namespace | `app.better.launcher` | [app Gradle](app/build.gradle.kts) |
| Kotlin | 2.2.21 | [root Gradle](build.gradle.kts) |
| Android Gradle Plugin | 8.13.2 | [root Gradle](build.gradle.kts) |
| Gradle | 8.13 through the wrapper | [wrapper properties](gradle/wrapper/gradle-wrapper.properties) |
| JVM target | 17; builds support JDK 17 or 21 | [app Gradle](app/build.gradle.kts) |
| Android ICU | System Russian-Latin/BGN transliteration; no separate JAR | [AppListRules](app/src/main/java/app/better/launcher/AppListRules.kt) |
| Material Components | 1.13.0 | [app Gradle](app/build.gradle.kts) |

Install Android SDK Platform 36, Build Tools 35.0.0 and Platform Tools with `adb`. Integration tests need a phone or emulator; UI scripts also need Python 3. Android Studio can open the repository root, select the Gradle JDK and install SDK components. Gradle files are authoritative; update this table when changing tool versions.

## Get the code and build

With an authenticated GitHub CLI:

```sh
gh repo clone better-launcher/better-launcher
cd better-launcher
```

Create `local.properties` in the repository root with your SDK's absolute path, or let Android Studio create it:

```properties
sdk.dir=/absolute/path/to/android-sdk
```

```sh
java -version
python3 scripts/check-localization.py
./gradlew :app:assembleDebug
```

The APK is `app/build/outputs/apk/debug/app-debug.apk`. The first Gradle run downloads the wrapper and dependencies. On Windows use `gradlew.bat`; shell examples otherwise assume POSIX. `local.properties`, build directories and local APKs are ignored by Git. Keep SDK paths, signing keys, tokens and user backups outside tracked files.

## Installation and use

Install a release APK manually or use adb. Always specify a serial when multiple devices are attached:

```sh
adb devices
adb -s emulator-5580 install -r app/build/outputs/apk/debug/app-debug.apk
adb -s emulator-5580 shell am start -n app.better.launcher/.MainActivity
```

Replace `emulator-5580` with your device. Open Better Launcher settings → **Default home app**, then select Better Launcher in Android's dialog. To switch back, use Android's default home app settings.

| Action | Result |
| --- | --- |
| Tap an app | Launch it |
| Hold an app name | Manage favorites, rename, hide with undo, uninstall (for removable apps) or open app info |
| Favorite app menu → Reorder | Drag apps/folders using ≡, or use keyboard/accessibility actions |
| Hold an app icon | Notifications, quick actions and attached apps |
| Slide along the alphabet | Jump to an app-list section |
| Tap the alphabet's star | Return to favorites |
| Swipe up on empty space, or press Search | Search, including hidden apps; Enter launches the first result |
| Settings → Calendar | Upcoming calendar events |
| Swipe right on home, including an app row | Open the widget page to the left |
| Swipe left on the widget page | Return home |
| Settings → Widgets | Open widgets without a gesture |
| Hold empty space on home | Settings |
| Hold empty space on the widget page | Choose a widget |
| Swipe a feedback message sideways | Dismiss it without undoing its action |

The launcher uses Android's system wallpaper. **Wallpaper** opens the system picker directly. **Wallpaper dimming** saves immediately, from 0–100% in 1% steps; the default is 20%. Increase it for readable text on bright wallpapers. Legacy built-in wallpaper preferences, including those in format-1 backups, no longer affect the background.

The app-name menu has the real app icon, a tappable title and one flat command list: favorites, reorder for favorites, hide, uninstall for removable apps, and app info. Preinstalled system apps (including updated system apps) and apps blocked by user uninstall restrictions omit uninstall and keep App info, where Android exposes disabling and force-stopping. Better Launcher settings appear below a divider. Tapping the title opens renaming in the same sheet with a right-aligned Save button and IME-safe space. The menu enters in 300 ms and exits in 180 ms, respects disabled system animations, scrolls in short/large-font windows, and closes with Back, HOME or an outside tap. Notifications, shortcuts and attached apps belong to the icon menu; **Add apps** changes its attached apps. There is no redundant owner-app Open action.

A nonempty search finds hidden apps by original name or alias. Holding a hidden result offers **Show again**, which saves immediately, preserves the query and does not add the app to favorites. Hidden apps stay out of the unfiltered list and alphabet. Hiding the last visible app in a section removes its letter immediately, including #; undo and Show again restore it.

Home has no built-in clock/date or permanent bottom controls. Android's status bar supplies the time; favorites use the full height between system insets, without the former 66 dp footer reserve. Search and Menu/Shift+F10 open search and settings; named accessibility actions expose search, widgets and settings. A pinned Done footer appears only during favorite reordering. The ≡ handle shares the title line, with no separate button row or visible arrow controls. Dragging autoscrolls at edges; ↑/↓ and named accessibility actions also reorder. Release or keyboard/accessibility actions save the order; cancellation preserves it. Done/Back finish reordering and HOME restores ordinary home. App selection and folder creation remain in favorite settings.

Settings use a full navy background behind both system bars, with controls inside safe insets. Returning home, to search or to widgets reveals the wallpaper again. Home supports one widget; others form a live vertical list on the left page. The page has no title, top controls or home footer. Hold empty space, including gaps, to add a widget; Menu/Shift+F10 and an accessible Add widget action provide alternatives. Add the home widget through settings. With multiple page widgets, Reorder enters an in-place live drag mode with a single ≡ handle, keyboard/accessibility actions and automatic saving. Cancel keeps previous positions; Back ends reordering and HOME returns home. Duplicate providers receive numbered handle labels during this mode. Home binding, sizes and offsets are preserved.

Widgets have no launcher-added app headings or persistent menu buttons. Hold the widget for Move and resize, provider settings when available, placement on home from the page, or removal. Move the content in two axes; resize through its top/bottom/side edges. Changes snap to 12 dp within provider constraints. Every applied width/height change requests CLOCK_TICK on Android 12+, including keyboard/accessibility input. Repeated values, limits, movement without resizing, release without a new size and cancellation add no tick. System haptic settings apply. The focused body supports arrows and named movement actions; edges support range actions.

The home widget has a separate inset-safe-width region and starts immediately below the status bar, normally centered with approximately 36 dp side margins plus provider padding. Side handles can expand it to the exact available width even between grid points, subject to provider limits. The top handle moves inside the widget near the status bar to preserve its 48 dp target. The page keeps 28 dp margins. Movement is constrained to the widget's region and the area above the editor toolbar. Geometry saves immediately; Done, an outside tap, Back or HOME end editing. The menu uses a four-arrow Move and resize icon and omits Reset size and position and transfer from home to the widget page; page widgets retain Go to home screen. Provider taps/scrolling still work, and Menu/Shift+F10 plus Configure widget expose the same menu. Choosing a replacement home widget moves the previous one to the page. Existing widget stacks keep the first widget on home and place the rest on the left page.

Feedback messages last at most three seconds, including App hidden with Undo. Swipe either way to dismiss; short/cancelled gestures restore the message. A new message replaces the previous one. Messages appear over the active dialog window; moving between windows does not extend their lifetime. Escape/Delete and an accessibility dismiss action are available when focused.

## Architecture and lifecycle

Sources are in [app/src/main/java/app/better/launcher](app/src/main/java/app/better/launcher).

| Module | Responsibility |
| --- | --- |
| MainActivity | Screens, sheets, permissions, calendar, MediaSession and background-task coordination |
| AppCatalog | LauncherApps across profiles, real icons, launch, shortcuts and initial favorites |
| AppSearchIndex / AppListRules | Prepared search/order, normalization and system ICU alphabet sections |
| AppListAdapter | Recycled visible app rows and section positions |
| LauncherStore | Preferences, folders, aliases, hidden apps/shortcuts and validated JSON backup |
| LauncherViews / PageSwipeLayout | Wallpaper dimming, glyphs, alphabet and page gestures |
| LauncherNotificationService | NotificationListenerService and in-memory NotificationHub |
| WidgetController / WidgetHostContext | Hosting, binding/configuration, placement, geometry and external RemoteViews context |
| WidgetPickerView | Background provider catalog, previews and filtered recycled rows |
| WidgetTouchFrame / WidgetResizeOverlay / WidgetResizeGeometry | Long press, native edge editor and pure geometry rules |
| InlineOrderEditor | In-place row/widget dragging, edge autoscroll and accessible handles |
| WidgetSpacingPreview | Stable schematic preview of saved spacing |
| TransientMessageView | Swipe dismissal, timeout, keyboard/accessibility and detachment cleanup |
| WeatherRepository | Open-Meteo city search and current weather |
| CalendarEventFormatting | Locale-aware dates and the user's 12/24-hour format |

[styles.xml](app/src/main/res/values/styles.xml) defines themes/color roles; [AndroidManifest.xml](app/src/main/AndroidManifest.xml) declares components and permissions. The [app icon](app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml) is adaptive. `.impeccable/design.json` is a design-system sidecar; its HTML/CSS examples illustrate native components and are not the current Android implementation.

MainActivity is singleTask. A new HOME intent dismisses dialogs/IME and returns home. LauncherApps callbacks and Activity resume refresh the catalog. Catalog/ICU preparation, calendar, weather and file reads run in executors; a main-thread Handler updates Views. Search prepares its index during catalog loading and refreshes after rename, hide or import. ListView creates only visible rows; alphabet jumps use prepared positions instead of measuring the entire catalog. Moving within one letter animates the wave without repeated navigation. Leaving search or selecting a letter cancels a pending keyboard request. Lifecycle callbacks release subscriptions, timers and executors.

Widget content/previews inflate through a framework context with the current window configuration, without AppCompat/Material replacing provider Views. This avoids incompatible constructor/layout inflation in external widgets. Host IDs and pending bind/configuration state survive cancellation and recreation. Notification updates preserve home scroll and defer rebuilding during an active gesture or open menu; closing the menu applies pending updates.

## Storage and integrations

Settings use the private `launcher` SharedPreferences file. AppEntry IDs are `<Android-profile-serial>:<ComponentName>`; package names alone cannot distinguish profiles or multiple launcher activities.

| Data | LauncherStore representation |
| --- | --- |
| Favorites | Ordered app/folder IDs in `favorites` |
| Hidden apps | ID set in `hidden` |
| Names | `alias:<app ID>` |
| Folders | `folder:<UUID>` JSON with `name` and `apps` |
| Attached apps | `popup:<app ID>` |
| Hidden shortcuts | Shortcut ID lists scoped to the profiled AppEntry ID |
| Widgets | Local `widgets`, `homeWidgetId`, `pendingWidgetId`, `pendingWidgetDestination`; `widgetSizes` maps IDs to width/height/top/horizontal offset in dp |
| Appearance/weather | Typed preferences, selected city and coordinates; integer `wallpaperDimming` from 0–100 |

Import accepts legacy `dimWallpaper`: true maps to 20%, false to 0%; explicit wallpaperDimming takes precedence. Wrong types/out-of-range values are rejected before writes. Exports have `version: 1` and `preferences`; this is the backup format version, independent of the app version. Legacy `clock24` and `smallClock` from 0.1.0 backups remain accepted but no longer affect the UI. Import validates all allowed keys, types and nested JSON before changing data. Invalid files leave previous settings intact; reads are limited to 1,000,000 characters. Export excludes device-local widget IDs/geometry, home selection and pending binding; import preserves those device values. Earlier backups remain compatible. Android backup is disabled in the manifest and [extraction rules](app/src/main/res/xml/data_extraction_rules.xml); manual backup uses Android's file picker.

Widget spacing is 0–32 dp in 1 dp steps, default 8 dp, with immediate saving and a stable live preview. Integer `widgetSpacing` belongs to backup version 1; old files without it use 8 dp. Invalid types/ranges are rejected without changing widget IDs or geometry.

Quick actions display publisher-provided LauncherApps icons, including conversation avatars when supplied. Background loading preserves publisher colors and work-profile badges; an arrow is the stable fallback without shifting text. No contact permission is needed. Each trailing cross hides only that shortcut in Better Launcher and leaves the menu open. Undo hiding restores the most recently hidden action in that sheet; Show hidden actions restores all for the app. Saved IDs include the profiled AppEntry identity, so renaming a shortcut does not restore it. Format-1 backups include this preference; older files show all actions and malformed ID lists are rejected before writes.

| Integration | Access and behavior |
| --- | --- |
| HOME | The user chooses ROLE_HOME in Android's dialog |
| Notifications | Separate Android notification-listener access; package and UserHandle filtering |
| Music | Active MediaSessions through notification access |
| Calendar | READ_CALENDAR requested when events are opened; up to 12 events over seven days |
| Widgets | Android binding permission and provider configuration |
| Uninstall | REQUEST_DELETE_PACKAGES opens Android's confirmation for removable apps; non-removable system/restricted apps omit Uninstall and use App info |
| Weather | INTERNET; manually selected city, no location access |

Notification contents stay only in NotificationHub memory and are neither persisted nor sent over the network. Calendar events are read locally. Network traffic is for city/forecast requests to `geocoding-api.open-meteo.com` and `api.open-meteo.com`. Both connect/read timeouts are eight seconds; weather refreshes every 30 minutes or explicitly. No Open-Meteo API key is required.

Widget search immediately matches every query word against widget/app names, ignoring case/diacritics; an empty query returns all providers. One tonal field with a magnifier replaces redundant title/Close controls; its clear action appears only for a nonempty query. Back/outside tap dismiss the picker. The result alphabet updates with filtering, empty results suggest changing/clearing the query, and IME Done hides the keyboard without selecting a widget. The picker is shared by home/page widgets. Provider previewLayout takes precedence over previewImage, otherwise Preview unavailable is shown. Previews are inert and browsing allocates no widget IDs. Choosing a row continues binding/configuration. Background catalog/preview work is cancelled on dismissal, rows are recycled, and the right alphabet supports Cyrillic transliteration, final #, star-to-start, keyboard and accessibility.

## Verification

```sh
python3 scripts/check-localization.py
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
./gradlew :app:assembleDebugAndroidTest
```

See [AGENTS.md](AGENTS.md#checks-by-change-type) for the checks required by each change. Unit tests cover search/order, hidden-app search and widget geometry. Device tests cover persistence/import integrity, real catalog/profile identities, lifecycle, gestures, menus, widget previews/hosting/reordering/resizing, alphabet bounds/haptics, spacing and messages. LocalizationTest covers English/Russian/fallback resources, plurals, provider labels, regional formats and actual Activity language switching. The source tests and [historical reports](docs/verification.md) record exact coverage and limitations.

Run connected tests only on a dedicated device with an explicit serial:

```sh
ANDROID_SERIAL=emulator-5580 ./gradlew :app:connectedDebugAndroidTest
```

Connected tests uninstall the application. Reinstall it and assign HOME before subsequent UI checks. The smoke script expects English app/system labels with Camera/Phone installed, initial favorites and the right alphabet. Run one script per device, clear old crash logs after investigating them, and restore temporary display/font/orientation changes.

```sh
adb -s emulator-5580 install -r app/build/outputs/apk/debug/app-debug.apk
adb -s emulator-5580 shell cmd package set-home-activity app.better.launcher/.MainActivity
adb -s emulator-5580 logcat -c
python3 scripts/smoke-test.py --serial emulator-5580
```

For main UI changes, verify Android 12 and the current target Android version in portrait, at narrow width/font scale 1.3, and in landscape. Confirm actual screenshot dimensions; a requested rotation that remains portrait does not count as landscape. Keep visual review separate from automated checks, and record untested physical/OEM/profile/permission scenarios explicitly.

### GitHub CI

[Android CI](.github/workflows/android-ci.yml) runs build/unit/lint/resource checks on pushes/PRs to main. Push/PR device coverage is API 36 instrumentation; scheduled and manual runs cover API 31/36 instrumentation plus portrait, narrow/font 1.3 and landscape smoke. Manual runs on main are the release check. The schedule is 04:23 Asia/Tbilisi, away from the busy UTC hour boundary.

[scripts/ci-device-tests.sh](scripts/ci-device-tests.sh) is for disposable emulators: it installs the app, assigns HOME, runs connected tests, reinstalls afterwards, and clears app data for initial smoke favorites/right alphabet. It restores size, font scale and rotation. Do not use it on an emulator containing wanted data.

Checks run on ubuntu-24.04. Unused .NET/CodeQL/NDK files are removed for disk space; the Gradle daemon stops after APK builds. Android Emulator is pinned to stable 36.3.10/build 14472402. Google APIs Pixel 7/x86_64 images use 3 GB RAM (`ram-size: 3072`, with actual guest MemTotal checked). API 31 uses 720×1600/280 dpi; API 36 uses 360×800/140 dpi to preserve logical dimensions while reducing software-rendering load. Backend is swiftshader_indirect with Vulkan disabled. Connected tests use a separate 1 GB JVM heap. The script waits 60 seconds for first-boot services, verifies launcher focus, rejects system ANRs and captures bootstrap diagnostics.

Android 16 stability on standard GitHub-hosted runners is not yet confirmed: System UI ANRs have occurred before app tests. Checks remain mandatory and fail on these infrastructure errors. An experiment with Intel macOS/four guest CPUs/a 15-minute boot timeout also ended in a system ANR and was not kept. One successful run does not prove that instability is resolved.

Gesture tests inject through UiAutomation because wallpaper windows have another UID; bounded long-press waits observe menu readiness. Rename cancellation waits for IME visibility and animation completion rather than assuming a fixed delay. Preview tests locate currently visible provider rows because asynchronous loading can recycle Views. Seven-day artifacts include debug APK, unit/connected/lint HTML/XML, smoke output, logcat, UI hierarchies and screenshots; early system logcat includes boot timeouts and failure diagnostics. CI does not publish releases or use release signing keys. Recommended merge checks are Build, unit tests and lint and Device tests (API 36). The current private-repository plan does not permit branch protection, so merge decisions must account for results manually. CI does not replace physical-device, TalkBack, work-profile, visual or physical-haptic checks.

### Troubleshooting

| Symptom | Check |
| --- | --- |
| SDK location/platform missing | local.properties, Platform 36 and Build Tools in SDK Manager |
| Java version error | java -version, Android Studio Gradle JDK; use 17 or 21 |
| INSTALL_FAILED_UPDATE_INCOMPATIBLE | Sign the update with the same key; uninstalling clears data, so export settings first |
| HOME opens another launcher | Android's default home app; assign HOME explicitly on test devices |
| No notifications/music controls | Notification access and an active notification/MediaSession |
| No weather/events | Selected city/internet; calendar permission and events within seven days |
| Smoke cannot find Camera/Phone | Emulator language/apps, initial favorites, alphabet side and reinstall after connected tests |

```sh
adb -s emulator-5580 logcat -d -s AndroidRuntime:E
```

## Git and releases

The primary branch is main and primary remote is origin (`https://github.com/better-launcher/better-launcher.git`). The optional personal remote points to the starter repository and is not the publication target. Check branch, remotes and staged contents before commits/pushes.

VersionName and increasing versionCode are defined in app/build.gradle.kts. Release 0.3.1 uses tag v0.3.1 and assets `better-launcher-0.3.1-release.apk`/`SHA256SUMS.txt`. Release builds enable R8/resource shrinking and must not be debuggable; debug APKs are only for verification.

Set BETTER_LAUNCHER_SIGNING_PROPERTIES to an absolute private Java properties file outside Git, containing storeFile, storePassword, keyAlias and keyPassword. StoreFile is an absolute keystore path. Keep both files owner-only and never print passwords. Without signing data, release signing validation fails. Updates retain the earlier Android Debug certificate for compatibility; this is a signed optimized release APK, but a separate production certificate/store distribution is not configured.

Update the version, run required checks/system transliteration and verify the signed APK on devices. Compare size/content with the previous release and record actual results/limitations in docs/releases/X.Y.Z.md. Merge the work into main, push origin/main, then build from its clean published commit and tag it. Follow [AGENTS.md](AGENTS.md#documentation-and-completion):

```sh
# In clean main after merging the working branch and committing version/release notes:
git push origin main
export BETTER_LAUNCHER_SIGNING_PROPERTIES=/absolute/private/path/release-signing.properties
./gradlew :app:assembleRelease :app:lintRelease
mkdir -p artifacts
cp app/build/outputs/apk/release/app-release.apk artifacts/better-launcher-X.Y.Z-release.apk
(cd artifacts && shasum -a 256 better-launcher-X.Y.Z-release.apk > SHA256SUMS.txt)
# Verify with apksigner/aapt, install, and check the final UI before tagging.
git tag -a vX.Y.Z -m "Better Launcher X.Y.Z"
git push origin vX.Y.Z
git fetch origin
git merge-base --is-ancestor 'vX.Y.Z^{}' origin/main && \
gh release create vX.Y.Z artifacts/better-launcher-X.Y.Z-release.apk artifacts/SHA256SUMS.txt \
  --repo better-launcher/better-launcher --title "Better Launcher X.Y.Z" \
  --notes-file docs/releases/X.Y.Z.md --verify-tag
```

Verify the remote commit/tag, download published assets and compare them with local files. Historical releases, including 0.1.0–0.1.5, remain records of their own builds; source changes do not replace their assets. Candidates use -rc.N in version/tag and `--prerelease --latest=false` to keep the stable release latest.

The interface follows [Niagara's official description](https://niagaralauncher.com/) and [pop-up documentation](https://help.niagaralauncher.app/article/115-pop-ups). Better Launcher code/icons are original; the home background is Android's wallpaper. A separate project LICENSE file has not yet been added.
