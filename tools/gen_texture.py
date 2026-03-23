#!/usr/bin/env python3
"""
gen_texture.py -- Generate an emerald-tinted apple texture for the Emerald Apple mod.

Usage:
  python3 tools/gen_texture.py <input_apple_png> <output_path>
  python3 tools/gen_texture.py <output_path>   (auto-locate apple.png from Gradle cache)

Strategy:
  Performs an HSV hue-shift on the vanilla apple.png to produce an emerald-tinted
  variant.  For each non-transparent pixel with saturation > 0.2, the hue is set
  to 0.33 (120 degrees, green) while preserving value (brightness) and saturation.
  This mirrors the golden-apple colour-mapping strategy but substitutes emerald
  tones instead of gold.
"""

import colorsys
import os
import sys
import zipfile
import glob


# Target hue for emerald green: 120 degrees = 0.333...
EMERALD_HUE = 1 / 3.0
# Minimum saturation to consider a pixel "coloured" (skip greys/near-whites)
MIN_SATURATION = 0.15


def hue_shift_image(input_path: str, output_path: str) -> None:
    """Open input_path as RGBA, shift all coloured pixels to emerald hue, save."""
    try:
        from PIL import Image
    except ImportError:
        raise ImportError(
            "Pillow is not installed. Run: pip3 install Pillow\n"
            "Or use the fallback: copy the vanilla apple.png directly."
        )

    img = Image.open(input_path).convert("RGBA")
    pixels = img.load()
    width, height = img.size

    for y in range(height):
        for x in range(width):
            r, g, b, a = pixels[x, y]
            if a == 0:
                # Fully transparent -- skip
                continue

            # Normalise to [0, 1]
            rf, gf, bf = r / 255.0, g / 255.0, b / 255.0
            h, s, v = colorsys.rgb_to_hsv(rf, gf, bf)

            if s <= MIN_SATURATION:
                # Near-grey pixel (stem, shadow base) -- keep as-is
                continue

            # Override hue to emerald green
            h = EMERALD_HUE
            nr, ng, nb = colorsys.hsv_to_rgb(h, s, v)

            pixels[x, y] = (
                int(nr * 255),
                int(ng * 255),
                int(nb * 255),
                a,
            )

    os.makedirs(os.path.dirname(os.path.abspath(output_path)), exist_ok=True)
    img.save(output_path, "PNG")
    print(f"Saved emerald-tinted texture to: {output_path}")


def find_apple_png_in_gradle_cache() -> str | None:
    """
    Search the Gradle / Fabric Loom cache for a merged Minecraft JAR and extract
    apple.png from it.  Returns the path to a temporary extracted file, or None.
    """
    gradle_cache = os.path.expanduser("~/.gradle/caches/fabric-loom")
    if not os.path.isdir(gradle_cache):
        return None

    # Loom stores a merged+named JAR; search for it
    pattern = os.path.join(gradle_cache, "**", "minecraft-merged-*.jar")
    jars = glob.glob(pattern, recursive=True)
    if not jars:
        # Try named JARs from minecraftMaven
        pattern = os.path.join(
            os.path.expanduser("~/.gradle"),
            "caches", "fabric-loom", "**", "*.jar",
        )
        jars = glob.glob(pattern, recursive=True)

    apple_asset_path = "assets/minecraft/textures/item/apple.png"

    for jar in jars:
        try:
            with zipfile.ZipFile(jar, "r") as zf:
                if apple_asset_path in zf.namelist():
                    tmp_path = "/tmp/vanilla_apple.png"
                    data = zf.read(apple_asset_path)
                    with open(tmp_path, "wb") as f:
                        f.write(data)
                    print(f"Extracted vanilla apple.png from: {jar}")
                    return tmp_path
        except (zipfile.BadZipFile, OSError):
            continue

    return None


if __name__ == "__main__":
    if len(sys.argv) == 3:
        input_png = sys.argv[1]
        output_png = sys.argv[2]
    elif len(sys.argv) == 2:
        output_png = sys.argv[1]
        print("No input file given -- attempting to locate vanilla apple.png from Gradle cache...")
        input_png = find_apple_png_in_gradle_cache()
        if input_png is None:
            print(
                "ERROR: Could not find vanilla apple.png in Gradle cache.\n"
                "Usage: python3 tools/gen_texture.py <input_apple.png> <output_path>\n"
                "Tip: Run './gradlew build' first so Loom downloads the Minecraft JAR."
            )
            sys.exit(1)
    else:
        print(__doc__)
        sys.exit(1)

    try:
        hue_shift_image(input_png, output_png)
    except ImportError as e:
        print(f"FALLBACK: {e}")
        print(
            "Copying vanilla apple.png as placeholder (mod will render a red apple).\n"
            "Install Pillow and re-run this script to generate the emerald texture."
        )
        import shutil
        shutil.copy2(input_png, output_png)
        print(f"Placeholder texture saved to: {output_png}")
