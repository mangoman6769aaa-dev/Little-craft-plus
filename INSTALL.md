# PupCraft patch v2: high chair + onesies/dresses + empty bottle (NeoForge, MC 1.21.11)

Not compiled or run: my sandbox has no Minecraft/NeoForge libraries. Build it on your machine
(`./gradlew build`, jar lands in build/libs/) and send me any errors.

## 1. Copy files
- `java/`      -> `src/main/java/`
- `resources/` -> `src/main/resources/`   (includes generated textures, models, equipment, recipes)

## 2. Edits in your existing source
1. LittleContentRegistry.register(...): add
   `HighChair.init();`  and  `ClothingItems.init();`
2. ClientRegistry (entity renderers): add
   `event.registerEntityRenderer(HighChair.SEAT.get(), HighChairSeatRenderer::new);`
3. LittleCreativeTab: add
   `output.accept(HighChair.ITEM.get());`
   `for (var i : ClothingItems.ALL) output.accept(i.get());`
4. Seated-pose mixins: where you check `vehicle instanceof PottySeatEntity`, also accept `HighChairSeatEntity`.
5. Paste `resources/lang_additions_en_us.txt` lines into assets/pupcraft/lang/en_us.json.

## 3. Empty baby bottle texture
Files added: items/baby_bottle_empty.json, models/item/baby_bottle_empty.json, textures/item/baby_bottle_empty.png.
Switch the model with the item_model component (no custom model property needed). In BabyBottle:
- default properties: `.component(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pupcraft","baby_bottle_empty"))`
- wherever the fluid amount is written to the stack: 
  `stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pupcraft", amount > 0 ? "baby_bottle" : "baby_bottle_empty"));`

## 4. Clothing notes
- 19 items: 11 onesies (white, pink, blue, yellow, mint, lavender, creeper, starry, striped, polka, cow) and 8 dresses
  (white, pink, blue, yellow, lavender, mint, gingham, polka). Craft a white one from fabric, then dye/combine
  (e.g. mint onesie + gunpowder = creeper onesie). See data/pupcraft/recipe.
- They render as 3D armor shells on the body and sleeves (vanilla equipment system), so they work with skins/slim arms.
- NOT done yet: the diaper lump and a flared skirt. Both need a custom model/layer in Java:
  * Lump: in your DiaperLayer, when `ClothingItems.isClothing(player.getItemBySlot(EquipmentSlot.CHEST))`,
    render the diaper model slightly enlarged (about 1.1x) so it sits outside the onesie shell instead of inside it.
  * Skirt: a ThighHighsModel-style model with a skirt box, drawn by a layer like ThighHighsLayer.
  I can write both properly if you upload DiaperLayer, DiaperModel, ThighHighsLayer and ThighHighsModel source.
- Your diaper "can not equip over armor" check may treat clothes as armor; tell me if it does.
