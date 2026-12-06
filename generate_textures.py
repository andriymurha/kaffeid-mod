import json
from pathlib import Path
from PIL import Image

ASSETS_DIR = Path("src/main/resources/assets/kaffeid")
DATA_DIR = Path("src/main/resources/data")

ITEM_TEXTURES_DIR = ASSETS_DIR / "textures" / "item"
ITEM_MODELS_DIR = ASSETS_DIR / "models" / "item"
BLOCK_TEXTURES_DIR = ASSETS_DIR / "textures" / "block"
BLOCK_MODELS_DIR = ASSETS_DIR / "models" / "block"
BLOCKSTATES_DIR = ASSETS_DIR / "blockstates"
EFFECT_TEXTURES_DIR = ASSETS_DIR / "textures" / "mob_effect"

RECIPE_DIR = DATA_DIR / "kaffeid" / "recipe"
CREATE_RECIPE_DIR = RECIPE_DIR / "compat" / "create"
COMMON_DRINKS_TAG_DIR = DATA_DIR / "c" / "tags" / "item"

for directory in (
        ITEM_TEXTURES_DIR,
        ITEM_MODELS_DIR,
        BLOCK_TEXTURES_DIR,
        BLOCK_MODELS_DIR,
        BLOCKSTATES_DIR,
        EFFECT_TEXTURES_DIR,
        RECIPE_DIR,
        CREATE_RECIPE_DIR,
        COMMON_DRINKS_TAG_DIR,
):
    directory.mkdir(parents=True, exist_ok=True)


def hex_to_rgba(hex_color: str) -> tuple[int, int, int, int]:
    h = hex_color.lstrip("#")
    return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), 255)


def write_json(path: Path, data: dict) -> None:
    path.write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")
    print(f"[OK] JSON:  {path}")


def save_grid_png(output_path: Path, palette: dict[str, str], grid: list[str]) -> None:
    rows = [r.split() for r in grid]
    height = len(rows)
    assert height > 0 and all(
        len(r) == len(rows[0]) for r in rows
    ), f"{output_path.name}: рядки сітки мають бути однакової ширини"
    width = len(rows[0])

    img = Image.new("RGBA", (width, height), (0, 0, 0, 0))
    px = img.load()
    for y, row in enumerate(rows):
        for x, sym in enumerate(row):
            if sym != ".":
                px[x, y] = hex_to_rgba(palette[sym])

    img.save(output_path, "PNG")
    print(f"[OK] PNG:   {output_path}")


def generate_simple_item(name: str, palette: dict[str, str], grid: list[str]) -> None:
    save_grid_png(ITEM_TEXTURES_DIR / f"{name}.png", palette, grid)
    write_json(
        ITEM_MODELS_DIR / f"{name}.json",
        {
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"kaffeid:item/{name}"},
        },
        )


# --- 1. ЗВИЧАЙНІ ПРЕДМЕТИ ---

POWDER_GRID = [
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . # # . . . . . . .",
    ". . . . . . # H L # . . . . . .",
    ". . . . . # H L B S # . . . . .",
    ". . . . # L L B B S D # . . . .",
    ". . . # L B H B S B S D # . . .",
    ". . # L B B B S S B S D D # . .",
    ". # L B B L B S B S S D D D # .",
    "# L B B B B S S S S D D D D D #",
    "# B B S B S S D D D D S D D D #",
    ". # # D D # # # D D # # D D # .",
    ". . L . # # . . # # . B . S . .",
    ". . . . . . . L . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
]

BEAN_GRID = [
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . # # # # . . . . . .",
    ". . . . # # L L B S # # . . . .",
    ". . . # L H L B C S S D # . . .",
    ". . # L H B B C D B S S D # . .",
    ". . # L B B C D S B B S D # . .",
    ". . # B B B C D S B B S D # . .",
    ". . # B B S C D B B S S D # . .",
    ". . # B B S S C D B S D D # . .",
    ". . # S B S S C D S S D D # . .",
    ". . . # S S S C D S D D # . . .",
    ". . . . # # D D D D # # . . . .",
    ". . . . . . # # # # . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
]

SIMPLE_ITEMS = {
    "caffeine_powder": {
        "palette": {
            "#": "#635D56",
            "D": "#9C948A",
            "S": "#C2B9AE",
            "B": "#E3DBD1",
            "L": "#F5EFE9",
            "H": "#FFFFFF",
        },
        "grid": POWDER_GRID,
    },
    "taurine_powder": {
        "palette": {
            "#": "#4A6170",
            "D": "#7D9BAE",
            "S": "#A8C3D4",
            "B": "#D2E6F2",
            "L": "#EBF5FC",
            "H": "#FFFFFF",
        },
        "grid": POWDER_GRID,
    },
    "sweetener_powder": {
        "palette": {
            "#": "#73545E",
            "D": "#AD8490",
            "S": "#CFA8B3",
            "B": "#EDD1D9",
            "L": "#FAEBEE",
            "H": "#FFFFFF",
        },
        "grid": POWDER_GRID,
    },
    "ground_coffee": {
        "palette": {
            "#": "#1F0F06",
            "D": "#33190B",
            "S": "#4D2712",
            "B": "#69371A",
            "L": "#8A4B26",
            "H": "#AD6336",
        },
        "grid": POWDER_GRID,
    },
    "green_coffee_bean": {
        "palette": {
            "#": "#263822",
            "C": "#1B2918",
            "D": "#3E5938",
            "S": "#577A4F",
            "B": "#79A16E",
            "L": "#9CC48F",
            "H": "#C5E6B8",
        },
        "grid": BEAN_GRID,
    },
    "roasted_coffee_bean": {
        "palette": {
            "#": "#1C0B04",
            "C": "#120602",
            "D": "#361709",
            "S": "#522510",
            "B": "#733719",
            "L": "#994D26",
            "H": "#C26B3C",
        },
        "grid": BEAN_GRID,
    },
    "empty_can": {
        "palette": {
            "#": "#2B3038",
            "T": "#4E5663",
            "R": "#B8C4D4",
            "D": "#5E6775",
            "S": "#828D9E",
            "B": "#A8B5C7",
            "L": "#CFD9E8",
            "H": "#F2F7FF",
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . # R H L B S T # . . . .",
            ". . . # H L B B S S D T # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # H L L B S S D D # . . .",
            ". . . # H L L B S S D D # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # H L B B S S D D # . . .",
            ". . . # L B B S S D D T # . . .",
            ". . . . # R L B S D T # . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "jacobs_3in1": {
        "palette": {
            "#": "#0A2E19",
            "D": "#0F4D2A",
            "G": "#196F3D",
            "Y": "#E5B822",
            "H": "#FFF099",
            "C": "#593116",
            "M": "#C99E67",
        },
        "grid": [
            ". . . . . # # # # # # . . . . .",
            ". . . . . # D G G D # . . . . .",
            ". . . . . # D Y H D # . . . . .",
            ". . . . . # G Y Y G # . . . . .",
            ". . . . . # D G G D # . . . . .",
            ". . . . . # G Y H G # . . . . .",
            ". . . . . # G Y Y G # . . . . .",
            ". . . . . # D G G D # . . . . .",
            ". . . . . # D G G D # . . . . .",
            ". . . . . # D M M D # . . . . .",
            ". . . . . # M M C M # . . . . .",
            ". . . . . # C M C C # . . . . .",
            ". . . . . # C C C C # . . . . .",
            ". . . . . # D G G D # . . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "maccoffee_3in1": {
        "palette": {
            "#": "#6E0D12",
            "R": "#C81D25",
            "L": "#E63946",
            "Y": "#F4A226",
            "H": "#FFE169",
            "W": "#FFFFFF",
            "C": "#4A2511",
            "M": "#C68B59",
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . # # # # # # # # # # . . .",
            ". . . # R L L L L L L R # . . .",
            ". . . # R Y H Y Y H Y R # . . .",
            ". . . # L W W W W W W L # . . .",
            ". . . # L Y H Y Y H Y L # . . .",
            ". . . # R L L L L L L R # . . .",
            ". . . # R Y Y L L Y Y R # . . .",
            ". . . # R M M Y Y M M R # . . .",
            ". . . # M M C M M C M M # . . .",
            ". . . # C C C M M C C C # . . .",
            ". . . # C C C C C C C C # . . .",
            ". . . # R C C C C C C R # . . .",
            ". . . # R L L L L L L R # . . .",
            ". . . # # # # # # # # # # . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "coffee_cup": {
        "palette": {
            "#": "#3B3F46",
            "D": "#8C96A6",
            "B": "#CBD5E1",
            "L": "#F1F5F9",
            "H": "#FFFFFF",
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . # # # # # # # . . . . .",
            ". . . # H L B B B D D # . . . .",
            ". . . # L B D D D D B # # # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # # # . .",
            ". . . # L B B B B B D # . . . .",
            ". . . # L B B B B B D # . . . .",
            ". . . . # B B B B D # . . . . .",
            ". . . . . # # # # # . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "jacobs_coffee": {
        "palette": {
            "#": "#3B3F46",
            "D": "#8C96A6",
            "B": "#CBD5E1",
            "L": "#F1F5F9",
            "H": "#FFFFFF",
            "C": "#6B3E26",
            "F": "#C99E67",
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . L . . L . . . . . . .",
            ". . . . . . L . . L . . . . . .",
            ". . . . # # # # # # # . . . . .",
            ". . . # H L B B B D D # . . . .",
            ". . . # L F C F C F B # # # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # # # . .",
            ". . . # L B B B B B D # . . . .",
            ". . . # L B B B B B D # . . . .",
            ". . . . # B B B B D # . . . . .",
            ". . . . . # # # # # . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "maccoffee_coffee": {
        "palette": {
            "#": "#3B3F46",
            "D": "#8C96A6",
            "B": "#CBD5E1",
            "L": "#F1F5F9",
            "H": "#FFFFFF",
            "C": "#4A2511",
            "F": "#B87A4B",
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . L . . L . . . . . . .",
            ". . . . . . L . . L . . . . . .",
            ". . . . # # # # # # # . . . . .",
            ". . . # H L B B B D D # . . . .",
            ". . . # L C F C F C B # # # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # . # . .",
            ". . . # L B B B B B D # # # . .",
            ". . . # L B B B B B D # . . . .",
            ". . . # L B B B B B D # . . . .",
            ". . . . # B B B B D # . . . . .",
            ". . . . . # # # # # . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
}

# --- 2. 3-ШАРОВА БАЗОВА МОДЕЛЬ БЛЯШАНКИ + МОДЕЛІ ВСІХ СМАКІВ ---

ENERGY_CANS = [
    "non_stop_original",
    "non_stop_boost",
    "non_stop_stalker",
    "non_stop_stalker_red",
    "pit_bull",
    "burn_original",
    "revo_alco",
]

ALL_DRINKS = ENERGY_CANS + [
    "jacobs_coffee",
    "maccoffee_coffee",
]


def generate_layered_energy_cans() -> None:
    metal_pal = {"#": "#1B1E26", "T": "#5C6473", "R": "#B8C4D4", "H": "#F2F7FF", "D": "#7A8494"}
    metal_grid = [
        ". . . . . . . . . . . . . . . .",
        ". . . . . # # # # # # . . . . .",
        ". . . . # H R R R D T # . . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # . . . . . . . . # . . .",
        ". . . # R R R R R D D T # . . .",
        ". . . . # H R R D D T # . . . .",
        ". . . . . # # # # # # . . . . .",
        ". . . . . . . . . . . . . . . .",
    ]

    base_pal = {"H": "#FFFFFF", "L": "#EBEBEB", "B": "#D4D4D4", "S": "#B8B8B8", "D": "#999999"}
    base_grid = [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . H L B B S S D D . . . .",
        ". . . . H L B . . S S D . . . .",
        ". . . . H L . . B S S D . . . .",
        ". . . . H . . . . S S D . . . .",
        ". . . . H L B . . S S D . . . .",
        ". . . . H L . . B S S D . . . .",
        ". . . . L . . . . S S D . . . .",
        ". . . . L B B . . S S D . . . .",
        ". . . . B B S S S S D D . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
    ]

    wave_pal = {"W": "#FFFFFF", "G": "#E0E0E0"}
    wave_grid = [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . W W . . . . . . .",
        ". . . . . . W W . . . . . . . .",
        ". . . . . W W W W . . . . . . .",
        ". . . . . . . W W . . . . . . .",
        ". . . . . . W W . . . . . . . .",
        ". . . . . W W W W G . . . . . .",
        ". . . . . . . W W G . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
    ]

    save_grid_png(ITEM_TEXTURES_DIR / "can_layer0_base.png", base_pal, base_grid)
    save_grid_png(ITEM_TEXTURES_DIR / "can_layer1_wave.png", wave_pal, wave_grid)
    save_grid_png(ITEM_TEXTURES_DIR / "can_layer2_metal.png", metal_pal, metal_grid)

    write_json(
        ITEM_MODELS_DIR / "energy_can.json",
        {
            "parent": "minecraft:item/generated",
            "textures": {
                "layer0": "kaffeid:item/can_layer0_base",
                "layer1": "kaffeid:item/can_layer1_wave",
                "layer2": "kaffeid:item/can_layer2_metal",
            },
        },
        )

    for can_id in ENERGY_CANS:
        write_json(
            ITEM_MODELS_DIR / f"{can_id}.json",
            {
                "parent": "kaffeid:item/energy_can",
            },
            )

    write_json(
        COMMON_DRINKS_TAG_DIR / "drinks.json",
        {
            "replace": False,
            "values": [f"kaffeid:{drink_id}" for drink_id in ALL_DRINKS],
        },
        )


# --- 3. АВТОГЕНЕРАЦІЯ РЕЦЕПТІВ (ВАНІЛЬ + CREATE) ---

BASE_CAN_INGREDIENTS = [
    "kaffeid:empty_can",
    "kaffeid:caffeine_powder",
    "kaffeid:taurine_powder",
    "kaffeid:sweetener_powder",
]

DRINK_RECIPES = {
    "non_stop_original": [],
    "non_stop_boost": [
        "minecraft:sweet_berries",
        "kaffeid:caffeine_powder",
        "kaffeid:taurine_powder",
    ],
    "non_stop_stalker": [
        "minecraft:melon_slice",
        "minecraft:glowstone_dust",
    ],
    "non_stop_stalker_red": [
        "minecraft:redstone",
        "minecraft:glowstone_dust",
    ],
    "pit_bull": [
        "minecraft:apple",
    ],
    "burn_original": [
        "minecraft:blaze_powder",
    ],
    "revo_alco": [
        "minecraft:fermented_spider_eye",
        "minecraft:sweet_berries",
    ],
}


def generate_recipes() -> None:
    write_json(
        RECIPE_DIR / "empty_can.json",
        {
            "type": "minecraft:crafting_shaped",
            "pattern": ["NNN", "I I", "NNN"],
            "key": {
                "N": {"item": "minecraft:iron_nugget"},
                "I": {"item": "minecraft:iron_ingot"},
            },
            "result": {"id": "kaffeid:empty_can", "count": 4},
        },
        )

    write_json(
        RECIPE_DIR / "coffee_cup.json",
        {
            "type": "minecraft:crafting_shaped",
            "pattern": ["C C", " C "],
            "key": {
                "C": {"item": "minecraft:clay_ball"},
            },
            "result": {"id": "kaffeid:coffee_cup", "count": 2},
        },
        )

    write_json(
        RECIPE_DIR / "roasted_coffee_bean.json",
        {
            "type": "minecraft:smelting",
            "ingredient": {"item": "kaffeid:green_coffee_bean"},
            "result": {"id": "kaffeid:roasted_coffee_bean"},
            "experience": 0.2,
            "cookingtime": 200,
        },
        )

    write_json(
        RECIPE_DIR / "ground_coffee.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "kaffeid:roasted_coffee_bean"},
                {"item": "kaffeid:roasted_coffee_bean"},
            ],
            "result": {"id": "kaffeid:ground_coffee", "count": 2},
        },
        )

    write_json(
        RECIPE_DIR / "caffeine_powder.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "kaffeid:ground_coffee"},
                {"item": "minecraft:sugar"},
            ],
            "result": {"id": "kaffeid:caffeine_powder", "count": 2},
        },
        )

    write_json(
        RECIPE_DIR / "taurine_powder.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "minecraft:redstone"},
                {"item": "minecraft:glowstone_dust"},
                {"item": "minecraft:sugar"},
            ],
            "result": {"id": "kaffeid:taurine_powder", "count": 2},
        },
        )

    write_json(
        RECIPE_DIR / "sweetener_powder.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "minecraft:sugar"},
                {"item": "minecraft:honey_bottle"},
            ],
            "result": {"id": "kaffeid:sweetener_powder", "count": 2},
        },
        )

    write_json(
        RECIPE_DIR / "jacobs_3in1.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "kaffeid:ground_coffee"},
                {"item": "minecraft:sugar"},
                {"item": "minecraft:milk_bucket"},
                {"item": "minecraft:paper"},
            ],
            "result": {"id": "kaffeid:jacobs_3in1", "count": 3},
        },
        )

    write_json(
        RECIPE_DIR / "maccoffee_3in1.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [
                {"item": "kaffeid:ground_coffee"},
                {"item": "kaffeid:sweetener_powder"},
                {"item": "minecraft:milk_bucket"},
                {"item": "minecraft:paper"},
            ],
            "result": {"id": "kaffeid:maccoffee_3in1", "count": 3},
        },
        )

    write_json(
        CREATE_RECIPE_DIR / "milling_coffee.json",
        {
            "neoforge:conditions": [{"type": "neoforge:mod_loaded", "modid": "create"}],
            "type": "create:milling",
            "ingredients": [{"item": "kaffeid:roasted_coffee_bean"}],
            "processing_time": 100,
            "results": [
                {"id": "kaffeid:ground_coffee", "count": 2},
                {"id": "kaffeid:ground_coffee", "count": 1, "chance": 0.5},
            ],
        },
        )

    for coffee_id, stick_id in (
            ("jacobs_coffee", "kaffeid:jacobs_3in1"),
            ("maccoffee_coffee", "kaffeid:maccoffee_3in1"),
    ):
        write_json(
            RECIPE_DIR / f"{coffee_id}.json",
            {
                "type": "minecraft:crafting_shapeless",
                "ingredients": [
                    {"item": stick_id},
                    {"item": "kaffeid:coffee_cup"},
                    {"item": "minecraft:water_bucket"},
                ],
                "result": {"id": f"kaffeid:{coffee_id}", "count": 1},
            },
            )

        write_json(
            CREATE_RECIPE_DIR / f"mixing_{coffee_id}.json",
            {
                "neoforge:conditions": [{"type": "neoforge:mod_loaded", "modid": "create"}],
                "type": "create:mixing",
                "heat_requirement": "heated",
                "ingredients": [
                    {"item": stick_id},
                    {"item": "kaffeid:coffee_cup"},
                    {"type": "fluid_stack", "fluid": "minecraft:water", "amount": 250},
                ],
                "results": [{"id": f"kaffeid:{coffee_id}", "count": 1}],
            },
            )

    for drink_id, extras in DRINK_RECIPES.items():
        all_items = BASE_CAN_INGREDIENTS + extras

        vanilla_ingredients = [{"item": item} for item in all_items] + [
            {"item": "minecraft:water_bucket"}
        ]
        write_json(
            RECIPE_DIR / f"{drink_id}.json",
            {
                "type": "minecraft:crafting_shapeless",
                "ingredients": vanilla_ingredients,
                "result": {"id": f"kaffeid:{drink_id}", "count": 1},
            },
            )

        create_ingredients = [{"item": item} for item in all_items] + [
            {"type": "fluid_stack", "fluid": "minecraft:water", "amount": 250}
        ]
        write_json(
            CREATE_RECIPE_DIR / f"mixing_{drink_id}.json",
            {
                "neoforge:conditions": [{"type": "neoforge:mod_loaded", "modid": "create"}],
                "type": "create:mixing",
                "heat_requirement": "heated",
                "ingredients": create_ingredients,
                "results": [{"id": f"kaffeid:{drink_id}", "count": 1}],
            },
            )


# --- 4. ІКОНКИ ЕФЕКТІВ (18x18) ---

EFFECT_ICONS = {
    "vigor": {
        "palette": {
            "#": "#103B33",
            "D": "#1D8A74",
            "B": "#38D9A9",
            "L": "#96F2D7",
            "H": "#FFFFFF",
        },
        "grid": [
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . # # # # . . . . .",
            ". . . . . . . . # L H H L # . . . .",
            ". . . . . . . # L H B B L # . . . .",
            ". . . . . . # L B B B L # . . . . .",
            ". . . . . # L B B L L # . . . . . .",
            ". . . . # L B B L # # # # # . . . .",
            ". . . . # H B B L L L L H L # . . .",
            ". . . . # # # # # # L B B L # . . .",
            ". . . . . . . . . # L B B L # . . .",
            ". . . . . . . . # L B B D # . . . .",
            ". . . . . . . # L B B D # . . . . .",
            ". . . . . . # L B B D # . . . . . .",
            ". . . . . # L B D D # . . . . . . .",
            ". . . . . # D D # # . . . . . . . .",
            ". . . . . # # # . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
        ],
    },
    "intoxication": {
        "palette": {
            "#": "#381227",
            "D": "#7A1F52",
            "B": "#D63384",
            "L": "#F783AC",
            "H": "#FFF0F6",
        },
        "grid": [
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . # # # # . . . . . . .",
            ". . . . . . . # L L L # . . . . . .",
            ". . . . . . . # D D D # . . . . . .",
            ". . . . . . # L B B B L # . . . . .",
            ". . . . . # L B H L B B L # . . . .",
            ". . . . # L B B L L B B B L # . . .",
            ". . . . # B B L D D L B B B # . . .",
            ". . . # L B B B B B B B B B L # . .",
            ". . . # L H B B L B B B B B L # . .",
            ". . . # L B B B L B B H B B L # . .",
            ". . . # L B B B B B B B B B L # . .",
            ". . . # D B B B B B B B B B D # . .",
            ". . . . # D D B B B B B D D # . . .",
            ". . . . . # # D D D D D # # . . . .",
            ". . . . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
        ],
    },
    "cardiac_arrest": {
        "palette": {
            "#": "#2B0609",
            "D": "#78121B",
            "B": "#D92638",
            "L": "#FF6B7B",
            "H": "#FFF5F5",
        },
        "grid": [
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . # # . . . . . . . .",
            ". . . . . . . . # L # . . . . . . .",
            ". . . . . . . . # B # . . . . . . .",
            ". . . . . . . # L B L # . . . . . .",
            ". . . . . . . # L H L # . . . . . .",
            ". # # # # # # # B B B # # # # # # .",
            ". # L B B B B L B H B L B B B B L #",
            ". # # # # # # # L B L # # # # # # .",
            ". . . . . . . # L B L # . . . . . .",
            ". . . . . . . . # B # . . . . . . .",
            ". . . . . . . . # D # . . . . . . .",
            ". . . . . . . . # # . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . . . .",
        ],
    },
}


def generate_effect_icons() -> None:
    for effect_name, data in EFFECT_ICONS.items():
        save_grid_png(
            EFFECT_TEXTURES_DIR / f"{effect_name}.png", data["palette"], data["grid"]
        )


# --- 5. КАВОВИЙ КУЩ (4 СТАДІЇ) ---

BUSH_PALETTE = {
    "#": "#162B14",
    "D": "#23471E",
    "G": "#366E2E",
    "L": "#559E49",
    "T": "#76BF63",
    "B": "#4A2E1B",
    "W": "#6E472B",
    "F": "#F7F9F5",
    "Y": "#E8C547",
    "O": "#E8592C",
    "R": "#C9242B",
    "H": "#FF7A7E",
}

BUSH_STAGES = {
    "coffee_bush_stage0": [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . # # . . # # . . . . .",
        ". . . . # T L # # L G # . . . .",
        ". . . # T L G D D G D G # . . .",
        ". . . . # # D B W D # # . . . .",
        ". . . . . . # B W # . . . . . .",
        ". . . . . . # B W # . . . . . .",
        ". . . . . # B W B W # . . . . .",
        ". . . . . # B B W B # . . . . .",
    ],
    "coffee_bush_stage1": [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . . . # # . . # # . . . . .",
        ". . . . # T L # # L G # . . . .",
        ". . # # L G D G D G D G # # . .",
        ". # T L G D G B W D G D G D # .",
        ". . # G D B W B W B D G D # . .",
        ". . . # # D B W B D # # # . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . # B B W B W B B # . . . .",
    ],
    "coffee_bush_stage2": [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . # # T L # # L G # # . . .",
        ". . # T L G F F D G D G D # . .",
        ". # T L G D F Y F G L G D G # .",
        "# T L G D G D F D G D G F F D #",
        ". # G D G B W D G D G D F Y F #",
        ". # L G D B W B W D G D G F D #",
        ". . # G D B W B W B D G D G # .",
        ". . . # # D B W B D # # # # . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . # B B W B W B B # . . . .",
    ],
    "coffee_bush_stage3": [
        ". . . . . . . . . . . . . . . .",
        ". . . . . . . . . . . . . . . .",
        ". . . # # T L # # L G # # . . .",
        ". . # T L G H R D G D G D # . .",
        ". # T L G D R R O G L G D G # .",
        "# T L G D G D O D G D G H R D #",
        ". # G H R B W D G D G D R R O #",
        ". # L R R B W B W H R G G O D #",
        ". . # G O B W B W R R D G G # .",
        ". . . # # D B W B D # # # # . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . . # B W B # . . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . . # B W B W B # . . . . .",
        ". . . # B B W B W B B # . . . .",
    ],
}


def generate_coffee_bush() -> None:
    for stage_name, grid in BUSH_STAGES.items():
        save_grid_png(BLOCK_TEXTURES_DIR / f"{stage_name}.png", BUSH_PALETTE, grid)
        write_json(
            BLOCK_MODELS_DIR / f"{stage_name}.json",
            {
                "parent": "minecraft:block/cross",
                "render_type": "minecraft:cutout",
                "textures": {"cross": f"kaffeid:block/{stage_name}"},
            },
            )

    write_json(
        BLOCKSTATES_DIR / "coffee_bush.json",
        {
            "variants": {
                "age=0": {"model": "kaffeid:block/coffee_bush_stage0"},
                "age=1": {"model": "kaffeid:block/coffee_bush_stage1"},
                "age=2": {"model": "kaffeid:block/coffee_bush_stage2"},
                "age=3": {"model": "kaffeid:block/coffee_bush_stage3"},
            }
        },
        )


if __name__ == "__main__":
    for item_name, data in SIMPLE_ITEMS.items():
        generate_simple_item(item_name, data["palette"], data["grid"])
    generate_layered_energy_cans()
    generate_recipes()
    generate_effect_icons()
    generate_coffee_bush()