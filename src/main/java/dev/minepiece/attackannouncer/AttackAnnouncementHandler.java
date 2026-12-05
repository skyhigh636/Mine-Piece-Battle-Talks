package dev.minepiece.attackannouncer;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = MinePieceAttackAnnouncer.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class AttackAnnouncementHandler {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ResourceLocation MINEPIECE_ATTACKING =
            ResourceLocation.fromNamespaceAndPath("minepiece", "attacking");
    private static final ResourceLocation ANNOUNCEMENT_FONT =
            ResourceLocation.fromNamespaceAndPath("minecraft", "uniform");
    private static final Map<LivingEntity, Long> ACTIVE_SKILLS = new WeakHashMap<>();
    private static boolean warnedAboutMissingEffect;

    private AttackAnnouncementHandler() {
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel serverLevel) || !ModList.get().isLoaded("minepiece")) {
            return;
        }

        ResourceLocation entityType = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        if (entityType != null && AttackAnnouncementConfig.isIgnoredEntityType(entityType)) {
            ACTIVE_SKILLS.remove(entity);
            return;
        }

        MobEffect attackingEffect = ForgeRegistries.MOB_EFFECTS.getValue(MINEPIECE_ATTACKING);
        if (attackingEffect == null) {
            if (!warnedAboutMissingEffect) {
                LOGGER.warn("MinePiece is loaded but its {} attack effect is unavailable.",
                        MINEPIECE_ATTACKING);
                warnedAboutMissingEffect = true;
            }
            ACTIVE_SKILLS.remove(entity);
            return;
        }

        double skillValue = entity.getPersistentData().getDouble("skill");
        boolean usingAttack = entity.hasEffect(attackingEffect)
                && Double.isFinite(skillValue)
                && skillValue > 0
                && skillValue != 255
                && skillValue != 458;
        if (!usingAttack) {
            ACTIVE_SKILLS.remove(entity);
            return;
        }

        long skillId = Math.round(skillValue);
        if (AttackAnnouncementConfig.isIgnoredSkillId(skillId)) {
            ACTIVE_SKILLS.remove(entity);
            return;
        }

        Long previousSkill = ACTIVE_SKILLS.put(entity, skillId);
        if (previousSkill != null && previousSkill == skillId) {
            return;
        }

        String attackName = resolveAttackName(entity, skillId);
        String actorName = entity instanceof Player player
                ? player.getGameProfile().getName()
                : entity.getDisplayName().getString();
        serverLevel.getServer().getPlayerList().broadcastSystemMessage(
                Component.literal(actorName + ": " + attackName)
                        .withStyle(style -> style.withFont(ANNOUNCEMENT_FONT).withBold(true)),
                false
        );
    }

    private static String resolveAttackName(LivingEntity entity, long skillId) {
        ResourceLocation entityType = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        if (entityType != null) {
            String mappedName = AttackAnnouncementConfig.getMobAttackName(entityType, skillId);
            if (mappedName != null) {
                return mappedName;
            }
        }

        Optional<String> selectedTechnique = MinePieceTechniqueName.getSelectedName(entity);
        return selectedTechnique.orElseGet(() -> "attack #" + skillId);
    }
}
