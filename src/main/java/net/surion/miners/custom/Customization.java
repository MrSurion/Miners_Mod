package net.surion.miners.custom;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.spell_power.api.SpellPower;

public class Customization {


   public static void setBaseAttack(){
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            player.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE)
                    .setBaseValue(0.01);
        });
    }

    private static final ThreadLocal<Boolean> REAPPLYING = ThreadLocal.withInitial(() -> false);


    public static void armorDamage(){
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((LivingEntity entity, DamageSource source, float amount) -> {
            // se siamo in fase di riapplicazione, permetti il danno (evitiamo loop)
            if (REAPPLYING.get()) return true;

            if (entity instanceof PlayerEntity player) {

                float armor = ((float) SpellPower.getSpellPower(MinerSpellSchools.ARMOR, player).nonCriticalValue());
                float maxArmor = Math.min(75, armor);
                float reduction = (100-maxArmor)/100;

                // annulla il danno originale
                // qui la semantica dell'event è: return true -> allow, false -> cancel
                // quindi per cancellare ritorniamo false e poi riapplichiamo un danno ridotto
                REAPPLYING.set(true);
                try {
                    // riapplica danno ridotto (metà)
                    entity.damage(source, amount * reduction);
                } finally {
                    REAPPLYING.set(false);
                }
                return false; // cancella il danno originale (abbiamo già riapplicato)
            }

            return true; // per gli altri entità, lasciare il danno
        });
    }

    public static void register(){

        Customization.armorDamage();
    }
}
