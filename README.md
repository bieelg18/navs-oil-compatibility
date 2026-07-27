# Nav's Oil Compatibility

A lightweight compatibility mod for Minecraft Forge 1.20.1.

## About

By default, the Nav's Motors refinery only accepts its own oil fluid, making it incompatible with oil added by other mods.

This mod replaces that behavior, allowing the refinery to accept any fluid registered under the standard Forge fluid tags:

- `forge:oil`
- `forge:crude_oil`

As a result, oil from supported mods can be processed without modifying the original mod.

---

## Features

- Supports fluids tagged as `forge:oil`
- Supports fluids tagged as `forge:crude_oil`
- Runtime patch using Sponge Mixin
- Does not modify Nav's Motors source code
- Lightweight and server compatible

---

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47+
- Nav's Motors Inc.
- Navaronee Core Library
- GeckoLib

---

## Tested Mods

The following mods have been tested and work correctly:

- ✅ Ad Astra
- ✅ Create: Diesel Generators

---

## Installation

Place this mod together with Nav's Motors and all required dependencies inside your `mods` folder.

---

## Technical Details

Nav's Motors validates refinery input by checking whether the fluid is its own custom oil.

This mod replaces that validation using Sponge Mixin, allowing any fluid belonging to the `forge:oil` or `forge:crude_oil` tags to be accepted instead.

No original mod files are modified.

---

## Why?

Forge provides fluid tags specifically to improve compatibility between mods.

By relying on these standard tags instead of a single fluid instance, the refinery becomes compatible with oil from multiple technology mods without requiring individual integrations.

---

## License

This project is licensed under the MIT License.