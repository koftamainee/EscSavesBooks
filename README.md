# Esc Saves Books

A tiny client-side Fabric mod that makes **Esc** save your Book and Quill instead of throwing away your edits.

## Behavior

- **Esc while editing a Book and Quill** → saves the book (exactly like clicking **Done**) and closes the editor.
- **Esc on the signing screen** → goes back to the editor instead of discarding the book. Press **Esc** again there to save and close without signing.
- **Enter** on the signing screen still finalizes/signs the book as usual.

The mod is client-side only. The server does not need it, and it does not change any items, blocks, or recipes.

## Requirements

- Minecraft **26.4.1**
- Fabric Loader **0.20.1+**
- Java **25+**

## Build

```bash
./gradlew build
```

The finished mod jar is written to `build/libs/escsaves-1.0.0.jar`.

## Install

1. Install Fabric Loader for Minecraft 26.4.1.
2. Put `escsaves-1.0.0.jar` into your `.minecraft/mods` folder.
3. Launch the game with the Fabric profile.

No Fabric API is required.

## How it works

`BookEditScreenMixin` runs before the book editor handles a key press. If the key is Esc, it calls the editor's own `saveChanges()` method (the same method the **Done** button uses) before vanilla closes the screen. `BookSignScreenMixin` sends Esc on the signing screen back to the editor so edits cannot be lost there either.
