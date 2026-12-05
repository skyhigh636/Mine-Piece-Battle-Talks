package dev.minepiece.attackannouncer;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MinePieceAttackAnnouncer.MOD_ID)
public final class MinePieceAttackAnnouncer {
    public static final String MOD_ID = "minepiece_attack_announcer";

    public MinePieceAttackAnnouncer(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, AttackAnnouncementConfig.SPEC);
    }
}
