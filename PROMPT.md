Goal: Create a 1.8.9 Ornithe + OneConfig feature inside VanillaHUD (under a "Containers" section) that lets the user set an independent GUI scale for container screens (player inventory, chests, crafting tables, furnaces, enchanting tables, etc.) without changing the vanilla GUI scale used by menus and HUD elements.

Requirements:
1. Inspect the 1.8.9 Feather mappings in the Gradle cache to find the exact class/method names for:
   - The base container screen class (equivalent to vanilla GuiContainer / AbstractContainerScreen)
   - The player inventory screen subclass
   - Scaled resolution / GUI scale calculation and screen rendering / mouse input handling in Minecraft and GameRenderer.
2. Add OneConfig settings:
   - Master enable toggle ("Enable Container Scale").
   - Scale selector or slider (supporting "Vanilla / Default" plus integer scales 1x, 2x, 3x, 4x—and optionally half-steps if clean, though crisp integer scales are the priority).
   - Optional separate toggles for "Player Inventory" vs "Other Containers (Chests, etc.)" so they can be toggled independently if desired.
3. CRITICAL — Do NOT just naively apply a raw OpenGL scale matrix to the container render method, as that breaks slot click hitboxes, hover highlights, dragging, and tooltips.
   - Instead, hook the GUI scale factor / scaled dimensions (via Mixin) specifically when `currentScreen` is a matching container screen, ensuring:
     a) `screen.init(minecraft, scaledWidth, scaledHeight)` receives the overridden scaled dimensions on open and window resize.
     b) `GameRenderer` sets up the orthographic projection using the overridden scale while rendering the container screen (without altering the underlying HUD behind the inventory if possible, or cleanly restoring the vanilla scale right after).
     c) Mouse input coordinate conversion (`handleMouse` / `mouseX` & `mouseY` scaling) uses the exact same overridden scale so clicking, shift-clicking, dragging, and tooltips align pixel-perfectly.
     d) Changing the scale slider in OneConfig takes effect cleanly the next time a container opens (and never leaves the vanilla GUI scale permanently mutated after closing the container).
4. Verify with the 1.8.9 Gradle build.
