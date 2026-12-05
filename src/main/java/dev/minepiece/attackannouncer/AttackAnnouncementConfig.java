package dev.minepiece.attackannouncer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = MinePieceAttackAnnouncer.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class AttackAnnouncementConfig {

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> MOB_ATTACK_NAMES
            = BUILDER.comment(
                    "Mob attack name mappings in the form entity_id|skill_id=Attack Name.",
                    "Example: minepiece:shanks|123=Divine Departure."
            )
                    .defineListAllowEmpty("mobAttackNames", List.of(
                            "minepiece:shanks|260=Kamusari!",
                            "minepiece:shanks_four_emperors|260=Kamusari!",
                            "minepiece:shanks_knightsof_god|260=Kamusari!",
                            "minepiece:charlotte_linlin|376=MARMA RAID",
                            "minepiece:charlotte_linlin_wano_country|376=MARMA RAID",
                            "minepiece:shanks_four_emperors|256=Griffon Thrust!",
                            "minepiece:shanks_knightsof_god|256=Griffon Thrust!",
                            "minepiece:shanks|256=Griffon Thrust!",
                            "minepiece:shanks|257=Red Haired Dash!",
                            "minepiece:shanks_four_emperors|257=Red Haired Dash!",
                            "minepiece:shanks_knightsof_god|257=Red Haired Dash!",
                            "minepiece:monkey_d_garp|1465=Galaxy Impact!!",
                            "minepiece:monkey_d_garp_2|1465=Galaxy Impact!!",
                            "minepiece:kaidou|361=Conqueror of Three Worlds. RAGNARAKU!",
                            "minepiece:monkey_d_garp|1459=Infinitum Explosion!",
                            "minepiece:monkey_d_garp_2|1459=Infinitum Explosion!",
                            "minepiece:kaidou|26=BORO BREATH!",
                            "minepiece:kaidou|360=RAIMEI HAKKE!",
                            "minepiece:monkey_d_garp|1464=Galaxy Divide!!",
                            "minepiece:monkey_d_garp_2|1464=Galaxy Divide!!",
                            "minepiece:monkey_d_garp|1660=Hero's Fist!!",
                            "minepiece:monkey_d_garp_2|1660=Hero's Fist!",
                            "minepiece:kuzan|24=Ice Ball",
                            "minepiece:kuzan|25=ICE AGE!",
                            "minepiece:gol_d_roger|1660=CONQUEROR'S STRIKE!",
                            "minepiece:gol_d_roger|1665=KAMUSARI!",
                            "minepiece:edward_newgate_heyday|28=Seaquake!",
                            "minepiece:edward_newgate_heyday|27=Heaven and Earth!",
                            "minepiece:edward_newgate|28=Seaquake!",
                            "minepiece:edward_newgate|27=Heaven and Earth!",
                            "minepiece:edward_newgate|1660=CONQUEROR'S STRIKE!",
                            "minepiece:edward_newgate_heyday|1660=CONQUEROR'S STRIKE!",
                            "minepiece:monkey_d_garp|1458=Blue Hole!",
                            "minepiece:monkey_d_garp_2|1458=Blue Hole",
                            "minepiece:aokiji|25=ICE AGE",
                            "minepiece:aokiji|24=Ice Ball",
                            "minepiece:marshall_d_teach_four_emperors|21=Kurozu",
                            "minepiece:marshall_d_teach_four_emperors|25=Chalk hakua",
                            "minepiece:marshall_d_teach_four_emperors|28=SEAQUAKE!",
                            "minepiece:marshall_d_teach_four_emperors|27=HEAVEN AND EARTH!",
                            "minepiece:marshall_d_teach_four_emperors|22=Black Hole!",
                            "minepiece:fujitora|25=Raging TIGER!!",
                            "minepiece:ryokugyu|21=Root Swarm",
                            "minepiece:charlotte_linlin|25=Fulgora",
                            "minepiece:charlotte_linlin_wano_country|25=Fulgora",
                            "minepiece:ryokugyu|24=Root Slam",
                            "minepiece:charlotte_linlin|27=Ikkoku Sovereignity!",
                            "minepiece:charlotte_linlin_wano_country|27=Ikkoku Sovereignity!",
                            "minepiece:sengoku|24=Strongest Overhead!",
                            "minepiece:sengoku|22=Buddhist Tackle!",
                            "minepiece:akainu|24=Volcanic Explosion!",
                            "minepiece:zoro_1|156=Tiger Draw!",
                            "minepiece:zoro_1|155=Oni Giri!",
                            "minepiece:zoro_1|165=Sanzen SEKAI!!",
                            "minepiece:zoro_1|159=Bird Dance",
                            "minepiece:zoro_east_blue|156=Tiger Draw!",
                            "minepiece:zoro_east_blue|155=Oni Giri!",
                            "minepiece:zoro_east_blue|165=Sanzen SEKAI!!",
                            "minepiece:zoro_east_blue|159=Bird Dance",
                            "minepiece:zoro_2_years_later|156=Tiger Draw!",
                            "minepiece:zoro_2_years_later|155=Oni Giri!",
                            "minepiece:zoro_2_years_later|165=Sanzen SEKAI!!",
                            "minepiece:zoro_2_years_later|159=Bird Dance",
                            "minepiece:zoro_onigashima|156=Tiger Draw!",
                            "minepiece:zoro_onigashima|155=Oni Giri!",
                            "minepiece:zoro_onigashima|165=Sanzen SEKAI!!",
                            "minepiece:zoro_onigashima|159=Bird Dance",
                            "minepiece:zoro_onigashima|168=Demon Aura. Nine-Sword Style Asura: Blades Drawn Dead Man's Game!!",
                            "minepiece:fujitora|22=Gravito!",
                            "minepiece:sanji_onigashima|1857=Round Table Party Kick!",
                            "minepiece:sanji_onigashima|655=Poitrine!",
                            "minepiece:sanji_onigashima|1856=Mouton Shot!",
                            "minepiece:sanji_onigashima|1855=Anti-Manner Kick Course!",
                            "minepiece:sanji_2_years_later|1860=Concasse!",
                            "minepiece:sanji_2_years_later|655=Poitrine!",
                            "minepiece:sanji_2_years_later|18656=Mouton Shot!",
                            "minepiece:sanji_2_years_later|1855=Anti-Manner Kick Course!",
                            "minepiece:sanji_east_blue|1860=Concasse!",
                            "minepiece:sanji_east_blue|655=Poitrine!",
                            "minepiece:sanji_east_blue|18656=Mouton Shot!",
                            "minepiece:sanji_east_blue|1855=Anti-Manner Kick Course!",
                            "minepiece:sanji_1|1860=Concasse!",
                            "minepiece:sanji_1|655=Poitrine!",
                            "minepiece:sanji_1|18656=Mouton Shot!",
                            "minepiece:sanji_1|1855=Anti-Manner Kick Course!",
                            "minepiece:luffy_1|21=Gomu Gomu Pistol!",
                            "minepiece:luffy_1|24=Gomu Gomu Gattling!",
                            "minepiece:luffy_1|22=Rocket!",
                            "minepiece:luffy_2_years_later|21=Gomu Gomu Pistol!",
                            "minepiece:luffy_2_years_later|24=Gomu Gomu Gattling!",
                            "minepiece:luffy_2_years_later|22=Rocket!",
                            "minepiece:luffy_east_blue|21=Gomu Gomu Pistol!",
                            "minepiece:luffy_east_blue|24=Gomu Gomu Gattling!",
                            "minepiece:luffy_east_blue|22=Rocket!",
                            "minepiece:luffy_onigashima|21=Gomu Gomu Pistol!",
                            "minepiece:luffy_onigashima|24=Gomu Gomu Gattling!",
                            "minepiece:luffy_onigashima|22=Rocket!",
                            "minepiece:smoker|23=White Tornado!",
                            "minepiece:smoker|21=Smoke Fist!",
                            "minepiece:smoker|30=White Out!",
                            "minepiece:smoker_2_years|23=White Tornado!",
                            "minepiece:smoker_2_years|21=Smoke Fist!",
                            "minepiece:smoker_2_years|30=White Out!",
                            "minepiece:hack|757=700 Brick Roundhouse Kick!",
                            "minepiece:hack|756=Arabesque Fist!",
                            "minepiece:mihawk|558=Dark Slash.",
                            "minepiece:mihawk|557=Slash Barrage",
                            "minepiece:mihawk|556=Dark Flash",
                            "minepiece:mihawk_cross_guild|558=Dark Slash.",
                            "minepiece:mihawk_cross_guild|557=Slash Barrage",
                            "minepiece:mihawk_cross_guild|556=Dark Flash",
                            "minepiece:vergo|664=Demon Bamboo.",
                            "minepiece:vergo|658=Demon Blitz",
                            "minepiece:kuro|658=Cat Dash",
                            "minepiece:kuro|666=The Cat's Out of The Bag...",
                            "minepiece:cabaji|1357=Fire Trick",
                            "minepiece:cabaji|665=Unicycle Trick",
                            "minepiece:franky|1358=Coup de Vent",
                            "minepiece:franky|1357=Fresh Fire",
                            "minepiece:franky_2_years_later|1358=Coup de Vent",
                            "minepiece:franky_2_years_later|1357=Fresh Fire",
                            "minepiece:franky_2_years_later|652=Radical BOXING!",
                            "minepiece:jinbe|757=700 Brick Roundhouse Kick!",
                            "minepiece:jinbe|756=Arabesque Fist!",
                            "minepiece:jinbe|765=Demon Brick Fist!",
                            "minepiece:jinbe|758=500 Brick Chop",
                            "minepiece:monkey_d_garp|657=Slam!",
                            "minepiece:monkey_d_garp_2|657=Slam!"
                    ), value -> value instanceof String);
    // Include MinePiece living-category entities that do not have a configured attack name.
    private static final List<String> DEFAULT_IGNORED_ENTITY_TYPES = List.of(
            "minepiece:projectile_slash",
            "minepiece:projectile_sweep",
            "minepiece:entity_impact",
            "minepiece:tiger",
            "minepiece:entity_impact_wave",
            "minepiece:rubble",
            "minepiece:entity_energy",
            "minepiece:entity_dragon_head",
            "minepiece:fist",
            "minepiece:tornado",
            "minepiece:entity_gryphon",
            "minepiece:entity_partisan",
            "minepiece:tree_root",
            "minepiece:meteor",
            "minepiece:entity_prometheus",
            "minepiece:entity_zeus",
            "minepiece:entity_dai_funka",
            "minepiece:entity_dog_head",
            "minepiece:entity_dark_ball",
            "minepiece:entity_fire_ball",
            "minepiece:entity_flame_ball",
            "minepiece:entity_gomu_arm",
            "minepiece:entity_arrow",
            "minepiece:entity_doppelman",
            "minepiece:pad",
            "minepiece:arlong",
            "minepiece:ace_1",
            "minepiece:akainu_fleet_admira",
            "minepiece:alvida",
            "minepiece:alvida_2",
            "minepiece:ashura",
            "minepiece:ashura_doji",
            "minepiece:atmos",
            "minepiece:bandit",
            "minepiece:bananawani",
            "minepiece:bellamy_grand_line",
            "minepiece:bellamy_new_world",
            "minepiece:benn_beckman",
            "minepiece:benn_beckman_2",
            "minepiece:bepo",
            "minepiece:biscuit_warrrior",
            "minepiece:blenheim",
            "minepiece:bluegrass",
            "minepiece:blueno_cp_9",
            "minepiece:boa_hancock",
            "minepiece:bon_clay",
            "minepiece:bonk_punch",
            "minepiece:bonk_punch_2",
            "minepiece:bramenko",
            "minepiece:brogy",
            "minepiece:brook",
            "minepiece:buchi",
            "minepiece:buggy",
            "minepiece:building_snake",
            "minepiece:building_snake_2",
            "minepiece:charlos",
            "minepiece:charlotte_cracker",
            "minepiece:charlotte_katakuri",
            "minepiece:charlotte_perospero",
            "minepiece:charlotte_snack",
            "minepiece:chinjao",
            "minepiece:chouchou",
            "minepiece:chu",
            "minepiece:coby",
            "minepiece:coby_2",
            "minepiece:corps_marine",
            "minepiece:corps_pirates",
            "minepiece:crocodile",
            "minepiece:crocodile_cross_guild",
            "minepiece:curiel",
            "minepiece:denjiro",
            "minepiece:doberman",
            "minepiece:doll",
            "minepiece:dorry",
            "minepiece:dr_indigo",
            "minepiece:elizabello_ii",
            "minepiece:enel",
            "minepiece:entity_abyss",
            "minepiece:entity_armament_haki",
            "minepiece:entity_ball",
            "minepiece:entity_bird",
            "minepiece:entity_crack",
            "minepiece:entity_dyna_stones",
            "minepiece:entity_dynamite",
            "minepiece:entity_haoshoku_haki",
            "minepiece:entity_haoshoku_haki_2",
            "minepiece:entity_ice_ball",
            "minepiece:entity_mini_hollow",
            "minepiece:entity_muso_donatsu",
            "minepiece:entity_negative_hollow",
            "minepiece:entity_note",
            "minepiece:entity_slash",
            "minepiece:entity_strike",
            "minepiece:entity_sweep",
            "minepiece:entity_tot_musica_arm",
            "minepiece:entity_wolf_projectile",
            "minepiece:ethanbaron_v_nusjuro",
            "minepiece:fighting_fish",
            "minepiece:fossa",
            "minepiece:foxy",
            "minepiece:fullbody",
            "minepiece:girl_icecream",
            "minepiece:gab",
            "minepiece:gab_2",
            "minepiece:gecko_moria",
            "minepiece:gin",
            "minepiece:gunko",
            "minepiece:haruta",
            "minepiece:hatchan",
            "minepiece:helmeppo",
            "minepiece:helmeppo_2",
            "minepiece:higuma",
            "minepiece:hiking_bear",
            "minepiece:hody_jones",
            "minepiece:hongo",
            "minepiece:hongo_2",
            "minepiece:imu",
            "minepiece:inuarashi",
            "minepiece:island_whale",
            "minepiece:izo",
            "minepiece:jabra_cp_9",
            "minepiece:jack",
            "minepiece:jango",
            "minepiece:jango_marine",
            "minepiece:jesus_burgess",
            "minepiece:jesus_burgess_2",
            "minepiece:jonny",
            "minepiece:jozu",
            "minepiece:kaku_cp_0",
            "minepiece:kaku_cp_9",
            "minepiece:kalgara",
            "minepiece:kalifa_cp_9",
            "minepiece:kawamatsu",
            "minepiece:kikunojo",
            "minepiece:killer",
            "minepiece:killer_whale",
            "minepiece:kinemon",
            "minepiece:king",
            "minepiece:kingdew",
            "minepiece:kizaru",
            "minepiece:koala",
            "minepiece:komachiyo",
            "minepiece:kouzuki_oden",
            "minepiece:krieg",
            "minepiece:kuma",
            "minepiece:kumacy",
            "minepiece:kungfu_jugon",
            "minepiece:kuroobi",
            "minepiece:kyros",
            "minepiece:lilith",
            "minepiece:lime_juice",
            "minepiece:lime_juice_2",
            "minepiece:lucci_cp_0",
            "minepiece:lucci_cp_9",
            "minepiece:lucky_roux",
            "minepiece:lucky_roux_2",
            "minepiece:luffy_wano_country",
            "minepiece:marco",
            "minepiece:marine",
            "minepiece:marshall_d_teach",
            "minepiece:momonga",
            "minepiece:monster_1",
            "minepiece:monster_2",
            "minepiece:mont_blanc_noland",
            "minepiece:morgan",
            "minepiece:mr_1",
            "minepiece:mr_13",
            "minepiece:mr_5",
            "minepiece:mr_9",
            "minepiece:ms_goldenweek",
            "minepiece:ms_valentine",
            "minepiece:namur",
            "minepiece:nekomamushi",
            "minepiece:nero",
            "minepiece:note_warrior_1",
            "minepiece:note_warrior_2",
            "minepiece:oars",
            "minepiece:pacifista",
            "minepiece:page_one",
            "minepiece:penguin",
            "minepiece:perona",
            "minepiece:pirate",
            "minepiece:queen",
            "minepiece:rakuyo",
            "minepiece:red_king",
            "minepiece:richie",
            "minepiece:rock_fragment",
            "minepiece:rockstar",
            "minepiece:ryuma",
            "minepiece:ryuma_human",
            "minepiece:s_bear",
            "minepiece:s_hawk",
            "minepiece:s_shark",
            "minepiece:s_snake",
            "minepiece:sabo",
            "minepiece:sabo_flame_emperor",
            "minepiece:scopper_gaban",
            "minepiece:scopper_gaban_old",
            "minepiece:scratchmen_apoo",
            "minepiece:sentomaru",
            "minepiece:sham",
            "minepiece:shamrock",
            "minepiece:shiryu",
            "minepiece:shiryu_2",
            "minepiece:silvers_rayleigh",
            "minepiece:silvers_rayleigh_old",
            "minepiece:speed_jil",
            "minepiece:stainless",
            "minepiece:stussy",
            "minepiece:super_penguin",
            "minepiece:suzume",
            "minepiece:tashigi",
            "minepiece:tashigi_2_years",
            "minepiece:thatch",
            "minepiece:tot_musica",
            "minepiece:tot_musica_energy",
            "minepiece:trafalgar_d_water_law_grand_line",
            "minepiece:trafalgar_d_water_law_seven_warlordsofthe_sea",
            "minepiece:trafalgar_d_water_law_wano_country",
            "minepiece:ulti",
            "minepiece:urouge_san",
            "minepiece:uta",
            "minepiece:van_augur",
            "minepiece:van_augur_2",
            "minepiece:vasco_shot",
            "minepiece:vista",
            "minepiece:waporu",
            "minepiece:whos_who",
            "minepiece:x_drake",
            "minepiece:yamakaji",
            "minepiece:yamato",
            "minepiece:yasopp",
            "minepiece:yasopp_2",
            "minepiece:yosaku",
            "minepiece:zephyr"
    );
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> IGNORED_ENTITY_TYPES
            = BUILDER.comment(
                    "Entity types that should never announce attacks.",
                    "Projectile entities are ignored by default."
            )
                    .defineList("ignoredEntityTypes", DEFAULT_IGNORED_ENTITY_TYPES,
                            value -> value instanceof String);
    private static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> IGNORED_SKILL_IDS
            = BUILDER.comment(
                    "MinePiece skill IDs that should never announce attacks.",
                    "Several MinePiece skill IDs are ignored by default."
            )
                    .defineList("ignoredSkillIds", List.of(100, 101, 3168, 51, 651, 559, 269),
                            value -> value instanceof Integer && (Integer) value > 0);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
    private static volatile Map<String, String> mobAttackNames = Map.of();
    private static volatile Set<ResourceLocation> ignoredEntityTypes = parseEntityTypes(DEFAULT_IGNORED_ENTITY_TYPES);
    private static volatile Set<Long> ignoredSkillIds = Set.of(100L, 101L, 3168L, 51L, 651L, 559L, 269L);

    private AttackAnnouncementConfig() {
    }

    @SubscribeEvent
    public static void onConfigLoad(ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) {
            return;
        }

        Map<String, String> parsedNames = new HashMap<>();
        Set<ResourceLocation> parsedIgnoredTypes = new HashSet<>();
        Set<Long> parsedIgnoredSkillIds = new HashSet<>();
        for (String entry : MOB_ATTACK_NAMES.get()) {
            int equalsIndex = entry.indexOf('=');
            int skillSeparator = equalsIndex < 0 ? -1 : entry.lastIndexOf('|', equalsIndex);
            if (skillSeparator <= 0 || equalsIndex <= skillSeparator + 1 || equalsIndex == entry.length() - 1) {
                LOGGER.warn("Ignoring malformed MinePiece attack-name mapping: {}", entry);
                continue;
            }

            ResourceLocation entityType = ResourceLocation.tryParse(entry.substring(0, skillSeparator).trim());
            String skillIdText = entry.substring(skillSeparator + 1, equalsIndex).trim();
            String attackName = entry.substring(equalsIndex + 1).trim();
            if (entityType == null || attackName.isEmpty()) {
                LOGGER.warn("Ignoring malformed MinePiece attack-name mapping: {}", entry);
                continue;
            }

            try {
                long skillId = Long.parseLong(skillIdText);
                if (skillId <= 0) {
                    LOGGER.warn("Ignoring MinePiece attack-name mapping with non-positive skill ID: {}", entry);
                    continue;
                }

                String key = key(entityType, skillId);
                if (parsedNames.putIfAbsent(key, attackName) != null) {
                    LOGGER.warn("Ignoring duplicate MinePiece attack-name mapping: {}", entry);
                }
            } catch (NumberFormatException exception) {
                LOGGER.warn("Ignoring MinePiece attack-name mapping with invalid skill ID: {}", entry);
            }
        }

        for (String entry : IGNORED_ENTITY_TYPES.get()) {
            ResourceLocation entityType = ResourceLocation.tryParse(entry.trim());
            if (entityType == null) {
                LOGGER.warn("Ignoring invalid entity type in ignoredEntityTypes: {}", entry);
                continue;
            }

            parsedIgnoredTypes.add(entityType);
        }

        for (Integer skillId : IGNORED_SKILL_IDS.get()) {
            parsedIgnoredSkillIds.add(skillId.longValue());
        }

        mobAttackNames = Map.copyOf(parsedNames);
        ignoredEntityTypes = Set.copyOf(parsedIgnoredTypes);
        ignoredSkillIds = Set.copyOf(parsedIgnoredSkillIds);
    }

    public static String getMobAttackName(ResourceLocation entityType, long skillId) {
        return mobAttackNames.get(key(entityType, skillId));
    }

    public static boolean isIgnoredEntityType(ResourceLocation entityType) {
        return ignoredEntityTypes.contains(entityType);
    }

    public static boolean isIgnoredSkillId(long skillId) {
        return ignoredSkillIds.contains(skillId);
    }

    private static String key(ResourceLocation entityType, long skillId) {
        return entityType + "|" + skillId;
    }

    private static Set<ResourceLocation> parseEntityTypes(List<String> entityTypes) {
        Set<ResourceLocation> parsedTypes = new HashSet<>();
        for (String entityType : entityTypes) {
            ResourceLocation parsedType = ResourceLocation.tryParse(entityType);
            if (parsedType != null) {
                parsedTypes.add(parsedType);
            }
        }
        return Set.copyOf(parsedTypes);
    }
}
