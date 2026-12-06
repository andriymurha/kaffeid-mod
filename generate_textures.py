from pathlib import Path
from PIL import Image

# Шляхи до ресурсів Kaffeid Mod
ASSETS_DIR = Path("src/main/resources/assets/kaffeid")
TEXTURES_DIR = ASSETS_DIR / "textures" / "item"
MODELS_DIR = ASSETS_DIR / "models" / "item"

TEXTURES_DIR.mkdir(parents=True, exist_ok=True)
MODELS_DIR.mkdir(parents=True, exist_ok=True)


def hex_to_rgba(hex_color: str) -> tuple[int, int, int, int]:
    hex_color = hex_color.lstrip("#")
    return (
        int(hex_color[0:2], 16),
        int(hex_color[2:4], 16),
        int(hex_color[4:6], 16),
        255,
    )


def render_item(name: str, palette: dict[str, str], grid: list[str], generate_model: bool = True) -> None:
    height = len(grid)
    rows = [row.split() for row in grid]
    width = len(rows[0])

    assert height == 16 and all(len(r) == 16 for r in rows), f"{name}: сітка має бути рівно 16x16"

    img = Image.new("RGBA", (width, height), (0, 0, 0, 0))
    pixels = img.load()

    for y, row in enumerate(rows):
        for x, symbol in enumerate(row):
            if symbol == ".":
                continue
            if symbol not in palette:
                raise ValueError(f"{name}: невідомий символ '{symbol}' у ({x}, {y})")
            pixels[x, y] = hex_to_rgba(palette[symbol])

    tex_path = TEXTURES_DIR / f"{name}.png"
    img.save(tex_path, "PNG")
    print(f"[OK] Текстура: {tex_path}")

    if generate_model:
        model_path = MODELS_DIR / f"{name}.json"
        model_json = (
            '{\n'
            '  "parent": "minecraft:item/generated",\n'
            '  "textures": {\n'
            f'    "layer0": "kaffeid:item/{name}"\n'
            '  }\n'
            '}\n'
        )
        model_path.write_text(model_json, encoding="utf-8")
        print(f"[OK] Модель:   {model_path}")


# --- ОПИС ПРЕДМЕТІВ ---

POWDER_GRID = [
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . # # . . . . . . .",
    ". . . . . . # H B # . . . . . .",
    ". . . . . # H H B S # . . . . .",
    ". . . . # H B B B S S # . . . .",
    ". . . # H B B H B S S S # . . .",
    ". . # B B B B B B S S S S # . .",
    ". # B B B B B B B B S S S S # .",
    ". # # # # # # # # # # # # # # .",
    ". . . . H . . . . S . . . . . .",
    ". . . . . . . B . . . H . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
    ". . . . . . . . . . . . . . . .",
]

ITEMS = {
    "caffeine_powder": {
        "palette": {
            "#": "#7A756E",
            "S": "#B8B2A8",
            "B": "#E3DDD3",
            "H": "#FAF7F2",
        },
        "grid": POWDER_GRID,
    },
    "taurine_powder": {
        "palette": {
            "#": "#5B6E7A",
            "S": "#9BB3C2",
            "B": "#D4E6F2",
            "H": "#FFFFFF",
        },
        "grid": POWDER_GRID,
    },
    "sweetener_powder": {
        "palette": {
            "#": "#856B72",
            "S": "#C9A7B0",
            "B": "#F2DCE2",
            "H": "#FFF7F9",
        },
        "grid": POWDER_GRID,
    },
    "ground_coffee": {
        "palette": {
            "#": "#241308",
            "S": "#3D210E",
            "B": "#5C3216",
            "H": "#7D4722",
        },
        "grid": POWDER_GRID,
    },
    "empty_can": {
        "palette": {
            "#": "#3D434D",  # контур
            "S": "#6E7785",  # тінь алюмінію
            "B": "#A4B0C2",  # база алюмінію
            "H": "#DCE4F0",  # блік зліва
            "T": "#23272E",  # отвір / язичок зверху
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . # H B B T T S # . . . .",
            ". . . . # H B B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H H B B B S # . . . .",
            ". . . . # H B B B B S # . . . .",
            ". . . . # H B B B B S # . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "green_coffee_bean": {
        "palette": {
            "#": "#3B5236",  # темно-зелений контур
            "C": "#253622",  # глибока борозенка по центру
            "S": "#628258",  # тінь
            "B": "#87AD7A",  # основний колір зеленого зерна
            "H": "#B2D4A5",  # легкий блік
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . # # # # . . . . . .",
            ". . . . . # H B B S # . . . . .",
            ". . . . # H B C B S # . . . . .",
            ". . . # H B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C S S # . . . . .",
            ". . . . # B S C S S # . . . . .",
            ". . . . . # S S S # . . . . . .",
            ". . . . . . # # # # . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "roasted_coffee_bean": {
        "palette": {
            "#": "#241107",  # темний контур обсмажки
            "C": "#140803",  # темна борозенка
            "S": "#4A230E",  # тінь
            "B": "#6E3717",  # основний коричневий
            "H": "#964F24",  # теплий блік після обсмажки
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . # # # # . . . . . .",
            ". . . . . # H B B S # . . . . .",
            ". . . . # H B C B S # . . . . .",
            ". . . # H B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C B S # . . . . .",
            ". . . # B B B C S S # . . . . .",
            ". . . . # B S C S S # . . . . .",
            ". . . . . # S S S # . . . . . .",
            ". . . . . . # # # # . . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "non_stop_original": {
        "palette": {
            "#": "#1A1E26",  # контур банки
            "H": "#E6ECF5",  # срібний блік
            "B": "#AEB6C4",  # основне срібло
            "S": "#6A7382",  # тінь металу
            "N": "#16245C",  # темно-синя діагональ
            "M": "#0B74C4",  # синя діагональ
            "C": "#24BDD6",  # бірюзова діагональ
            "W": "#FFFFFF",  # білий текст NON STOP
            "R": "#E0283B",  # червона плашка ORIGINAL
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . # H B B S S S # . . . .",
            ". . . . # H N B M C S # . . . .",
            ". . . . # N N M C C B # . . . .",
            ". . . . # N W W W C B # . . . .",
            ". . . . # N M C C B S # . . . .",
            ". . . . # M W W W B S # . . . .",
            ". . . . # M C R R R S # . . . .",
            ". . . . # N M C B B S # . . . .",
            ". . . . # N M B B S S # . . . .",
            ". . . . # H N B S S S # . . . .",
            ". . . . # H B B S S S # . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
    "non_stop_boost": {
        "palette": {
            "#": "#1A1824",  # контур банки
            "H": "#E6ECF5",  # срібний блік
            "B": "#AEB6C4",  # основне срібло
            "S": "#6A7382",  # тінь металу
            "D": "#2C1854",  # темно-фіолетова діагональ
            "V": "#593B9E",  # фіолетова діагональ
            "P": "#9E367A",  # пурпурово-рожева діагональ
            "W": "#FFFFFF",  # білий текст NON STOP BOOST
        },
        "grid": [
            ". . . . . . . . . . . . . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . # H B B S S S # . . . .",
            ". . . . # H D B V P S # . . . .",
            ". . . . # D D V P P B # . . . .",
            ". . . . # D W W W P B # . . . .",
            ". . . . # D V P P B S # . . . .",
            ". . . . # V W W W B S # . . . .",
            ". . . . # V P W W B S # . . . .",
            ". . . . # D V P B B S # . . . .",
            ". . . . # D V B B S S # . . . .",
            ". . . . # H D B S S S # . . . .",
            ". . . . # H B B S S S # . . . .",
            ". . . . . # # # # # # . . . . .",
            ". . . . . . . . . . . . . . . .",
            ". . . . . . . . . . . . . . . .",
        ],
    },
}

if __name__ == "__main__":
    for item_name, data in ITEMS.items():
        render_item(item_name, data["palette"], data["grid"])