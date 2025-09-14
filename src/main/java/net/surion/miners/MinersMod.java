package net.surion.miners;

import net.fabricmc.api.ModInitializer;


import net.spell_engine.api.config.ConfigFile;
import net.surion.miners.Item.MinersGroup;
import net.surion.miners.Item.MinersWeapons;
import net.surion.miners.config.Default;
import net.surion.miners.custom.Customization;
import net.surion.miners.custom.MinerSpellSchools;
import net.tinyconfig.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MinersMod implements ModInitializer {
	public static final String MOD_ID = "miners";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    public static ConfigManager<ConfigFile.Equipment> equipmentConfig = new ConfigManager<>
            ("equipment", Default.itemConfig)
            .builder()
            .setDirectory(MOD_ID)
            .sanitize(true)
            .build();


	@Override
	public void onInitialize() {
        equipmentConfig.refresh();

        MinersGroup.registerItemGroups();
        Customization.register();

        MinerSpellSchools.register();
        MinersWeapons.register(equipmentConfig.value.weapons);
	}
}