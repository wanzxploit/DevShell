# enum4linux

enum4linux is a tool for enumerating information from Windows and Samba
hosts: users, groups, shares, password policy, OS info and more, using SMB
null sessions. (For modern AD environments prefer NetExec, also in this app.)

## Usage

```console
# Full enumeration of a target host
enum4linux -a 10.0.0.5

# Just list user accounts
enum4linux -U 10.0.0.5

# List shares
enum4linux -S 10.0.0.5
```

## Notes for DevShell (rootless proot)

- Uses plain SMB over TCP — works in this rootless environment.
- Some probes need SMB null sessions, which modern targets often disable.
- Only run against systems you own or have written permission to test.
- Kali install: `apt install enum4linux` (the PASANG button does this).
