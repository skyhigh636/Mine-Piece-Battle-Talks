package dev.minepiece.attackannouncer;

import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.util.Optional;

final class MinePieceTechniqueName {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String VARIABLES_CLASS = "net.mcreator.minepiece.network.MinepieceModVariables";
    private static final String PLAYER_VARIABLES_CLASS =
            "net.mcreator.minepiece.network.MinepieceModVariables$PlayerVariables";

    private static boolean initialized;
    private static Capability<Object> playerVariablesCapability;
    private static Field playerSelectNameField;

    private MinePieceTechniqueName() {
    }

    static Optional<String> getSelectedName(Entity entity) {
        if (!(entity instanceof Player)) {
            return Optional.empty();
        }

        initialize();
        if (playerVariablesCapability == null || playerSelectNameField == null) {
            return Optional.empty();
        }

        LazyOptional<Object> variables = entity.getCapability(playerVariablesCapability, null);
        return variables.resolve().flatMap(MinePieceTechniqueName::readSelectedName);
    }

    private static synchronized void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;

        try {
            ClassLoader classLoader = MinePieceAttackAnnouncer.class.getClassLoader();
            Class<?> variablesClass = Class.forName(VARIABLES_CLASS, false, classLoader);
            Field capabilityField = variablesClass.getField("PLAYER_VARIABLES_CAPABILITY");
            @SuppressWarnings("unchecked")
            Capability<Object> capability = (Capability<Object>) capabilityField.get(null);
            playerVariablesCapability = capability;

            Class<?> playerVariablesClass = Class.forName(PLAYER_VARIABLES_CLASS, false, classLoader);
            playerSelectNameField = playerVariablesClass.getField("PlayerSelectName");
        } catch (ReflectiveOperationException exception) {
            LOGGER.warn("Could not access MinePiece's selected technique name; player announcements will use skill IDs.",
                    exception);
        }
    }

    private static Optional<String> readSelectedName(Object variables) {
        try {
            Object value = playerSelectNameField.get(variables);
            if (value instanceof String name && !name.isBlank()) {
                return Optional.of(name);
            }
        } catch (IllegalAccessException exception) {
            LOGGER.warn("Could not read MinePiece's selected technique name.", exception);
        }
        return Optional.empty();
    }
}
