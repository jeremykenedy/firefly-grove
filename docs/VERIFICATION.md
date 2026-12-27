# Verification

## Test scope

Host tests cover option mapping, random-selection bounds, settings validation, installer URL trust, release checksum verification, install/update/uninstall arguments, cancellation, and failure cleanup. Java line and branch coverage is enforced for the option resolver, settings validator and flight model. Python line and branch coverage is enforced for the standalone installer. Android framework rendering and DreamService lifecycle are exercised on an emulator or TV and are not represented as host-JVM coverage.

## Device evidence

Record device model, OS/API, logical and panel resolution, app version, settings, command, and screenshot path for each manual run. Verify the app appears in the system dream picker, the scene animates, D-pad focus works in settings, preview opens, and Back exits normally. Confirm system selection and enabled state before and after testing.

| Platform | Device | Result |
| --- | --- | --- |
| Android TV | Google TV emulator, API 34, 1920x1080 | Version 1.1.0 preview and settings were exercised on the running app. Two woodland frames changed with image RMSE 0.0336. This does not verify physical device selection or idle activation. |
| Physical Fire TV | Not tested for this release | We are looking for a Fire TV owner to test installation, screensaver selection and activation, and remote settings, then report the model, Fire OS/API, resolution, and results in the [issue tracker](https://github.com/jeremykenedy/firefly-grove/issues). |
| Physical Google TV | Not tested for this release | We are looking for a Google TV owner to run the same checks and report the model, OS/API, resolution, and results in the [issue tracker](https://github.com/jeremykenedy/firefly-grove/issues). |

Screenshots in `docs/screenshots/` must come from the running app. Keep the original device capture; do not retouch a screenshot to imply runtime behavior. Emulator captures establish Android application rendering only, not vendor idle activation, sustained thermal behavior, or native 4K composition.


## Captures in this repository

The 1.1.0 woodland, meadow, riverbank and settings captures in `art/screenshots/` came from the running Google TV API 34 emulator at 1920 by 1080. The bundled dream-picker thumbnail uses the woodland capture. [View the gallery](SCREENSHOTS.md). Emulator checks do not establish physical Fire TV idle activation or sustained performance.
