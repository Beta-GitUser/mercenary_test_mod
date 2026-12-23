package mercenarylol.mercenary_lol_mod;

import net.fabricmc.api.ModInitializer;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ToolMaterials;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mercenary_lol_mod implements ModInitializer {
    public static final String MOD_ID = "mercenary_lol_mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final AxeItem test_item = new AxeItem(ToolMaterials.STONE, 6.0f, -3.1f, new Item.Settings());


	@Override public void onInitialize() {
        LOGGER.info("one man cheezborger apocalypse");
		Registry.register(Registries.ITEM, new Identifier(MOD_ID, "test_item"), test_item);
	}
}