package net.surion.miners.custom;

import net.spell_power.api.SpellSchool;
import net.spell_power.api.SpellSchools;
import net.surion.miners.MinersMod;

public class MinerSpellSchools {

    public static final SpellSchool MINING = SpellSchools.register(SpellSchools.createMagic("mining", 0x228B22));
    public static final SpellSchool ARMOR = SpellSchools.register(SpellSchools.createMagic("armor", 0x228B22));


    public static void register(){
        SpellSchools.register(MINING);
        SpellSchools.register(ARMOR);

        MinersMod.LOGGER.info("Registering Spell Schools for " + MinersMod.MOD_ID);
    }

}
