# Add filter controls to the existing waveform viewer

**Goal.** An operator can compare a raw capture with a smoothed trace, choose a window that preserves the pulse, and tell which settings produced the displayed result.

**Opening narration.** “This viewer already plots a device capture and its nine-sample average. I want the operator to adjust the smoothing while keeping the raw measurement available for comparison.”

## Before recording

Run the tagged starter once on the Mac. Resolve Maven downloads and Scene Builder setup, disable IDE AI assistance, and set the required desktop appearance before capture. Keep the original FXML, controller and Signal class available in IntelliJ. Rehearse the timing. Start the recording with the original screen and the settings work still to do.

## Three decisions to make on screen

1. **Algorithm and alignment.** Use the same capture to examine the raw six-sample pulse and the nine-sample trailing mean. A trailing mean uses readings available up to the plotted time and delays the apparent rise. A centered mean is possible for these complete captures but uses samples after the plotted time. Decide which timing convention the operator needs. Try widths 3, 9 and 21 on the same acquisition. Base the default on pulse height, timing and baseline noise. A width of 1 gives an exact comparison with the raw signal.
2. **First and last samples.** Each acquisition is independent. Inspect the first sample, which sits near 1 V. The starter divides by the number of readings available at the start. Compare this with hiding values until a full window exists. Dividing by the full window from the start would draw a false rise from near zero. For a trailing average the last sample already has its preceding readings. A centered average needs a policy at both ends. Keep the x coordinates aligned when omitting any points.
3. **Operator controls and changing data.** Expose an enable checkbox and an integer width in samples. Show the valid range for the current capture. Decide whether a shorter capture should silently shrink an applied width or explicitly suspend smoothing and show the raw curve until corrected. The latter preserves the operator's chosen value. Consider pending edits separately from applied settings. Apply commits once. Cancel or closing the window discards pending edits. One main-screen label should describe what is actually plotted.

## Suggested 20-minute recording

| Minutes | Action | Evidence |
|---|---|---|
| 0–3 | Run the baseline from IntelliJ. Inspect the short capture, follow render() into Signal.movingAverage(), and compare the first sample and pulse. | Explain the timing and edge treatment using actual samples. |
| 3–5 | In Scene Builder edit viewer.fxml. Add a Filter Settings button and a status label alongside Acquire. | Original chart and capture controls remain usable. |
| 5–9 | Create filter-settings.fxml with a compact form, checkbox, integer input, range or validation label, Apply and Cancel. Set IDs and action handlers in Scene Builder. | The operator sees units, allowed range and the action that commits an edit. |
| 9–15 | In IntelliJ replace the fixed width with applied settings and connect the form. Load it in a separate non-modal window owned by the viewer. Initialize draft controls from applied values. Revalidate on capture changes and immediately before Apply. Render against the existing seed. | Open the form, change the width, cancel, then reopen and apply. Changing settings must never acquire another waveform. |
| 15–19 | Run the acceptance checks below. Use a breakpoint at render() to distinguish the draft width, applied width and current capture length. Adjust the default after comparing traces. | Demonstrate how your observations changed the screen or behavior. |
| 19–20 | Review the FXML/controller diff in IntelliJ and show the working viewer. | State your selected width and the drawback you accepted. |

Budget about five minutes of actual typing, including FXML IDs and labels. The 35% ceiling for twenty minutes is seven minutes. Keep IntelliJ as the primary app. Track time actually spent in the separate Scene Builder and running viewer during rehearsal. If implementation overruns, use the time needed to demonstrate and verify the work and recheck the ratio. Keep a single filter algorithm in scope.

## Acceptance checks

- On the 32-sample capture, width 1 reproduces each raw point. Compare widths 3 and 9 without pressing Acquire. Record how the pulse and its apparent timing change.
- On 256 samples, enter 101 as a draft. Switch to 32 before applying. Verify Apply rejects that draft and the existing valid setting still renders.
- Apply 101 on 256, then switch to 32. Demonstrate your chosen behavior for an already applied setting. The chart and status must agree even with the dialog closed.
- Try zero, an entry longer than the capture, and exactly the capture length. Empty or nonnumeric input must never crash the viewer.
- Disable smoothing, apply, close and reopen. Edit and cancel. Verify the raw curve and the previously applied state. Press Acquire and confirm both enabled curves update from the same new capture.

**Closing narration.** Show the measured result and complete this sentence in your own words: “I chose a window of ___ samples because ___. When the device sends fewer readings than the selected width, the viewer ___.”
