package com.skd.mysticwilds.config;

import com.skd.mysticwilds.MysticWilds;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

import java.util.*;

// F3 step d: biome/dimension selections stay plain string ids (BiomeDictionary type names and
// dimension resource locations). The 1.21.1 world generation JSON (features, biome modifiers and
// spawns) is generated statically from these defaults by tools/convert_worldgen.py; editing the
// config at runtime does not change world generation, the values here are the documented defaults.
@Mod.EventBusSubscriber(modid = MysticWilds.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ConfigManager {

  private static final ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();

  public static ForgeConfigSpec COMMON_CONFIG;
  public static MobConfig DEER_CONFIG;
  public static MobConfig GREEN_SPROUT_CONFIG;
  public static MobConfig RED_SPROUT_CONFIG;
  public static MobConfig PURPLE_SPROUT_CONFIG;
  public static MobConfig TAN_SPROUT_CONFIG;
  public static HellSproutConfig HELL_SPROUT_CONFIG;
  public static MobConfig BEETLE_CONFIG;
  public static MobConfig FENNEC_CONFIG;
  public static MobConfig FROG_CONFIG;
  public static MobConfig ENDERMINI_CONFIG;
  public static MobConfig LAVA_CAT_CONFIG;
  public static MobConfig OWL_CONFIG;
  public static SilkwormConfig SILKWORM_CONFIG;
  public static HatConfig HAT_CONFIG;
  public static TreeConfig DEAD_TREE_CONFIG;
  public static StonepetalConfig STONEPETAL_CONFIG;
  public static MobConfig DUCK_CONFIG;
  public static ClamConfig CLAM_CONFIG;
  public static OreConfig TIN_ORE;
  public static OreConfig SILVER_ORE;
  public static OreConfig LEAD_ORE;
  public static OreConfig SAPPHIRE_ORE;
  public static OreConfig GRANITE_QUARTZ_ORE;
  public static WildAubergineConfig WILD_AUBERGINE;

  public static ForgeConfigSpec.BooleanValue SEED_INJECTION;
  public static ForgeConfigSpec.BooleanValue LOOT_INJECTION;

  public static List<AbstractConfig> CONFIGS = new ArrayList<>();

  public static Map<String, ArmorConfig> ARMOR_CONFIGS = new HashMap<>();

  public static IArmorConfig getArmorConfig(String name) {
    return ARMOR_CONFIGS.get(name);
  }

  public static List<OreConfig> ORE_CONFIGS;

  static {
    List<String> defaultDimensions = Collections.singletonList("minecraft:overworld");
    COMMON_BUILDER.comment("Ore Generation").push("oregen");
    TIN_ORE = new OreConfig("Tin", 7, 40, 180, 8, defaultDimensions);
    SILVER_ORE = new OreConfig("Silver", 4, -64, 64, 8, defaultDimensions);
    LEAD_ORE = new OreConfig("Lead", 4, -32, 50, 8, defaultDimensions);
    SAPPHIRE_ORE = new OreConfig("Sapphire", 4, -64, 50, 3, defaultDimensions);
    GRANITE_QUARTZ_ORE = new OreConfig("Quartz", 90, -64, 256, 5, defaultDimensions);
    ORE_CONFIGS = List.of(TIN_ORE, SILVER_ORE, LEAD_ORE, SAPPHIRE_ORE, GRANITE_QUARTZ_ORE);

    TIN_ORE.apply(COMMON_BUILDER);
    SILVER_ORE.apply(COMMON_BUILDER);
    LEAD_ORE.apply(COMMON_BUILDER);
    SAPPHIRE_ORE.apply(COMMON_BUILDER);
    GRANITE_QUARTZ_ORE.apply(COMMON_BUILDER);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.comment("Mob Spawn Configuration").push("mob_spawns");
    registerMobConfigs();
    COMMON_BUILDER.pop();
    COMMON_BUILDER.comment("Hat Configuration").push("hat_config");
    HAT_CONFIG.apply(COMMON_BUILDER);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.comment("Armor Configuration").push("armor_config");

    ARMOR_CONFIGS.put("sapphire", new ArmorConfig("sapphire", 3, 6, 8, 3, 2.0f));
    ARMOR_CONFIGS.put("copper", new ArmorConfig("copper", 2, 5, 6, 2, 0f));
    ARMOR_CONFIGS.put("lead", new ArmorConfig("lead", 2, 5, 6, 2, 1f));
    ARMOR_CONFIGS.put("orichalcum", new ArmorConfig("orichalcum", 1, 3, 5, 2, 0f));
    ARMOR_CONFIGS.put("silver", new ArmorConfig("silver", 1, 3, 5, 2, 0f));
    ARMOR_CONFIGS.put("tin", new ArmorConfig("tin", 1, 4, 5, 2, 0f));
    ARMOR_CONFIGS.put("carapace", new ArmorConfig("carapace", 2, 5, 6, 2, 0f));
    ARMOR_CONFIGS.put("antler", new ArmorConfig("antler", 3, 0, 0, 0, 1f));
    ARMOR_CONFIGS.values().forEach(o -> o.apply(COMMON_BUILDER));

    COMMON_BUILDER.pop();
    COMMON_BUILDER.comment("Feature Spawn Configuration").push("feature_spawns");
    DEAD_TREE_CONFIG = new TreeConfig(0.02, Arrays.asList("savanna", "dead", "forest", "sandy", "wasteland"), Arrays.asList("nether", "end"), defaultDimensions);
    DEAD_TREE_CONFIG.apply(COMMON_BUILDER);
    STONEPETAL_CONFIG = new StonepetalConfig(1, 7, Collections.singletonList("mountain"), Arrays.asList("nether", "end"), defaultDimensions);
    STONEPETAL_CONFIG.apply(COMMON_BUILDER);
    WILD_AUBERGINE = new WildAubergineConfig(1, 20, Arrays.asList("plains", "forest", "lush", "hills", "jungle"), Arrays.asList("nether", "end"), defaultDimensions);
    WILD_AUBERGINE.apply(COMMON_BUILDER);
    SEED_INJECTION = COMMON_BUILDER.comment("Whether or not the aubergine loot table is injected into the grass seed table (default: false in favor of wild aubergine)").define("seed_injection", false);
    LOOT_INJECTION = COMMON_BUILDER.comment("Whether or not loot should be injected to Vanilla tables").define("loot_injection", true);
    COMMON_BUILDER.pop();

    COMMON_CONFIG = COMMON_BUILDER.build();
  }

  private static void registerMobConfigs() {
    DEER_CONFIG = new MobConfig("Deer", 6, 2, 4, Arrays.asList("forest", "icy", "taiga", "plains"));
    GREEN_SPROUT_CONFIG = new MobConfig("Green Sprout", 2, 1, 2, Arrays.asList("jungle", "river", "forest", "beach"));
    RED_SPROUT_CONFIG = new MobConfig("Red Sprout", 2, 1, 2, Arrays.asList("jungle", "river", "forest", "beach"));
    TAN_SPROUT_CONFIG = new MobConfig("Tan Sprout", 2, 1, 2, Arrays.asList("jungle", "river", "forest", "beach"));
    PURPLE_SPROUT_CONFIG = new MobConfig("Purple Sprout", 2, 1, 2, Arrays.asList("jungle", "river", "forest", "beach"));
    HELL_SPROUT_CONFIG = new HellSproutConfig("Hell Sprout", 2, 1, 2, Collections.singletonList("nether"), 100);
    FENNEC_CONFIG = new MobConfig("Fennec", 4, 1, 3, Arrays.asList("sandy", "hot", "mesa", "savanna"));
    BEETLE_CONFIG = new MobConfig("Beetle", 5, 2, 4, Arrays.asList("swamp", "jungle", "forest", "plains"));
    FROG_CONFIG = new MobConfig("Frog", 6, 2, 4, Arrays.asList("swamp", "jungle", "beach", "river"));
    ENDERMINI_CONFIG = new MobConfig("Endermini", 2, 1, 2, Collections.singletonList("end"), "end");
    OWL_CONFIG = new MobConfig("Owl", 9, 1, 3, Arrays.asList("taiga", "extreme_hills", "forest", "icy"));
    LAVA_CAT_CONFIG = new MobConfig("Lava Cat", 2, 1, 1, Collections.singletonList("nether"), "nether");
    SILKWORM_CONFIG = new SilkwormConfig(true, 65, 1, 68);
    DUCK_CONFIG = new MobConfig("Duck", 5, 1, 4, Arrays.asList("wet", "swamp", "river", "beach"));
    HAT_CONFIG = new HatConfig();
    CLAM_CONFIG = new ClamConfig("Clam", 2, 1, 1, Arrays.asList("ocean", "river", "beach", "swamp", "wet"), 31, 2300, 5100);

    DEER_CONFIG.apply(COMMON_BUILDER);
    GREEN_SPROUT_CONFIG.apply(COMMON_BUILDER);
    TAN_SPROUT_CONFIG.apply(COMMON_BUILDER);
    PURPLE_SPROUT_CONFIG.apply(COMMON_BUILDER);
    RED_SPROUT_CONFIG.apply(COMMON_BUILDER);
    HELL_SPROUT_CONFIG.apply(COMMON_BUILDER);
    FENNEC_CONFIG.apply(COMMON_BUILDER);
    BEETLE_CONFIG.apply(COMMON_BUILDER);
    FROG_CONFIG.apply(COMMON_BUILDER);
    ENDERMINI_CONFIG.apply(COMMON_BUILDER);
    OWL_CONFIG.apply(COMMON_BUILDER);
    LAVA_CAT_CONFIG.apply(COMMON_BUILDER);
    SILKWORM_CONFIG.apply(COMMON_BUILDER);
    DUCK_CONFIG.apply(COMMON_BUILDER);
    CLAM_CONFIG.apply(COMMON_BUILDER);
  }

  public static void configReload(ModConfigEvent event) {
    CONFIGS.forEach(AbstractConfig::reset);
  }

  @SubscribeEvent
  public static void onConfigReload(ModConfigEvent.Reloading event) {
    configReload(event);
  }

  @SubscribeEvent
  public static void onConfigLoaded(ModConfigEvent.Loading event) {
    configReload(event);
  }
}
