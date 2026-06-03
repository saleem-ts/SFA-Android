import base64
import re
import os

svg_path = r"C:\Users\mrosh\Downloads\download_latest.svg"
out_path = r"app\src\main\res\drawable\ic_download_latest.png"

with open(svg_path, "r", encoding="utf-8") as f:
    data = f.read()

m = re.search(r'base64,([^"]+)', data)
if m:
    b64 = m.group(1)
    with open(out_path, "wb") as out:
        out.write(base64.b64decode(b64))
    print("PNG extracted successfully.")
else:
    print("No base64 found.")
