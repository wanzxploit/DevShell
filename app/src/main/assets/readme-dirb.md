# dirb

DIRB is a web content scanner: it brute-forces directories and files on a web
server by requesting a large list of common names against a base URL.

## Usage

```console
# Basic scan against a target URL
dirb https://target.example.com/

# Use a specific wordlist
dirb https://target.example.com/ /usr/share/dirb/wordlists/big.txt

# Only show found URLs (no "not found" noise)
dirb https://target.example.com/ -S
```

Useful wordlists ship in `/usr/share/dirb/wordlists/` (`common.txt`,
`big.txt`, `small.txt`, extensions lists like `extensions_common.txt`).

## Notes for DevShell (rootless proot)

- DIRB is a plain TCP client — works fine in this rootless environment.
- Only scan systems you own or have written permission to test.
- Kali install: `apt install dirb` (the PASANG button does this).
