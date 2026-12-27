# Changelog

## 2.4.0 - 2026-12-27

- Add **Share on LAN** for live camera frames in the Job Manager 1.7.0 dashboard. Sharing is off by default. Anyone who can reach the server can view shared video.

## 2.3.2 - 2026-11-27

- Automatically start the camera when CamerAim opens and remember the camera and resolution selected at manual start.

## 2.3.1 - 2026-11-21

- Replace separate restore/travel actions with **Re-reference XY & move to X0 Y0**: confirm the recovered origin, then immediately jog XY to it.
- Remove recovery's safe-Z setting, trust checkbox, and automatic Z lift. Assume the current Z is safe and leave Z position and zero unchanged.
- Retain camera-to-tool offset compensation, stale-reference checks, coordinate confirmation, and jog cancellation.

## 2.3.0 - 2026-11-21

- Recover a lost job XY origin by aligning the camera to an existing feature and selecting its matching point in the active job's top-down preview.
- Zoom, pan, fit the job, and snap to toolpath endpoints, corners, arc centers, and cutting paths. Preview the processed job UGS will actually send.
- Apply the calibrated camera-to-tool offset, set only work X/Y, and wait for coordinate feedback before enabling travel.
- Provide a separate safe-Z-then-XY move to the recovered origin, with jog cancellation and no descent if already above the chosen machine Z.
- Disarm stale references when the camera position, job, controller connection, or coordinate frame changes. Reject ambiguous coordinate transforms and multi-WCS jobs.

## 2.2.2 - 2026-11-11

- Automatically set work X/Y zero after the tool reaches the calibrated camera target and UGS reports Idle; leave Z unchanged.
- Refuse zeroing after an interrupted, rejected, disconnected, or alarmed camera move.
- Run positioning in the background and disable conflicting positioning actions while it completes.
- Remove the separate manual XY-zero button and add seven positioning regression tests.


## 2.2.1 - 2026-10-10

- Add dedicated **Lock parameters** button to protect calibrated XY offsets, feed rate, and aim drop from accidental adjustments.
- Remove confirmation check dialogs from **Move tool to crosshair** and **Aim height** buttons for instant 1-click positioning.
- Streamline release asset naming (`G-BASHWARE-CamerAim-2.2.1_for-UGS-2.1.6.nbm`) and optimize CI build speed.

## 2.2.0 - 2026-10-10

- Add Aim Height positioning: automated Z-homing cycle (`$H`) followed by lowering Z to a configurable optical drop distance (default 50 mm) for repeatable focal depth calibration.
- Expand Windows MediaCapture stream negotiation across VideoRecord and VideoPreview capture streams.
- Add standalone Swing preview runner (`preview.ps1` / `preview.bat`) and validation test harness without requiring full UGS runtime.
- Introduce companion local monitoring stack (ASP.NET Core server, Android client, and CNC simulator).

## 2.1.4 - 2026-09-08

- Replace the legacy OpenIMAJ/videoInput camera backend with Windows MediaCapture.
- Run camera discovery and capture in separate helper processes so a native camera failure cannot crash UGS.
- Populate resolutions and native formats from the selected camera's Windows-reported capabilities.
- Keep Preview FPS as an independent display limit and select a valid native mode automatically.
- Add bounded startup and frame timeouts, safe cancellation, and detailed copyable diagnostics.
- Show the build-derived plugin version in the panel header and restored UGS tab title.

## 2.1.3 - 2026-09-08

- Bypass the webcam-capture lock wrapper that could leave the target camera unavailable after a failed start.
- Keep the selected resolution while retrying the native UVC session at the camera's standard frame rates.
- Keep the selected Preview FPS as an independent maximum display rate.
- Release a failed native session before retrying.
- Show the plugin version after the G-BASHWARE CamerAim title in the UGS tab and Window menu.

## 2.1.2 - 2026-09-08

- Show only the seven resolution modes verified on the `5MP Camera` hardware profile.
- Remove substituted and rejected modes including 160 × 120, 320 × 240, 352 × 288, 1024 × 768, 1280 × 1024, 2048 × 1536, and 2560 × 1440.
- Add selectable 5, 10, 15, 20, 25, and 30 FPS preview limits and pass the same value to the UVC session.
- Preserve the selected preview FPS between UGS sessions.
- Increase the transparent crosshair center opening from 1 × 1 to 3 × 3 pixels.
## 2.1.1 - 2026-09-08

- Request camera modes at 30 fps to match common high-resolution MJPG UVC cameras.
- Serialize camera shutdown and restart so the previous native session fully releases the device.
- Verify the actual frame dimensions and retry the selected mode up to three times.
- Stop with a clear error when the camera substitutes another mode instead of silently falling back to 640 × 480.
- Reset the Start camera button when opening or capture fails.
- Add 160 × 120, 352 × 288, 1280 × 1024, 2048 × 1536, 2560 × 1440, and other common camera-mode candidates.
## 2.1.0 - 2026-09-07

- Brand the plugin as G-BASHWARE CamerAim.
- Translate all plugin UI, runtime messages, metadata, and build output to English.
- Add 1×, 2×, and 3× centered digital zoom.
- Add 0°, 90°, 180°, and 270° camera display rotation.
- Add camera modes through 2592 × 1944 with driver fallback.
- Leave one source pixel visible at the exact crosshair center.
- Add calibrated X/Y camera-to-tool movement and XY work-zero controls.
- Add guarded movement based on UGS connection, job, Idle, and jog capability state.
- Register the G-BASHWARE CamerAim update center.
