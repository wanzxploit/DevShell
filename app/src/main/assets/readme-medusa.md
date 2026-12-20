# Medusa

Medusa is a fast, massively parallel, modular login brute-forcer supporting
many protocols: SSH, FTP, HTTP, SMB, Telnet, VNC, RDP and more.

## Usage

```console
# SSH password check for one user against a wordlist
medusa -h 10.0.0.5 -u root -P /usr/share/wordlists/rockyou.txt -M ssh

# HTTP basic auth on a web host, user list + password list
medusa -h target.example.com -U users.txt -P pass.txt -M http -m AUTH:/admin

# List available modules
medusa -d
```

## Notes for DevShell (rootless proot)

- Network client only — works in this rootless environment.
- Thread limits: on a phone keep `-t` small (4–8) to avoid crashes.
- Only use against systems you own or have written authorization to test.
- Kali install: `apt install medusa` (the PASANG button does this).
