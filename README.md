# PS5 UnRAR Sender

Android app that sends the `unrar_ps5.elf` payload to a jailbroken PS5 on port 9021 (elfldr) and shows send progress.

## Usage
1. Install the APK from GitHub Actions artifacts or releases.
2. Make sure PS5 has elfldr running and listening on port 9021.
3. Enter PS5 IP address.
4. Tap Send. The app sends the bundled ELF and shows progress.

The payload unpacks RAR/7z archives from `/data/unrar` (or USB) into `/data/homebrew/<TitleID>-app`.

## Build
GitHub Actions builds a debug APK on every push to main.

## Credits
Payload from https://github.com/bizkut/unrar-ps5
