# PS5 UnRAR Sender

Android app that sends the `unrar_ps5.elf` payload to a jailbroken PS5 on port 9021 (elfldr) and shows send progress.

## Usage
1. Download the APK from GitHub Actions artifacts (after a push to main).
2. Make sure elfldr is running on the PS5 and listening on port 9021.
3. Enter the PS5 IP address.
4. Tap "Send unrar_ps5.elf". The app sends the payload and shows progress.

The payload unpacks RAR/7z archives from `/data/unrar` (or USB) into `/data/homebrew/<TitleID>-app`.

## Build
GitHub Actions automatically downloads `unrar_ps5.elf` from the [komesar-1.5.0](https://github.com/lukazugcic-sys/unrar-ps5/releases/tag/komesar-1.5.0) release and builds a debug APK.

## Credits
Payload: https://github.com/lukazugcic-sys/unrar-ps5 (komesar-1.5.0)
