# ROG Together Emulator

<p align="center">
  <strong>Use a regular NFC-capable Android phone to emulate a second device for ASUS ROG Together.</strong>
</p>

<p align="center">
  <img alt="Status" src="https://img.shields.io/badge/status-working%20proof%20of%20concept-brightgreen">
  <img alt="Platform" src="https://img.shields.io/badge/platform-Android-blue">
  <img alt="NFC" src="https://img.shields.io/badge/NFC-HCE-orange">
  <img alt="License" src="https://img.shields.io/badge/license-MIT-lightgrey">
</p>

---

## Overview

**ROG Together Emulator** is an experimental Android app that allows a regular NFC-capable Android phone to interact with the **ASUS ROG Together** feature as if it were another compatible ROG Phone.

The project was created after investigating how the ROG Together NFC interaction works. The final result is a small Android app that reproduces the expected NFC exchange using Android's built-in **Host Card Emulation** support.

No root access is required.

> To the best of my knowledge, this is the first publicly documented Android HCE implementation of the ASUS ROG Together NFC interaction. This does not guarantee that no earlier private or unpublished implementation exists.

---

## Demo video

### ROG Together Emulator

[![Demo on ROG Phone 9 Pro and ROG Phone 3 Strix](Video/Working!.mp4)]

> The ROG Phone 3 Strix had a broken screen. It was viewed and controlled from a PC using **scrcpy**.  
> scrcpy was only used to display and control the phone; it was not involved in the NFC communication.

---

## What it does

ROG Together normally expects two compatible ROG Phones to be placed back-to-back so they can communicate through NFC.

This app makes a regular Android phone behave like the second device.

In simple terms:

1. The ROG Phone starts the ROG Together interaction.
2. It looks for a specific NFC service on the nearby phone.
3. ROG Together Emulator responds with the information the ROG Phone expects.
4. The ROG Phone accepts the interaction as a valid ROG Together connection.

The app does not modify the ROG Phone, require root, or patch ASUS software.

---

## How it was discovered

The project started by examining the ASUS ROG Together application and identifying the part responsible for NFC communication.

The investigation showed that the interaction is much simpler than expected:

- the ROG Phone looks for a specific NFC application;
- it requests an identifier from the other device;
- it sends its own identifier back;
- the interaction is then processed by the ROG Together software.

An initial attempt was made to reproduce the internal Android broadcast used by the ASUS app. Android correctly blocked this because the broadcast is protected by the system.

The working solution was therefore to reproduce the NFC side directly using Android **Host Card Emulation**.

That allowed a standard Android phone to answer the ROG Phone in the same general format expected by ROG Together.

---

## Tested hardware

### Confirmed working

| Role | Device | Android version | Software / firmware version | Result |
|---|---|---:|---|---|
| Receiving ROG Phone | ASUS ROG Phone 9 Pro | `Android 16` | `36.0810.1810.80` | ✅ Working |
| Emulator phone | ASUS ROG Phone 3 Strix | `Android 11` | `18.0410.2203.201` | ✅ Working |
| Emulator phone | Samsung Galaxy S21 | `Android version not recorded` | `Firmware version not recorded` | ✅ Working |

### Expected compatibility

The emulator has now been successfully tested on both an ASUS ROG Phone and a non-ROG Samsung device.

This confirms that the emulator phone does not need to be a ROG Phone. It should work on other Android devices that support:

- NFC;
- Android Host Card Emulation;
- third-party HCE services.

ROG Phone 8 compatibility as the receiving device is likely, but it has not yet been verified by this project.

Other ROG Phone generations may also work if they use the same ROG Together NFC interaction.

Compatibility on the emulator side depends on the Android phone supporting:

- NFC;
- Android Host Card Emulation;
- third-party HCE services.

---

## Requirements

You need:

- one ASUS ROG Phone with ROG Together;
- one separate Android phone with NFC;
- Android Host Card Emulation support on the second phone;
- the ROG Together Emulator APK.

Root is **not** required on either device.

---

## Installation

1. Download the latest APK from the [Releases](../../releases) page.
2. Transfer it to the Android phone that will act as the emulator.
3. Allow installation from unknown sources when Android asks.
4. Install the APK.
5. Enable NFC on both phones.
6. Open **ROG Together Emulator** on the second phone.

---

## Usage

1. Enable NFC on both devices.
2. Open **ROG Together Emulator** on the regular Android phone.
3. Open ROG Together on the ASUS ROG Phone.
4. Start the ROG Together interaction.
5. Hold the phones back-to-back near their NFC antenna locations.
6. Keep them together until the ROG Phone confirms the interaction.

NFC antenna placement differs between phones. If nothing happens immediately, slowly move the phones while keeping their backs close together.

---

## Current behavior

The current proof of concept automatically generates an identity for the emulated device when the ROG Phone starts the NFC interaction.

This is enough to complete the tested ROG Together exchange.

Future versions may include:

- a clearer user interface;
- a visible connection status;
- manual identity generation;
- identity history;
- compatibility information inside the app;
- improved feedback when an NFC exchange succeeds.

---

## Important notes

- This is an early proof of concept.
- Compatibility has not been tested on every ROG Phone model.
- ASUS may change the behavior in future firmware or application updates.
- AniMe Vision or reward behavior may differ depending on the ROG Phone model, region, firmware, or ROG Together version.
- The app should be installed on the second Android phone, not on the ROG Phone being tested.

---

## Troubleshooting

### Nothing happens when the phones are placed together

Check that:

- NFC is enabled on both phones;
- the emulator app is installed and has been opened at least once;
- both phones are unlocked;
- the phones are aligned near their NFC antennas;
- the emulator phone supports Host Card Emulation.

### The phones vibrate, but ROG Together does not complete

Try:

- separating the phones and trying again;
- reopening ROG Together;
- reopening the emulator app;
- disabling and re-enabling NFC;
- changing the alignment of the two phones.

### Checking debug logs

Advanced users can connect the emulator phone through ADB and run:

```bash
adb logcat -s RogHceService
```

A successful interaction should show the NFC service receiving and responding to commands from the ROG Phone.

---

## Privacy

The app does not require an account and does not need internet access for the NFC interaction.

The current proof of concept generates local identification data for the NFC session. It does not intentionally collect, upload, or share personal information.

---

## Disclaimer

This project is an independent interoperability and reverse-engineering experiment.

It is not affiliated with, endorsed by, sponsored by, or associated with ASUS or Republic of Gamers.

ASUS, ROG, ROG Phone, ROG Together, AniMe Vision, and all related names, trademarks, and logos belong to their respective owners.

Use this software at your own risk.

---

## License

This project is licensed under the [MIT License](LICENSE).
