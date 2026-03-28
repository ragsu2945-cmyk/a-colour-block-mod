import json, os
from PIL import Image

base = r"C:\Users\ragsu\Desktop\Desktop Archive\colour-block-mod\src\main\resources\assets\colourblock"

colours = {
    "white":      (255, 255, 255),
    "orange":     (216, 127,  51),
    "magenta":    (178,  76, 216),
    "light_blue": (102, 153, 216),
    "yellow":     (229, 229,  51),
    "lime":       (127, 204,  25),
    "pink":       (242, 127, 165),
    "gray":       ( 76,  76,  76),
    "light_gray": (153, 153, 153),
    "cyan":       ( 76, 127, 153),
    "purple":     (127,  63, 178),
    "blue":       ( 51,  76, 178),
    "brown":      (102,  76,  51),
    "green":      (102, 127,  51),
    "red":        (153,  51,  51),
    "black":      ( 25,  25,  25),
}

# Generate textures
tex_dir = os.path.join(base, "textures", "block")
for name, rgb in colours.items():
    img = Image.new("RGB", (16, 16), rgb)
    img.save(os.path.join(tex_dir, f"colour_block_{name}.png"))
    print(f"Texture: colour_block_{name}.png")

# Generate block models
model_block_dir = os.path.join(base, "models", "block")
for name in colours:
    model = {
        "parent": "minecraft:block/cube_all",
        "textures": { "all": f"colourblock:block/colour_block_{name}" }
    }
    with open(os.path.join(model_block_dir, f"colour_block_{name}.json"), "w") as f:
        json.dump(model, f, indent=2)
    print(f"Block model: colour_block_{name}.json")

# Generate item models
model_item_dir = os.path.join(base, "models", "item")
for name in colours:
    model = { "parent": f"colourblock:block/colour_block_{name}" }
    with open(os.path.join(model_item_dir, f"colour_block_{name}.json"), "w") as f:
        json.dump(model, f, indent=2)

# One default item model pointing to white
default_item = { "parent": "colourblock:block/colour_block_white" }
with open(os.path.join(model_item_dir, "colour_block.json"), "w") as f:
    json.dump(default_item, f, indent=2)

print("All done!")
