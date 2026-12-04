# PupCraft patch v3: high chair + milk/berry juice + empty bottle (clothes are now the separate PupClothes mod)

Targets Minecraft 26.3 / NeoForge 26.3.0.1-beta / Java 25 (what your jar was built with).
Not compiled by me; if the GitHub build errors, paste the error to me.

## 1. Build setup fix (likely why your build failed)
- In build.gradle change `JavaLanguageVersion.of(21)` to `JavaLanguageVersion.of(25)`.
- In the workflow use Java 25 and Gradle 9.2.1 (see pupcraft-github-build.zip).

## 2. Copy files
- `java/`      -> `src/main/java/`
- `resources/` -> `src/main/resources/`

## 3. Edits in your existing source
1. LittleContentRegistry.register(...): add `HighChair.init();`
2. ClientRegistry (entity renderers): add
   `event.registerEntityRenderer(HighChair.SEAT.get(), HighChairSeatRenderer::new);`
   next to the POTTY_SEAT line.
3. LittleCreativeTab: add `output.accept(HighChair.ITEM.get());`
4. Seated-pose mixins: where you check `vehicle instanceof PottySeatEntity`, also accept `HighChairSeatEntity`.
5. Paste `resources/lang_additions_en_us.txt` lines into assets/pupcraft/lang/en_us.json.

## 4. Empty baby bottle texture
Files added: items/baby_bottle_empty.json, models/item/baby_bottle_empty.json, textures/item/baby_bottle_empty.png.
In BabyBottle:
- default properties: `.component(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pupcraft","baby_bottle_empty"))`
- wherever the fluid amount is saved on the stack:
  `stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pupcraft", amount > 0 ? "baby_bottle" : "baby_bottle_empty"));`

The milk and berry-juice recipes are data only.
