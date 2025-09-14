package net.surion.miners.Item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.surion.miners.MinersMod;

public class MinersGroup {

    public static Identifier ID = Identifier.of(MinersMod.MOD_ID, "generic");
    public static RegistryKey<ItemGroup> KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), ID);
    public static ItemGroup MINERS;

    public static void registerItemGroups(){

        MinersGroup.MINERS = FabricItemGroup.builder()
                .icon(() -> new ItemStack(MinersWeapons.STONE_PICKAXE.item()))
                .displayName(Text.translatable("itemGroup.miners.generic"))
                .entries((displayContext, entries) -> {

                })
                .build();
        Registry.register(Registries.ITEM_GROUP, MinersGroup.KEY, MinersGroup.MINERS);


        MinersMod.LOGGER.info("Registering Mod Groups for " + MinersMod.MOD_ID);
    }

}

