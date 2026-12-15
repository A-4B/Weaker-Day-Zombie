<!-- IGNORE THIS, CONTEXT.MD TEMPLATE BY @SyanicXD (YouTube) -->

## 🔧 Mod Info

- **Mod Name:** `Weaker Day Zombie`
- **Mod ID:** `weaker-day-zombie`
- **Author:** `hindustani_gamer_fardin`
- **Package Name:** `com.hindustani_gaamer_fardin.weaker_day_zombie`
- **Minecraft Version:** `1.21.7`
- **Fabric Loader Version:** `0.20.1`
- **Mappings:** Mojang official, via `loom.officialMojangMappings()`
- **Fabric API Version:** `0.129.0+1.21.7`
- **Java Version (JDK):** `21`
- **Mod Type:** `client` $ `server`

---

## 🧠 Mod Functionality

  This mod makes the zombies weak during the day: they no longer die from the sun (they will not burn during the day) but instead become slightly slow and weak. It also replaces roughly 1-2% of the zombies that spawn naturally during the night with a tougher "Dusk Zombie" variant.

---

## 📦 Output Instructions

The AI must:

- ✅ List all **Java source files**  
  - Show full relative paths (e.g., `src/main/java/com/...`)  
  - Give a one-line description of each file's purpose

- ✅ Write **full, working Java code** for every file  
  - No placeholders, stubs, or missing logic  
  - Fully import-ready and compilable

- ✅ Provide a valid, working `fabric.mod.json`

- ✅ Register all components correctly:
  - Items, blocks, screens, overlays, particles, keybinds, etc.  
  - Client or server init logic as appropriate

- ✅ Include all required **import statements** and **annotations**

---

## 🎨 Assets (If Applicable)

If assets are needed, AI must:

- 📂 **List all required assets**, including:
  - Textures (`.png`)
  - Lang files (`lang/en_us.json`)
  - Models and blockstates (`.json`)
  - Sounds or GUI elements

- 📄 **Provide full content** and **exact paths** for each file:
  - Example: `src/main/.../exampleMixin.java`
  - Example: `src/main/resources/assets/[modid]/textures/item/example_item.png`
  - Example: `src/main/resources/assets/[modid]/lang/en_us.json`

---

## 📘 Documentation Output

Also generate a brief documentation file and save it as:

> 📁 `docs/OUTPUT.md`

This file must:

- ✅ Explain what the mod does  
- ✅ Summarize all the components (classes, assets, events)  
- ✅ Describe where everything is registered and how it works  
- ✅ Be written for the user to understand how the mod is structured  
- ✅ Use Markdown formatting (headings, bullets, code blocks)

---

## ⚙️ Optional Features

If applicable, include:

- Mixin setup  
- Config file support (Cloth Config or JSON)  
- Command registration  
- Client/server networking  
- Runtime environment checks  
- Shader or render layer support

---

## ❌ Rules

- ❌ Do not skip any code  
- ❌ Do not use vague notes like “implement this later”  
- ❌ Do not generate placeholder files or comments  
- ✅ Output must be **complete and build-ready** from the start