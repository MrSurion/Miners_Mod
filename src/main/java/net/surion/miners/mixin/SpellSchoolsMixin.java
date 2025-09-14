package net.surion.miners.mixin;

import net.spell_power.api.SpellSchools;
import net.surion.miners.custom.MinerSpellSchools;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpellSchools.class)
public class SpellSchoolsMixin {
    @Inject(
            method = "<clinit>",
            at = {@At("TAIL")}
    )
    private static void static_tail_SpellTest(CallbackInfo ci) {
        // registra la scuola *durante* l'inizializzazione statica di SpellSchools
        SpellSchools.register(MinerSpellSchools.MINING);
        SpellSchools.register(MinerSpellSchools.ARMOR);
    }

}
