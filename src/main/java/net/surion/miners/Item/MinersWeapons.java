package net.surion.miners.Item;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.spell_engine.api.config.AttributeModifier;
import net.spell_engine.api.config.WeaponConfig;
import net.spell_engine.api.item.Equipment;
import net.spell_engine.api.item.weapon.SpellSwordItem;
import net.spell_engine.api.item.weapon.Weapon;
import net.spell_power.api.SpellSchools;
import net.surion.miners.Item.custom.CombattPickaxe;
import net.surion.miners.MinersMod;
import net.surion.miners.custom.MinerSpellSchools;

import java.util.ArrayList;
import java.util.Map;
import java.util.function.Supplier;

public class MinersWeapons {
    public static final ArrayList<Weapon.Entry> entries = new ArrayList<>();

    private static Weapon.Entry entry(String name, Weapon.CustomMaterial material, Weapon.Factory factory, WeaponConfig defaults, Equipment.WeaponType category) {
        var entry = new Weapon.Entry(MinersMod.MOD_ID, name, material, factory, defaults, category);
        entries.add(entry);

        return entry;
    }

    private static Supplier<Ingredient> ingredient(String idString, boolean requirement, Item fallback) {
        var id = Identifier.of(idString);
        if (requirement) {
            return () -> {
                return Ingredient.ofItems(fallback);
            };
        } else {
            return () -> {
                var item = Registries.ITEM.get(id);
                var ingredient = item != null ? item : fallback;
                return Ingredient.ofItems(ingredient);
            };
        }
    }

    // PICKAXE
    private static final float pickaxeAttackDamage = 0F;
    private static final float picaxeAttackSpeed = -2.4F;
    private static Weapon.Entry pickaxe(String name, Weapon.CustomMaterial material) {
        return entry(name, material, CombattPickaxe::new, new WeaponConfig(pickaxeAttackDamage, picaxeAttackSpeed), Equipment.WeaponType.HAMMER);
    }

    public static final Weapon.Entry STONE_PICKAXE = pickaxe("stone_pickaxe",
            Weapon.CustomMaterial.matching(ToolMaterials.STONE, () -> Ingredient.ofItems(Items.STONE)))
            .attribute(AttributeModifier.bonus(MinerSpellSchools.MINING.id, 1))
            .loot(Equipment.LootProperties.of(0));

    public static void register(Map<String, WeaponConfig> configs) {

        Weapon.register(configs, entries, MinersGroup.KEY);


    }

}
