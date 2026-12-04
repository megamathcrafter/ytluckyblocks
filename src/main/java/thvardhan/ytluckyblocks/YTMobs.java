package thvardhan.ytluckyblocks;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** All 48 custom YouTuber mobs from the 1.9.4 mod (stats, hitbox and model scale are the original values). */
public final class YTMobs {
    private YTMobs() {}

    public record Def(String id, String reg, String display, float w, float h, float scale,
                      double health, double speed, double damage, double follow, double kb, String texture) {}

    public static final Def[] DEFS = {
        new Def("AlexirCraft", "alexircraft", "Alexircraft", 0.6F, 2.0F, 1.0F, 75.0, 0.3, 15.0, 10.0, 0.1, "ytluckyblocks:textures/entity/alex_skin.png"),
        new Def("AntVenom", "antvenom", "AntVenom", 0.8F, 3.1F, 1.5F, 10.0, 0.5, 5.0, 40.0, 0.0, "ytluckyblocks:textures/entity/ant_skin.png"),
        new Def("Aphmau", "aphmau", "Aphmau", 0.6F, 2.0F, 1.0F, 75.0, 0.3, 15.0, 10.0, 0.1, "ytluckyblocks:textures/entity/aphmau.png"),
        new Def("BabyAngel", "babyangel", "Baby Angel", 0.6F, 2.0F, 1.0F, 20.0, 0.3, 15.0, 10.0, 0.1, "ytluckyblocks:textures/entity/baby_angel.png"),
        new Def("BabyDuck", "babyduck", "Baby Duck", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/babyduck.png"),
        new Def("BabyLeah", "babyleah", "Baby Leah", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/babyleah.png"),
        new Def("BabyMax", "babymax", "Baby Max", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/babymax.png"),
        new Def("BajanCanadian", "bajancanadian", "BajanCanadian", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/bajan_skin.png"),
        new Def("CaptainSparklez", "captainsparklez", "CaptainSparklez", 0.6F, 2.0F, 1.0F, 5.0, 0.6, 3.0, 20.0, 0.8, "ytluckyblocks:textures/entity/cap_skin.png"),
        new Def("CassieTheCat", "cassiethecat", "Cassie The Cat", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/cassiethecat.png"),
        new Def("DanTDM", "dantdm", "DanTDM", 1.0F, 5.0F, 2.5F, 50.0, 0.3, 10.0, 20.0, 0.0, "ytluckyblocks:textures/entity/dan_skin.png"),
        new Def("DonutTheDog", "donutthedog", "Donut The Dog", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/donutthedog.png"),
        new Def("EvilLittleKelly", "evillittlekelly", "Evil Little Kelly", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/evillittlekelly.png"),
        new Def("ExplodingTNT", "explodingtnt", "ExplodingTNT", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/exp_skin.png"),
        new Def("Frizzleandpop", "frizzleandpop", "Frizzleandpop", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/frizz_skin.png"),
        new Def("Ghost", "ghost", "Ghost", 0.8F, 2.0F, 1.0F, 10.0, 0.4, 10.0, 20.0, 2.0, "ytluckyblocks:textures/entity/ghost_skin.png"),
        new Def("ISquid", "isquid", "IBallisticSquid", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/i_skin.png"),
        new Def("IhasCupquake", "ihascupquake", "IhasCupquake", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/ihas_skin.png"),
        new Def("JeromeASF", "jeromeasf", "JeromeASF", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/jerome_skin.png"),
        new Def("LDShadowLady", "ldshadowlady", "LDShadowLady", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/ld_skin.png"),
        new Def("Lachlan", "lachlan", "Lachlan", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/lac_skin.png"),
        new Def("LittleAlly", "littleally", "Little Ally", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/littleally.png"),
        new Def("LittleCarlyMC", "littlecarlymc", "Little Carly", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/little_carly.png"),
        new Def("LittleDonny", "littledonny", "Little Donny", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/little_donny.png"),
        new Def("LittleKellyMC", "littlekellymc", "Little Kelly Minecraft", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/little_kelly.png"),
        new Def("LittleLizardGaming", "littlelizardgaming", "Littlelizardgaming", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/littlelizardgaming.png"),
        new Def("LittleRopo", "littleropo", "Little Ropo", 0.6F, 2.0F, 1.0F, 20.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/little_ropo.png"),
        new Def("LogDotZip", "logdotzip", "Logdotzip", 0.6F, 1.95F, 2.0F, 80.0, 0.3, 10.0, 20.0, 2.0, "ytluckyblocks:textures/entity/logdotzip.png"),
        new Def("LuckyMob", "luckymob", "Lucky Monster", 0.6F, 2.0F, 1.0F, 50.0, 0.5, 10.0, 80.0, 0.8, "ytluckyblocks:textures/entity/lucky_mob.png"),
        new Def("MaxTheMonkey", "maxthemonkey", "Max The Monkey", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/max_the_monkey.png"),
        new Def("MrCrainer", "mrcrainer", "MrCrainer", 0.6F, 2.0F, 1.0F, 20.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/mrcrainer.png"),
        new Def("MrWoofless", "mrwoofless", "MrWoofless", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/mr_skin.png"),
        new Def("PeteZahHutt", "petezahhutt", "PeteZahHutt", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/peta_skin.png"),
        new Def("PinkSheep", "pinksheep", "PinkSheepYT", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/pink_skin.png"),
        new Def("PopularMMO", "popularmmo", "FuriousDestroyer", 1.0F, 1.95F, 3.0F, 80.0, 0.3, 10.0, 30.0, 5.0, "ytluckyblocks:textures/entity/popularmmo.png"),
        new Def("PrestonPlayz", "prestonplayz", "PrestonPlayz", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/preston_skin.png"),
        new Def("SSundee", "ssundee", "SSundee", 0.6F, 2.0F, 1.0F, 45.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/s_skin.png"),
        new Def("ScubaSteve", "scubasteve", "Scuba Steve", 0.6F, 2.0F, 1.0F, 20.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/scuba_steve.png"),
        new Def("SerialPlayer", "serialplayer", "thvardhan", 0.5F, 1.0F, 0.5F, 20.0, 0.2, 50.0, 10.0, 0.5, "ytluckyblocks:textures/entity/serial_skin.png"),
        new Def("Sharky", "sharky", "Sharky Lucky", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/sharky.png"),
        new Def("SkyDoesMinecraft", "skydoesminecraft", "SkythekidRS", 0.6F, 2.0F, 1.0F, 50.0, 0.1, 15.0, 10.0, 0.3, "ytluckyblocks:textures/entity/sky_skin.png"),
        new Def("Stampylonghead", "stampylonghead", "Stampylonghead", 0.6F, 2.0F, 1.0F, 45.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/stampy_skin.png"),
        new Def("SuperGirlyGamer", "supergirlygamer", "SuperGirlyGamer", 0.6F, 2.0F, 1.0F, 50.0, 0.3, 10.0, 10.0, 0.0, "ytluckyblocks:textures/entity/super_skin.png"),
        new Def("Tewity", "tewity", "Tewtiy", 0.6F, 2.0F, 1.0F, 45.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/tewity_skin.png"),
        new Def("ThnxCya", "thnxcya", "ThnxCya", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/thnx_skin.png"),
        new Def("TinyTurtle", "tinyturtle", "Tiny Turtle", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/tiny_turtle.png"),
        new Def("Truemu", "truemu", "TrueMU", 0.6F, 2.0F, 1.0F, 50.0, 0.3, 10.0, 20.0, 0.1, "ytluckyblocks:textures/entity/truemu_skin.png"),
        new Def("Vikkstar123", "vikkstar123", "Vikkstar123", 0.6F, 2.0F, 1.0F, 40.0, 0.3, 5.0, 10.0, 0.1, "ytluckyblocks:textures/entity/vik_skin.png"),
    };

    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(Registries.ENTITY_TYPE, YTLuckyBlocks.MODID);
    public static final Map<String, DeferredHolder<EntityType<?>, EntityType<YouTuberMob>>> TYPES = new LinkedHashMap<>();
    public static final Map<String, Def> BY_ID = new LinkedHashMap<>();

    static {
        for (Def d : DEFS) {
            BY_ID.put(d.id(), d);
            TYPES.put(d.id(), ENTITIES.register(d.reg(), () ->
                EntityType.Builder.<YouTuberMob>of(YouTuberMob::new, MobCategory.MONSTER)
                    .sized(d.w(), d.h()).build(d.reg())));
        }
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        for (Def d : DEFS) {
            event.put(TYPES.get(d.id()).get(), YouTuberMob.attributes(d.health(), d.speed(), d.damage(), d.follow(), d.kb()).build());
        }
    }

    /** The LuckyMob spawns naturally only on the surface of deserts at night (the biome is set in the biome_modifier data file). */
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(TYPES.get("LuckyMob").get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) ->
                Monster.checkMonsterSpawnRules(type, level, reason, pos, random)
                    && level.getLevel().isNight() && level.canSeeSky(pos),
            RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    /** Creates the mob with the given old class id (e.g. "DanTDM"), already named like the original. */
    public static Entity create(ServerLevel level, String id) {
        DeferredHolder<EntityType<?>, EntityType<YouTuberMob>> h = TYPES.get(id);
        if (h == null) return null;
        YouTuberMob m = h.get().create(level);
        if (m != null) {
            m.setCustomName(Component.literal(BY_ID.get(id).display()));
            m.setCustomNameVisible(true);
        }
        return m;
    }
}
