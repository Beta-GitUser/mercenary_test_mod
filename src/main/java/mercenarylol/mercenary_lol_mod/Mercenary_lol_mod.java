package mercenarylol.mercenary_lol_mod;

import net.fabricmc.api.ModInitializer;
// NOTE: VS Code will yell about missing imports for Item, Registry, etc.
// Use Alt + Enter (or the lightbulb) to let it auto-import net.minecraft.* classes!

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mercenary_lol_mod implements ModInitializer {
    public static final String MOD_ID = "mercenary_lol_mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item test_item = new Item(new Item.Settings());


	@Override public void onInitialize() {
        LOGGER.info("thanks gemini, i guess");
        // TODO 2: Register it into Minecraft's global item table.
		// Needs 3 arguments:
		//   1. The target registry: Registries.ITEM
		//   2. The unique key: new Identifier(MOD_ID, "your_item_id")
		//   3. The item instance you created in TODO 1
		// Hint: Registry.register(..., ..., ...);
		/* FILL IN HERE */
		Registry.register(Registries.ITEM, new Identifier(MOD_ID, "test_item"), test_item);
	}
}