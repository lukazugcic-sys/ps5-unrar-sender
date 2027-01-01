# PS5 UnRAR Sender

Android aplikacija koja šalje `unrar_ps5.elf` payload na jailbreakanu PS5 na port 9021 (elfldr) i prikazuje napredak slanja.

## Upotreba
1. Preuzmi APK iz GitHub Actions artefakata (nakon pusha na main).
2. Na PS5 mora biti pokrenut elfldr koji sluša na portu 9021.
3. Unesi IP adresu PS5.
4. Pritisni "Pošalji unrar_ps5.elf". Aplikacija šalje payload i prikazuje napredak.

Payload raspakira RAR/7z arhive iz `/data/unrar` (ili USB) u `/data/homebrew/<TitleID>-app`.

## Build
GitHub Actions automatski preuzima najnoviji `unrar_ps5.elf` iz bizkut/unrar-ps5 i gradi debug APK.

## Credits
Payload: https://github.com/bizkut/unrar-ps5
