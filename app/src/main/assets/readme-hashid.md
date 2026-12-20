# hashID

hashID identifies over 220 hash types (MD5, SHA-1, bcrypt, NTLM, MySQL,
JWT, ...) and maps them to the matching Hashcat / John the Ripper mode so
you know how to crack them offline.

## Usage

```console
# Identify a hash
hashid '5f4dcc3b5aa765d61d8327deb882cf99'

# Show matching hashcat mode numbers too
hashid -m '5f4dcc3b5aa765d61d8327deb882cf99'

# Show john mode labels as well
hashid -j -m '$2y$10$...'
```

## Notes for DevShell (rootless proot)

- Pure Python CLI — works in this rootless environment.
- Identification only: hand the resulting mode to `john` (also in this app)
  for the actual offline cracking.
- Kali install: `apt install hashid` (the PASANG button does this).
