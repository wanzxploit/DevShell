# ExifTool

ExifTool reads, writes and edits metadata (EXIF, GPS, IPTC, XMP) in images,
videos, PDFs and Office documents. In OSINT work it reveals camera models,
GPS coordinates, author names and editing software hidden in files.

## Usage

```console
# Show all metadata of a photo
exiftool photo.jpg

# Show only GPS coordinates
exiftool -gps:all photo.jpg

# Extract all metadata as a structured dump
exiftool -a -u -g1 photo.jpg

# Strip ALL metadata from a file (write a clean copy)
exiftool -all= clean_copy.jpg -o .
```

## Notes for DevShell (rootless proot)

- Pure Perl CLI — works in this rootless environment.
- GPS data can be sensitive: use it only on your own files or files you are
  authorized to analyze.
- Kali install: `apt install libimage-exiftool-perl` (the PASANG button
  does this).
