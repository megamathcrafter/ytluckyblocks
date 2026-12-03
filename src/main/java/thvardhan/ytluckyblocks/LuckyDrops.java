package thvardhan.ytluckyblocks;

import java.util.Random;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * Drops for every lucky block, recovered from the 1.9.4 bytecode (each block's drops() method) and translated to 1.21.1.
 * GENERATED CODE: the structure, case numbers and quantities come from the original mod.
 */
@SuppressWarnings({"unused", "unchecked"})
public final class LuckyDrops {
    private LuckyDrops() {}

    static final Random RAND = new Random();

    public static void run(String id, ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        switch (id) {
            case "alexircraft_lucky_block" -> drops_alexircraft_lucky_block(world, pos, player, thisBlock);
            case "ant_lucky_block" -> drops_ant_lucky_block(world, pos, player, thisBlock);
            case "aphmau_lucky_block" -> drops_aphmau_lucky_block(world, pos, player, thisBlock);
            case "baby_duck_lucky_block" -> drops_baby_duck_lucky_block(world, pos, player, thisBlock);
            case "baby_leah_lucky_block" -> drops_baby_leah_lucky_block(world, pos, player, thisBlock);
            case "baby_max_lucky_block" -> drops_baby_max_lucky_block(world, pos, player, thisBlock);
            case "bajancanadian_lucky_block" -> drops_bajancanadian_lucky_block(world, pos, player, thisBlock);
            case "cap_lucky_block" -> drops_cap_lucky_block(world, pos, player, thisBlock);
            case "cassie_the_cat_lucky_block" -> drops_cassie_the_cat_lucky_block(world, pos, player, thisBlock);
            case "dan_lucky_block" -> drops_dan_lucky_block(world, pos, player, thisBlock);
            case "donut_the_dog_lucky_block" -> drops_donut_the_dog_lucky_block(world, pos, player, thisBlock);
            case "evil_little_kelly_lucky_block" -> drops_evil_little_kelly_lucky_block(world, pos, player, thisBlock);
            case "exploadingtnt_lucky_block" -> drops_exploadingtnt_lucky_block(world, pos, player, thisBlock);
            case "frizzleandpop_lucky_block" -> drops_frizzleandpop_lucky_block(world, pos, player, thisBlock);
            case "jen_lucky_block" -> drops_jen_lucky_block(world, pos, player, thisBlock);
            case "squid_lucky_block" -> drops_squid_lucky_block(world, pos, player, thisBlock);
            case "ihascupquake_lucky_block" -> drops_ihascupquake_lucky_block(world, pos, player, thisBlock);
            case "jeromeasf_lucky_block" -> drops_jeromeasf_lucky_block(world, pos, player, thisBlock);
            case "ldshadowlady_lucky_block" -> drops_ldshadowlady_lucky_block(world, pos, player, thisBlock);
            case "lachlan_lucky_block" -> drops_lachlan_lucky_block(world, pos, player, thisBlock);
            case "little_ally_lucky_block" -> drops_little_ally_lucky_block(world, pos, player, thisBlock);
            case "little_angel_lucky_block" -> drops_little_angel_lucky_block(world, pos, player, thisBlock);
            case "little_carly_lucky_block" -> drops_little_carly_lucky_block(world, pos, player, thisBlock);
            case "little_donny_lucky_block" -> drops_little_donny_lucky_block(world, pos, player, thisBlock);
            case "little_kelly_lucky_block" -> drops_little_kelly_lucky_block(world, pos, player, thisBlock);
            case "little_lizard_gaming_lucky_block" -> drops_little_lizard_gaming_lucky_block(world, pos, player, thisBlock);
            case "little_ropo_lucky_block" -> drops_little_ropo_lucky_block(world, pos, player, thisBlock);
            case "youtube_lucky_block" -> drops_youtube_lucky_block(world, pos, player, thisBlock);
            case "max_the_monkey_lucky_block" -> drops_max_the_monkey_lucky_block(world, pos, player, thisBlock);
            case "mrcrainer_lucky_block" -> drops_mrcrainer_lucky_block(world, pos, player, thisBlock);
            case "mrwoofless_lucky_block" -> drops_mrwoofless_lucky_block(world, pos, player, thisBlock);
            case "petazahhutt_lucky_block" -> drops_petazahhutt_lucky_block(world, pos, player, thisBlock);
            case "pinksheep_lucky_block" -> drops_pinksheep_lucky_block(world, pos, player, thisBlock);
            case "pop_lucky_block" -> drops_pop_lucky_block(world, pos, player, thisBlock);
            case "prestonplayz_lucky_block" -> drops_prestonplayz_lucky_block(world, pos, player, thisBlock);
            case "sp_lucky_block" -> drops_sp_lucky_block(world, pos, player, thisBlock);
            case "ssundee_lucky_block" -> drops_ssundee_lucky_block(world, pos, player, thisBlock);
            case "scuba_steve_lucky_block" -> drops_scuba_steve_lucky_block(world, pos, player, thisBlock);
            case "sharky_lucky_block" -> drops_sharky_lucky_block(world, pos, player, thisBlock);
            case "sky_lucky_block" -> drops_sky_lucky_block(world, pos, player, thisBlock);
            case "stampy_lucky_block" -> drops_stampy_lucky_block(world, pos, player, thisBlock);
            case "tewity_lucky_block" -> drops_tewity_lucky_block(world, pos, player, thisBlock);
            case "thnxcya_lucky_block" -> drops_thnxcya_lucky_block(world, pos, player, thisBlock);
            case "tiny_turtle_lucky_block" -> drops_tiny_turtle_lucky_block(world, pos, player, thisBlock);
            case "truemu_lucky_block" -> drops_truemu_lucky_block(world, pos, player, thisBlock);
            case "vikkstar123_lucky_block" -> drops_vikkstar123_lucky_block(world, pos, player, thisBlock);
            case "youtube_block" -> drops_youtube_block(world, pos, player, thisBlock);
            case "lucky_pressure_plate" -> drops_lucky_pressure_plate(world, pos, player, thisBlock);
            default -> ExtraFunctions.chat("No drops registered for " + id, player);
        }
    }

    // ---- alexircraft_lucky_block (AlexircraftLuckyBlock) ----
    static void drops_alexircraft_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        switch (RAND.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.ZOMBIE), RAND.nextInt(50), world, pos);
            }
            case 1 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 2 -> {
                ExtraFunctions.hellWellStructure(world, pos, RAND);
                ExtraFunctions.summonItemStackWithLoop(world, pos, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1), 64, 1, 50);
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_AXE));
            }
            case 4 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.BOW), Ench.list(world, 48, 50, 49), 10, world, pos);
            }
            case 5 -> {
                ExtraFunctions.chat("That Was Nothing Go Open Other Block", player);
            }
            case 6 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 8 -> {
                ExtraFunctions.trollChat(player);
            }
            case 9 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, RAND);
            }
            case 10 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 11 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 40, world, pos);
            }
            case 13 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 14 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.EGG), Ench.list(world, 20), 2, world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 2, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 17 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v4_1, 10, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("alex_boots")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("alex_chestplate")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("alex_helmet")));
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("alex_leggings")));
            }
            case 22 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 23 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 24 -> {
                ExtraFunctions.musicKit(world, pos);
                ExtraFunctions.chat("Go Listen To Some Music...", player);
            }
            case 25 -> {
                ExtraFunctions.materialKit(world, pos, RAND);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, RAND);
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("alex_boots")));
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 33 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.JUMP, 10, 10));
            }
            case 34 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 50, world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 50, world, pos);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("snow_sword")), v4_1, 4, world, pos);
            }
            case 37 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), RAND.nextInt(5), world, pos);
            }
            case 38 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 39 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 40 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 50, world, pos);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 43 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("rainbow_blade"), "RAINBOW", Ench.byId(world, 16), 6);
            }
            case 44 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 45 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 46 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, 50, world, pos);
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 48 -> {
                var v5_1 = Ench.list(world, 6, 18, 3, 19, 48, 21, 20, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_AXE), v5_1, 3, world, pos);
            }
            case 49 -> {
                var v5_1 = Ench.list(world, 6, 18, 3, 48, 21, 20, 16, 32, 2);
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HOE), new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_SHOVEL)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v5_1, 8, pos, RAND);
            }
            case 50 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 51 -> {
                ExtraFunctions.endWellStruct(world, pos, RAND);
                ExtraFunctions.lookUp(world, player);
                ExtraFunctions.chat("Dont Die...", player);
            }
            case 52 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.EMERALD_BLOCK), 64, 0, 0);
            }
            case 53 -> {
                ExtraFunctions.chat(("" + "\u00a7b" + "Hello" + "\u00a70" + " Just" + "\u00a79" + " For" + "\u00a7l" + " Your" + "\u00a73" + " Info " + "\u00a71" + "This" + "\u00a78" + " Is" + "\u00a72" + " Made" + "\u00a75" + " By" + "\u00a74" + " thvardhan"), player);
            }
            case 54 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v4_1, 60, world, pos);
                ExtraFunctions.chat("You Just Got A God Hoe", player);
            }
            case 55 -> {
                ExtraFunctions.orcArmy(world, pos, RAND.nextInt(60), RAND);
            }
            case 56 -> {
                ExtraFunctions.summonCowNearby(world, pos, 30, RAND);
            }
            case 57 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 14, world, pos, RAND);
            }
            case 58 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, RAND);
            }
            case 59 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 2, world, pos);
            }
            case 60 -> {
                ExtraFunctions.potionKit(world, pos, RAND);
            }
            case 61 -> {
                ExtraFunctions.chat("You May Want To Craft Anything :3", player);
                ExtraFunctions.setOneBlock(world, pos, Blocks.CRAFTING_TABLE);
            }
            case 62 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 0, 0);
            }
            case 63 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 0, 0);
            }
            case 64 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 65 -> {
                ExtraFunctions.trollChat(player);
            }
            case 66 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 67 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 68 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 69 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 70 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 71 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 72 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 10, pos);
            }
            case 73 -> {
                var v5_1 = Ench.list(world, 16, 19, 17, 18);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), v5_1, 3, world, pos);
            }
            case 74 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 75 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.GOLD_BLOCK, 64, 1, 25);
            }
            case 76 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 15, pos);
            }
            case 77 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 78 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 79 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 80 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
                ExtraFunctions.chat(("" + "\u00a71" + "You Should Be Happy It Dint Fell On Ya"), player);
            }
            case 82 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 12, 0, 0);
            }
            case 83 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v5_1, 5, world, pos);
            }
            case 84 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_CHESTPLATE), v5_1, 4, world, pos);
            }
            case 85 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 86 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 87 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 88 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COAL_BLOCK);
            }
            case 89 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.INFESTED_STONE);
            }
            case 90 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.PAPER));
            }
            case 91 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.MELON));
            }
            case 92 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 14, world, pos, RAND);
            }
            case 93 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 94 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 95 -> {
                ExtraFunctions.summonCowNearby(world, pos, 13, RAND);
            }
            case 96 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
            }
            case 97 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.POTION));
            }
            case 98 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.STONE_BUTTON));
            }
            case 99 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_AXE));
            }
            case 100 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.ZOMBIE), RAND.nextInt(50), world, pos);
            }
        }
    }

    // ---- ant_lucky_block (AntVenomLuckyBlock) ----
    static void drops_ant_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        switch (RAND.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.chat(("" + "\u00a70" + "Special Troll"), player);
            }
            case 3 -> {
                var v3_1 = Ench.list(world, 0, 1, 3, 2, 1);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v3_1, 5, world, pos);
            }
            case 4 -> {
                ExtraFunctions.materialKit(world, pos, RAND);
            }
            case 5 -> {
                ExtraFunctions.tntFix(world, pos, 64, player);
            }
            case 6 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.materialKit(world, pos, RAND);
            }
            case 8 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 9 -> {
                ExtraFunctions.endWellStruct(world, pos, RAND);
            }
            case 10 -> {
                ExtraFunctions.hellWellStructure(world, pos, RAND);
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 20, RAND);
            }
            case 12 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.GOLDEN_APPLE, 15, 1, 5);
            }
            case 13 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.APPLE, 64, 0, 0);
            }
            case 14 -> {
                ExtraFunctions.mountain(world, pos, RAND);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "AntVenom"), 10, world, pos, RAND);
            }
            case 16 -> {
                var v3_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v3_1);
                ExtraFunctions.summonMobsOnBreakBlock(v3_1, 30, world, pos);
            }
            case 17 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.BLAZE), 20, world, pos);
            }
            case 18 -> {
                ExtraFunctions.potionKit(world, pos, RAND);
            }
            case 19 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 20 -> {
                ExtraFunctions.setTntWithBlock(world, pos, RAND);
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 22 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
                ExtraFunctions.chat(("" + "\u00a70" + "Try to break me :V"), player);
            }
            case 23 -> {
                ExtraFunctions.chat(("" + "\u00a7b" + "This Lucky Block You Just Opened Is Buged -_- Please Open Other One :D"), player);
            }
            case 24 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 25 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.WOODEN_SWORD, ("" + "\u00a79" + "Mama"), Ench.byId(world, 2), 100);
            }
            case 26 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "DanTDM"), 5, world, pos, RAND);
            }
            case 27 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos, RAND);
            }
            case 28 -> {
                ExtraFunctions.setTntWithBlock(world, pos, RAND);
            }
            case 29 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 30 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.IRON_BLOCK);
            }
            case 31 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos);
            }
            case 32 -> {
                var v3_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v3_1);
                ExtraFunctions.summonMobsOnBreakBlock(v3_1, 25, world, pos);
            }
            case 33 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 34 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 36 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 37 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.RED_BED);
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 42 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 64, 0, 0);
            }
            case 43 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.GOLD_BLOCK), 55, 1, 5);
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.EMERALD), 54, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.trollChat(player);
            }
            case 46 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, ModBlocks.block("ant_lucky_block"), 5, 0, 0);
            }
            case 47 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, RAND);
            }
            case 49 -> {
                ExtraFunctions.materialKit(world, pos, RAND);
            }
            case 50 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos, RAND);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ant_chestplate")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ant_helmet")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ant_leggings")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ant_boots")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- aphmau_lucky_block (AphmauLuckyBlock) ----
    static void drops_aphmau_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 15, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("aphmauboots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("aphmauchestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("aphmauhelmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("aphmauleggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Aphmau"), 30, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 22 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 23 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(6) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Aphmau"), (v5_1.nextInt(10) + 1), world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos);
            }
            case 33 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 34 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(40) + 1), world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mic"), "mic", Ench.byId(world, 20), 8);
            }
            case 36 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v6_1, 8, world, pos);
            }
            case 37 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_LEGGINGS), v6_1, 5, world, pos);
            }
            case 38 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_CHESTPLATE), v6_1, 4, world, pos);
            }
            case 39 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_HELMET), v6_1, 6, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Aphmau"), 5, world, pos);
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("youtube_block")));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("cassie_the_cat_lucky_block")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("mic_block")));
            }
            case 49 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 50 -> {
                ExtraFunctions.sandRain(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.slimeFort(world, player);
            }
        }
    }

    // ---- baby_duck_lucky_block (BabyDuckLuckyBlock) ----
    static void drops_baby_duck_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
            case 1 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 3 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos, v5_1);
            }
            case 4 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 5, world, pos, v5_1);
            }
            case 5 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 7 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_boots")), 1, 0, 0);
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_chestplate")), 1, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_leggings")), 1, 0, 0);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_helmet")), 1, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos);
            }
            case 14 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 16 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 17 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 1, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos);
            }
            case 19 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
            }
            case 20 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 22 -> {
                ExtraFunctions.tpPlayer(player);
                ExtraFunctions.chat("Fresh Air :'D", player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 2, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), v5_1.nextInt(10), world, pos);
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a76" + "I Wonder If You Can Do Anything With This Command Block.."), player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.MELON), 25, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.PUMPKIN), 25, 0, 0);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 30, world, pos);
            }
            case 33 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 34 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.APPLE), new ItemStack(Items.ARROW), new ItemStack(Items.BAKED_POTATO), new ItemStack(Items.BLAZE_POWDER), new ItemStack(Items.MAP), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HORSE_ARMOR)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v4_1, 8, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BAKED_POTATO, 50, 1, 10);
                ExtraFunctions.chat("ItS PoTaT RaIn!", player);
            }
            case 36 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.IRON_AXE), 5, 1, 50);
            }
            case 37 -> {
                ExtraFunctions.orcArmy(world, pos, v5_1.nextInt(50), v5_1);
            }
            case 38 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 8, world, pos);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 41 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 46 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyDuck"), 30, world, pos);
            }
            case 48 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 50 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyDuck"), 40, world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("duckboots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("duckchestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("duckhelmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("duckleggings")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
        }
    }

    // ---- baby_leah_lucky_block (BabyLeahLuckyBlock) ----
    static void drops_baby_leah_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("leahboots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("leahchestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("leahhelmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("leahleggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 8 -> {
                ExtraFunctions.tntNearby(world, pos, 300, player, v5_1);
            }
            case 9 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 10 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyLeah"), 30, world, pos);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.CHICKEN), 40, world, pos);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 20, world, pos);
            }
            case 15 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 16 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 18 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 30, world, pos);
            }
            case 19 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 20 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GHAST), 30, world, pos, v5_1);
            }
            case 22 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 23 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 24 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 25 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.WOODEN_SWORD, ("" + "\u00a79" + "Mama"), Ench.byId(world, 2), 100);
            }
            case 26 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyLeah"), 10, world, pos);
            }
            case 28 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 30 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.IRON_BLOCK);
            }
            case 31 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyLeah"), 6, world, pos);
            }
            case 32 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 30, world, pos);
            }
            case 33 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 34 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 36 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 37 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.RED_BED);
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 42 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 64, 0, 0);
            }
            case 43 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.GOLD_BLOCK), 55, 1, 5);
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.EMERALD), 54, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.trollChat(player);
            }
            case 46 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("ant_lucky_block")), 5, 0, 0);
            }
            case 47 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.SKELETON), 10, world, pos);
            }
            case 49 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 50 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyLeah"), 35, world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("leahboots")));
            }
        }
    }

    // ---- baby_max_lucky_block (BabyMaxLuckyBlock) ----
    static void drops_baby_max_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GHAST), 15, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 3 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.ANVIL);
            }
            case 4 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxboots")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxchestplate")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxhelmet")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxleggings")));
            }
            case 9 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 11 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SQUID), 125, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyMax"), 10, world, pos);
            }
            case 14 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.CHICKEN), 30, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "JeromeASF"), 30, world, pos);
            }
            case 22 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 23 -> {
                ExtraFunctions.tornadoStruct(world, pos, v5_1);
            }
            case 24 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 25 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 26 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 29 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 10, world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 31 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 40, pos);
            }
            case 32 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("maxboots"), "AAAA!!", Ench.byId(world, 0), 100);
            }
            case 33 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GUARDIAN), 30, world, pos);
            }
            case 34 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.ELDER_GUARDIAN);
                
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 30, world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 37 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 38 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 30, world, pos);
            }
            case 39 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 40 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 41 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 35, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.POTION));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BabyMax"), 55, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BabyMax"), 40, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BabyMax"), 15, world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 50 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BONE, 20, 1, 2);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.fireCamp(world, player);
            }
        }
    }

    // ---- bajancanadian_lucky_block (BajanCanadianLuckyBlock) ----
    static void drops_bajancanadian_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_boots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_chestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_helmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_leggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_boots")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_chestplate")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_helmet")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("bajan_leggings")));
            }
            case 10 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DANDELION);
            }
            case 11 -> {
                ExtraFunctions.chat("Hey doods, it's Mitch or BajanCanadian here!", player);
            }
            case 12 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_AXE, "Betty", Ench.byId(world, 16), 2);
            }
            case 13 -> {
                var v6_1 = new ItemStack(Items.GOLD_INGOT);
                ExtraFunctions.named(v6_1, "Chicken Nugget Butter");
                ExtraFunctions.summonItemStackWithLoop(world, pos, v6_1, 40, 1, 5);
            }
            case 14 -> {
                var v6_1 = ExtraFunctions.stack(Items.INK_SAC, 1, 4);
                ExtraFunctions.named(v6_1, "Blue Pickels");
                ExtraFunctions.summonItemStackWithLoop(world, pos, v6_1, 64, 1, 5);
            }
            case 15 -> {
                var v6_1 = new ItemStack(Items.PUMPKIN_PIE);
                ExtraFunctions.named(v6_1, "Pumpkin Pie made by NoochM's Mom");
                ExtraFunctions.summonItemStackWithLoop(world, pos, v6_1, 15, 0, 0);
            }
            case 16 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.FISHING_ROD, "Spec Cannon", Ench.byId(world, 61), 4);
            }
            case 17 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_SWORD, "Big Bertha", Ench.byId(world, 16), (v5_1.nextInt(20) + 1));
            }
            case 18 -> {
                var v6_1 = new ItemStack(Items.COOKED_COD);
                ExtraFunctions.named(v6_1, "Vile Creature");
                ExtraFunctions.summonItemStackWithLoop(world, pos, v6_1, 40, 0, 0);
            }
            case 19 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
                ExtraFunctions.chat(("" + "\u00a7l" + "DIAMONDS?!"), player);
            }
            case 20 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
                ExtraFunctions.chat("RUUUUUUUUN!!!", player);
            }
            case 21 -> {
                ExtraFunctions.chat("Slap dat like button witchya forehead! Take care. -- Best Line :3", player);
            }
            case 22 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 23 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.REGENERATION, 1000, 4));
            }
            case 24 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 25 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 26 -> {
                ExtraFunctions.addRandomEnchtToRandomItems(world, new ItemStack[]{new ItemStack(Items.BOW)}, v4_1, 10, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 28 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 30 -> {
                ExtraFunctions.orcArmy(world, pos, 25, v5_1);
            }
            case 31 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 33 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), (v5_1.nextInt(50) + 1), world, pos, v5_1);
            }
            case 34 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, v5_1.nextBoolean());
            }
            case 35 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 36 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, v5_1.nextInt(25), world, pos);
            }
            case 37 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("alexircraft_lucky_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 40 -> {
                ExtraFunctions.tntNearby(world, pos, 50, player, v5_1);
            }
            case 41 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.BLAZE), 25, world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 5, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(4) + 1), world, pos);
            }
            case 44 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 48 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 50 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 51 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.RED_BED));
            }
            case 53 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.GLOWSTONE), 50, 0, 0);
            }
            case 54 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 55 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("battle_axe"), "BATTLE!", Ench.byId(world, 50), 5);
            }
            case 56 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "PopularMMO"), 3, world, pos);
            }
            case 57 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 58 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 59 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), (v5_1.nextInt(5) + 1), world, pos, v5_1);
            }
            case 60 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), (v5_1.nextInt(40) + 1), world, pos, v5_1);
            }
            case 61 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 62 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 63 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 64 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 3, world, pos);
            }
            case 65 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SkyDoesMinecraft"), 4, world, pos);
            }
            case 66 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
            }
            case 67 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 68 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.OBSIDIAN);
                ExtraFunctions.chat(("" + "\u00a7b" + "Try To Break Me :P"), player);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_PICKAXE));
            }
            case 69 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 70 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 71 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 72 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 73 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BREWING_STAND, 40, 1, 10);
            }
            case 74 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.BAKED_POTATO), v4_1, 1, world, pos);
            }
            case 77 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 78 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 79 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), (v5_1.nextInt(30) + 1), world, pos, v5_1);
            }
            case 80 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SQUID), 60, world, pos, v5_1);
            }
            case 81 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 82 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 83 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 84 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COOKED_PORKCHOP));
            }
            case 85 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BOW, "BOWWWW", Ench.byId(world, 49), 4);
            }
            case 86 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 87 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.OAK_BOAT), 10, 1, 10);
            }
            case 88 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 89 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 10, pos);
            }
            case 90 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BLAZE_POWDER));
            }
            case 92 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 93 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 94 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 95 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 10, world, pos);
            }
            case 96 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MUSHROOM_STEW), 10, 0, 0);
            }
            case 98 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 99 -> {
                ExtraFunctions.tntFix(world, pos, 40, player);
            }
            case 100 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.flyingIsle(world, pos);
            }
        }
    }

    // ---- cap_lucky_block (CaptainSparkelzLuckyBlock) ----
    static void drops_cap_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 2, 0, 0);
            }
            case 3 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("mic")), 1, 0, 0);
            }
            case 4 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 5 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 6 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 7 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 8 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.SKELETON), 25, world, pos);
            }
            case 10 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v4_1.nextInt(50) + 1), world, pos);
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 0, v4_1);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v4_1.nextInt(0) + 1), world, pos);
            }
            case 13 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
                ExtraFunctions.chat(("" + "\u00a71" + "You Should Be Happy It Dint Fell On Ya"), player);
            }
            case 14 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 17 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 12, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 19 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("logdotzip_sword"), ("" + "\u00a7c" + "LogDotZip's Best Sword"), Ench.byId(world, 20), 7);
            }
            case 20 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 21 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 22 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a7a" + "Try To Use This :D"), player);
            }
            case 23 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, 5, world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "PopularMMO"), 3, world, pos);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 27 -> {
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 31 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.BLAZE), (v4_1.nextInt(5) + 1), world, pos);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos);
            }
            case 33 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 34 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v4_1.nextInt(40) + 1), world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mic"), "mic", Ench.byId(world, 20), 8);
            }
            case 36 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v5_1, 8, world, pos);
            }
            case 37 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_LEGGINGS), v5_1, 5, world, pos);
            }
            case 38 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_CHESTPLATE), v5_1, 4, world, pos);
            }
            case 39 -> {
                var v5_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_HELMET), v5_1, 6, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), 5, world, pos);
            }
            case 41 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), (v4_1.nextInt(0) + 1), world, pos);
            }
            case 42 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 44, 1, 50);
            }
            case 43 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 44 -> {
                ExtraFunctions.tntFix(world, pos, 12, player);
            }
            case 45 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEACON);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 47 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CLAY);
            }
            case 48 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 50 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cap_chestplate")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cap_boots")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cap_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cap_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- cassie_the_cat_lucky_block (CassieTheCatLuckyBlock) ----
    static void drops_cassie_the_cat_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 10, world, pos);
            }
            case 2 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 3 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.ANVIL);
            }
            case 4 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cassiethecatboots")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cassiethecatchestplate")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cassiethecathelmet")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("cassiethecatleggings")));
            }
            case 9 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 11 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SQUID), 60, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CassieTheCat"), 30, world, pos);
            }
            case 14 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CHICKEN), 50, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 21 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 5, world, pos, v5_1);
            }
            case 22 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 23 -> {
                ExtraFunctions.tornadoStruct(world, pos, v5_1);
            }
            case 24 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 25 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 26 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 29 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 15, world, pos, v5_1);
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 31 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 10, pos);
            }
            case 32 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("maxboots"), "AAAA!!", Ench.byId(world, 0), 100);
            }
            case 33 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 15, world, pos, v5_1);
            }
            case 34 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.ELDER_GUARDIAN);
                
                ExtraFunctions.summonMobsNearby(v6_1, 15, world, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 37 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 38 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 40, world, pos);
            }
            case 39 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 40 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "CassieTheCat"), 5, world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 5, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.POTION));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 45 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 50, world, pos);
            }
            case 46 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 49 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 50 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BONE, 20, 1, 2);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.fireCamp(world, player);
            }
        }
    }

    // ---- dan_lucky_block (DanTDMLuckyBlock) ----
    static void drops_dan_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 3 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DIAMOND_BLOCK);
            }
            case 4 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 5 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v4_1.nextInt(5) + 1), world, pos);
            }
            case 6 -> {
                var v5_1 = Ench.list(world, 6, 18, 3, 48, 21, 20, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_AXE), v5_1, 6, world, pos);
            }
            case 7 -> {
                var v5_1 = Ench.list(world, 6, 18, 3, 48, 21, 20, 16, 32, 2);
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HOE), new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_SHOVEL)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v5_1, 10, pos, v4_1);
            }
            case 8 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 9 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 10 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 11 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 10, world, pos);
                ExtraFunctions.chat(("" + "\u00a7c" + "You Are Done.. Worst Drop Of This Mod"), player);
            }
            case 14 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v4_1.nextInt(5) + 1), world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), (v4_1.nextInt(15) + 1), world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 10, 0, 0);
            }
            case 17 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 18 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
                ExtraFunctions.lookUp(world, player);
                ExtraFunctions.chat("Dont Die...", player);
            }
            case 19 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 20 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 21 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 22 -> {
                ExtraFunctions.tntFix(world, pos, 8, player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DIAMOND_BLOCK), 64, 1, 3);
            }
            case 24 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.EMERALD_BLOCK), 64, 0, 0);
            }
            case 25 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 26 -> {
                var v5_1 = Ench.list(world, 16, 20);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.GOLDEN_APPLE), v5_1, 50, world, pos);
                ExtraFunctions.chat(("" + "\u00a73" + "Up To You.. Use Or Throw"), player);
            }
            case 27 -> {
                ExtraFunctions.chat(("" + "\u00a7b" + "Hello" + "\u00a70" + " Just" + "\u00a79" + " For" + "\u00a7l" + " Your" + "\u00a73" + " Info " + "\u00a71" + "This" + "\u00a78" + " Is" + "\u00a72" + " Made" + "\u00a75" + " By" + "\u00a74" + " thvardhan"), player);
            }
            case 28 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 29 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 30 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 31 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), (v4_1.nextInt(10) + 1), world, pos);
            }
            case 33 -> {
                ExtraFunctions.tntRain(world, pos, 10, 4, player);
            }
            case 34 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 25, world, pos, v4_1);
            }
            case 35 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, v4_1.nextInt(7), world, pos);
            }
            case 36 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 38 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 39 -> {
                var v5_1 = Ench.list(world, 16, 19, 20);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v5_1, 60, world, pos);
                ExtraFunctions.chat("Someone Just Got A God Hoe", player);
            }
            case 40 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 41 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.CAKE, 10, 0, 0);
            }
            case 43 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 44 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 45 -> {
                ExtraFunctions.orcArmy(world, pos, 20, v4_1);
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("dan_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("dan_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("dan_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("dan_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- donut_the_dog_lucky_block (DonutTheDogLuckyBlock) ----
    static void drops_donut_the_dog_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.chat(("" + "\u00a70" + "Special Troll"), player);
            }
            case 3 -> {
                var v6_1 = Ench.list(world, 0, 1, 3, 2, 1);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v6_1, 5, world, pos);
            }
            case 4 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 5 -> {
                ExtraFunctions.tntFix(world, pos, 64, player);
            }
            case 6 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 8 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 9 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 20, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.GOLDEN_APPLE, 15, 1, 5);
            }
            case 13 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 14 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 700, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 35, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 17 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.CAKE, 20, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("black_sword")), 1, 0, 0);
            }
            case 20 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.SKELETON), 10, world, pos);
            }
            case 21 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mic_block"));
            }
            case 22 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_BOOTS, ("" + "\u00a79" + "Log.zip Not So Lucky Boots"), Ench.byId(world, 2), 30);
            }
            case 23 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_CHESTPLATE, ("" + "\u00a79" + "Log.zip Not So Lucky Chestplate"), Ench.byId(world, 7), 10);
            }
            case 24 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_LEGGINGS, ("" + "\u00a79" + "Log.zip Not So Lucky Leggings"), Ench.byId(world, 3), 6);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_HELMET, ("" + "\u00a79" + "Log.zip Not So Lucky Helmet"), Ench.byId(world, 4), 15);
            }
            case 25 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_HELMET, ("" + "\u00a79" + "Log.zip Not So Lucky Helmet"), Ench.byId(world, 4), 15);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEACON));
            }
            case 27 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 28 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 30 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ThnxCya"), 35, world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donuthelmet")));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donutleggings")));
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donutchestplate")));
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donutboots")));
            }
            case 36 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
            }
            case 37 -> {
                ExtraFunctions.tntNearby(world, pos, 200, player, v5_1);
            }
            case 38 -> {
                ExtraFunctions.tntRain(world, pos, 10, 1, player);
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 46 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 50, world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DonutTheDog"), 40, world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- evil_little_kelly_lucky_block (EvilLittleKellyLuckyBlock) ----
    static void drops_evil_little_kelly_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("evillittlekellyboots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("evillittlekellychestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("evillittlekellyhelmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("evillittlekellyleggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 6 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "EvilLittleKelly"), 35, world, pos);
            }
            case 7 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 8 -> {
                ExtraFunctions.orcArmy(world, pos, 30, v5_1);
            }
            case 9 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 3, world, pos);
            }
            case 10 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.POISON, 600, 5));
            }
            case 11 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 12 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 19 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 30));
            }
            case 20 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 21 -> {
                ExtraFunctions.obsidianCageStruct(world, player);
            }
            case 22 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1200, 30));
            }
            case 23 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 10));
            }
            case 24 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 1));
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "EvilLittleKelly"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 29 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v5_1);
            }
            case 30 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            case 31 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 32 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 34 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 20));
            }
            case 35 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 50, world, pos, v5_1);
            }
            case 37 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), Ench.list(world, 16), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 38 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.APPLE), 40, 0, 0);
                ExtraFunctions.chat(("" + "\u00a76" + "Normal Apples ^^"), player);
            }
            case 41 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 43 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v5_1);
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 200, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonCowNearby(world, pos, 100, v5_1);
            }
            case 47 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("frizzleandpop_lucky_block"));
            }
            case 49 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 60, world, pos);
            }
            case 50 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 7, world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("evillittlekellyboots")));
            }
        }
    }

    // ---- exploadingtnt_lucky_block (ExploadingTNTLuckyBlock) ----
    static void drops_exploadingtnt_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 15, world, pos, v5_1);
            }
            case 1 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 2 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 3 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1, 500));
            }
            case 4 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 5 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("diamond_button_block"));
            }
            case 6 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("iron_button_block"));
            }
            case 7 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 150, v5_1);
                ExtraFunctions.tntFix(world, pos, 1, player);
                ExtraFunctions.chat(("" + "\u00a74" + "BLAST LIKE TNT :)"), player);
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 12 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.ELDER_GUARDIAN);
                ExtraFunctions.summonMobsNearby(v6_1, 15, world, pos, v5_1);
                
                ExtraFunctions.summonMobsNearby(v6_1, 5, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 15 -> {
                ExtraFunctions.chat(("" + "\u00a7c" + "I AM A MOUSE ~!"), player);
            }
            case 16 -> {
                ExtraFunctions.tntNearby(world, pos, 200, player, v5_1);
                ExtraFunctions.tntFix(world, pos, 12, player);
                ExtraFunctions.tntNearby(world, pos, 200, player, v5_1);
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GUNPOWDER));
            }
            case 18 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.TNT_MINECART), 15, 0, 0);
            }
            case 19 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.TNT), 15, 0, 0);
            }
            case 20 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
            }
            case 22 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 23 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 25, world, pos, v5_1);
            }
            case 24 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 25 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.REDSTONE), 64, 0, 0);
            }
            case 26 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 25, 0, 0);
            }
            case 27 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DRAGON_EGG);
            }
            case 29 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 31 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.POPPY);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.REDSTONE_BLOCK);
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 34 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 25, world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 37 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 39 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 10, world, pos);
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 41 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("pinksheep_lucky_block"));
            }
            case 42 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 43 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 50, v5_1);
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.TNT), 30, 1, 2);
            }
            case 45 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("pinksheep_lucky_block")), 5, 0, 0);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tnt_boots")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tnt_chestplate")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tnt_helmet")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tnt_leggings")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 15, world, pos, v5_1);
            }
        }
    }

    // ---- frizzleandpop_lucky_block (FrizzleandpopLuckyBlock) ----
    static void drops_frizzleandpop_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Frizzleandpop"), 25, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("frizz_boots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("frizz_chestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("frizz_helmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("frizz_leggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_PICKAXE));
            }
            case 7 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_PICKAXE), Ench.list(world, 35, 34), 4, world, pos);
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_CHESTPLATE));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEACON));
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.END_PORTAL_FRAME), 8, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.RABBIT_STEW), 10, 1, 50);
            }
            case 12 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.ENDER_CHEST);
            }
            case 13 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 4, 0, 0);
                ExtraFunctions.summonItemStackWithLoop(world, pos, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1), 2, 0, 0);
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HELMET));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_LEGGINGS));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 20 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.QUARTZ_BLOCK), 40, 1, 1);
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLOWER_POT));
            }
            case 22 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 5, world, pos, v5_1);
            }
            case 23 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SKELETON_SKULL));
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.WOODEN_AXE));
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.WOODEN_HOE));
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.WOODEN_PICKAXE));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.WOODEN_SWORD));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.WOODEN_SWORD));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 30 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GUARDIAN), 15, world, pos);
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Frizzleandpop"), 15, world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 34 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 35 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 10, pos);
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.MILK_BUCKET));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.CARROT_ON_A_STICK));
            }
            case 39 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("mega_sword")), v4_1, 7, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BLAZE_ROD));
            }
            case 42 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("frizz_chestplate")), 1, 0, 0);
            }
            case 43 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.SLIME_BLOCK), 40, 1, 1);
            }
            case 44 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 45 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 46 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 47 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 49 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), Ench.list(world, 50, 20, 16, 17, 18), 5, world, pos);
            }
            case 50 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 52 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                world.setBlockAndUpdate(BlockPos.containing(pos.getX(), pos.getY(), pos.getZ()), Blocks.LAVA.defaultBlockState());
            }
            case 53 -> {
                ExtraFunctions.chat("YAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAY ^.^ (empty)", player);
            }
            case 54 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            case 55 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 56 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.REGENERATION, 1000, 10));
            }
            case 57 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 58 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 59 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 40, 0, 0);
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.WHITE_STAINED_GLASS), 40, 1, 50);
            }
            case 61 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 62 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 63 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.orcArmy(world, pos, 10, v5_1);
            }
            case 65 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 66 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 68 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 69 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 70 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.INFESTED_STONE);
            }
            case 71 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SUGAR_CANE));
            }
            case 72 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.REDSTONE_ORE);
            }
            case 73 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GLOWSTONE);
            }
            case 74 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 75 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
            }
            case 76 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("mic")), v4_1, 4, world, pos);
                ExtraFunctions.chat("Is This God Mic?", player);
            }
            case 77 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.END_PORTAL_FRAME);
            }
            case 78 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GOLD_BLOCK);
            }
            case 79 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.IRON_BLOCK);
            }
            case 80 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COAL_BLOCK);
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 82 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 40, world, pos);
            }
            case 83 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v5_1);
            }
            case 84 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 50, world, pos, v5_1);
            }
            case 85 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 86 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 87 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 15, world, pos, v5_1);
            }
            case 88 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.INFESTED_STONE));
            }
            case 89 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("frizzleandpop_lucky_block")));
            }
            case 90 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 45, world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 94 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 95 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.APPLE), 64, 1, 40);
            }
            case 96 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 1, 40);
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.REDSTONE), 120, 0, 0);
            }
            case 98 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 99 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 100 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLD_INGOT));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
        }
    }

    // ---- jen_lucky_block (GammingWithJenLuckyBlock) ----
    static void drops_jen_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 5, world, pos);
            }
            case 4 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 5, world, pos, v4_1);
            }
            case 5 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), (v4_1.nextInt(30) + 1), world, pos);
            }
            case 6 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 8 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 9 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 10 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 11 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 25, pos);
                ExtraFunctions.chat("Tame Them If You Want Them.", player);
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 64, 0, 0);
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 64, 1, 10);
            }
            case 12 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 13 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, v4_1.nextBoolean());
            }
            case 14 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.COMMAND_BLOCK));
                ExtraFunctions.chat("If You Are On Creative Then Nice Else Its Waste.", player);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v4_1);
            }
            case 17 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 18 -> {
                ExtraFunctions.chat("These Blocks Are Called GamingWithJen Lucky Blocks (In Case You Dont Know)", player);
            }
            case 19 -> {
                var v5_1 = Ench.list(world, 20, 19);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.RED_BED), v5_1, 10, world, pos);
            }
            case 20 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 21 -> {
                ExtraFunctions.tntFix(world, pos, 200, player);
            }
            case 22 -> {
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 23 -> {
                ExtraFunctions.chat(("" + "\u00a74" + "BEEP BEEP NUKE =WARNING="), player);
                ExtraFunctions.tntNearby(world, pos, 200, player, v4_1);
            }
            case 24 -> {
                ExtraFunctions.orcArmy(world, pos, 5, v4_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 30, world, pos);
            }
            case 26 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 25, world, pos, v4_1);
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), (v4_1.nextInt(25) + 1), world, pos, v4_1);
            }
            case 29 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 31 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 32 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 33 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 34 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), (v4_1.nextInt(30) + 1), world, pos);
            }
            case 36 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v4_1.nextInt(10) + 1), world, pos);
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 43 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 44 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 46 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sky_lucky_block"));
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 48 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 49 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), (v4_1.nextInt(19) + 1), world, pos);
            }
            case 50 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, v4_1.nextInt(50), world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("super_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("super_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("super_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("super_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- squid_lucky_block (IBallisticSquidLuckyBlock) ----
    static void drops_squid_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v4_1.nextInt(50) + 1), world, pos);
            }
            case 3 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 4 -> {
                var v5_1 = Ench.list(world, 16, 18, 20, 17);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SHOVEL), v5_1, 9, world, pos);
                ExtraFunctions.chat(("" + "Someone Just Got " + "\u00a73" + "GOD" + "\u00a7f" + " Shovel"), player);
            }
            case 5 -> {
                ExtraFunctions.summonCowNearby(world, pos, 64, v4_1);
            }
            case 6 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 7 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 9 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 10 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 11 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 12 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 13, world, pos, v4_1);
            }
            case 13 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 2, world, pos);
            }
            case 15 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 16 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, v4_1.nextInt(50), world, pos);
            }
            case 17 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v4_1);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 25, world, pos);
            }
            case 19 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 20 -> {
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 22 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 23 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 24 -> {
                ExtraFunctions.chat("You May Want To Craft Anything :3", player);
                ExtraFunctions.setOneBlock(world, pos, Blocks.CRAFTING_TABLE);
            }
            case 25 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, v4_1.nextBoolean());
            }
            case 26 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 27 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 0, 0);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 30 -> {
                ExtraFunctions.tntNearby(world, pos, 500, player, v4_1);
                ExtraFunctions.chat("Only 500 Tnts Are About To Blast", player);
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 35, world, pos, v4_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, v4_1);
            }
            case 33 -> {
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 34 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 36 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("squid_lucky_block"));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BREWING_STAND);
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.EMERALD_BLOCK, 20, 0, 0);
            }
            case 41 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v4_1.nextInt(6) + 1), world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 20, world, pos);
            }
            case 43 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v4_1.nextInt(20) + 1), world, pos);
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DIAMOND_BLOCK), 10, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.trollChat(player);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 48 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 49 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 50 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("squid_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("squid_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("squid_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("squid_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- ihascupquake_lucky_block (IHasCupcakeLuckyBlock) ----
    static void drops_ihascupquake_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 1 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_boots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_chestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_helmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_leggings")));
            }
            case 6 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 10, world, pos);
            }
            case 7 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 25, world, pos, v5_1);
            }
            case 8 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 9 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
                ExtraFunctions.chat("Alwys rmber whn evr u gt ths drp kll the cws MOOO", player);
            }
            case 11 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 24));
            }
            case 13 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.ARROW), 40, 1, 40);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BOW, "KnockBow", Ench.byId(world, 49), 4);
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SNOWBALL));
                ExtraFunctions.chat("<3 Snowballs", player);
            }
            case 15 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 16 -> {
                ExtraFunctions.anvilRain(world, pos);
                ExtraFunctions.chat("Dont Move Or Look Up For Next 3 Seconds", player);
            }
            case 17 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.ENDERMITE), 40, world, pos);
            }
            case 19 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 22 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 23 -> {
                ExtraFunctions.chat("Look Up", player);
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 24 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 25 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.IRON_ORE);
            }
            case 26 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DIAMOND_BLOCK);
            }
            case 27 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ACTIVATOR_RAIL);
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(thisBlock));
            }
            case 29 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 30 -> {
                ExtraFunctions.tntFix(world, pos, 40, player);
            }
            case 31 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 34 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("thnxcya_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 5, world, pos, v5_1);
            }
            case 37 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 25, world, pos, v5_1);
            }
            case 38 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 15, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BAKED_POTATO), 1, 0, 0);
                ExtraFunctions.chat("Take this for your affords :D", player);
            }
            case 41 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.REGENERATION, 1200, 5));
            }
            case 42 -> {
                ExtraFunctions.orcArmy(world, pos, 0, v5_1);
            }
            case 43 -> {
                ExtraFunctions.tntNearby(world, pos, 2, player, v5_1);
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ENDER_PEARL));
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.MAP));
            }
            case 47 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 48 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
            }
            case 49 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 51 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.APPLE), v4_1, 4, world, pos);
            }
            case 52 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 53 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.setOneBlock(world, BlockPos.containing(pos.getX(), (pos.getY() + 1), pos.getZ()), Blocks.FIRE);
            }
            case 54 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 55 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 56 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 57 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 58 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 59 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 60 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 61 -> {
                ExtraFunctions.chat("look up", player);
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 62 -> {
                ExtraFunctions.orcArmy(world, pos, 5, v5_1);
            }
            case 63 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 15, world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 65 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 66 -> {
                ExtraFunctions.tntNearby(world, pos, 50, player, v5_1);
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("squid_lucky_block")));
            }
            case 68 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 69 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.FLOWER_POT);
            }
            case 70 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 71 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 72 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 73 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ssundee_lucky_block"));
            }
            case 74 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_boots")));
            }
            case 75 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_chestplate")));
            }
            case 76 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_helmet")));
            }
            case 77 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ihas_leggings")));
            }
            case 78 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 79 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.ARROW, 40, 0, 0);
            }
            case 80 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 81 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 82 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 83 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 25, world, pos, v5_1);
            }
            case 84 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 85 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BUCKET));
            }
            case 86 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 24));
            }
            case 87 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 35, world, pos, v5_1);
            }
            case 88 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 89 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
            }
            case 90 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 94 -> {
                ExtraFunctions.tntFix(world, pos, 10, player);
            }
            case 95 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
            }
            case 96 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 97 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 98 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "SSundee"), 5, world, pos, v5_1);
            }
            case 99 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 15, world, pos, v5_1);
            }
            case 100 -> {
                ExtraFunctions.lookUp(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.parabolaStruct(world, pos);
            }
        }
    }

    // ---- jeromeasf_lucky_block (JeromeASFLuckyBlock) ----
    static void drops_jeromeasf_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 18, 48, 7, 21, 16, 3);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v4_1, 10, world, pos);
                ExtraFunctions.chat(("" + "\u00a7b" + "What is this? Defence or offence?"), player);
            }
            case 1 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 1));
            }
            case 2 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.POISON, 2000, 100));
            }
            case 3 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 4 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DIAMOND_BLOCK);
            }
            case 5 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GOLD_BLOCK);
            }
            case 6 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2000, 200));
            }
            case 7 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.JUMP, 100, 200));
                ExtraFunctions.chat(("" + "\u00a7c" + "Hurry! JUMP! here will be lava in 2 seconds"), player);
            }
            case 8 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.POISON, 1000, 20));
            }
            case 9 -> {
                player.kill();
            }
            case 10 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 11 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 12 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 14 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("black_sword")), v4_1, 9, world, pos);
            }
            case 15 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_HOE), Ench.list(world, 19), 4, world, pos);
            }
            case 16 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 17 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 18 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 19 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1400, 50));
            }
            case 20 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, ModBlocks.block("alexircraft_lucky_block"), 5, 0, 0);
            }
            case 21 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 22 -> {
                ExtraFunctions.tntNearby(world, pos, 400, player, v5_1);
            }
            case 23 -> {
                ExtraFunctions.chat(("" + "\u00a7l" + "This One Was Empty"), player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 5, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 29 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 50, world, pos, v5_1);
            }
            case 30 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            case 31 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 32 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 34 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 20));
            }
            case 35 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 23, world, pos, v5_1);
            }
            case 37 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), Ench.list(world, 16), (v5_1.nextInt(50) + 40), world, pos);
            }
            case 38 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.APPLE), 40, 0, 0);
                ExtraFunctions.chat(("" + "\u00a76" + "Normal Apples ^^"), player);
            }
            case 41 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 43 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 6, world, pos, v5_1);
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 200, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonCowNearby(world, pos, 100, v5_1);
            }
            case 47 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("frizzleandpop_lucky_block"));
            }
            case 49 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 60, world, pos);
            }
            case 50 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 7, world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("jerome_helmet")));
            }
            case 52 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("jerome_boots"), "Boots", Ench.byId(world, 0), 5);
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("jerome_chestplate")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("jerome_leggings")));
            }
            case 55 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("snow_sword"), "Icy", Ench.byId(world, 17), 10);
            }
            case 56 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mega_sword"), "MegaKilla", Ench.byId(world, 16), 6);
            }
            case 57 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 58 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 59 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MILK_BUCKET), 50, 1, 2);
                ExtraFunctions.chat("Use these to clean any bad effects you get while opening these lucky blocks", player);
            }
            case 61 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 62 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 5, pos);
            }
            case 63 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 60, world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
                ExtraFunctions.chat("Here, take this one potato (which you cant even plant :v) for your efforts", player);
            }
            case 65 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.POISONOUS_POTATO, "Eat Me!", Ench.byId(world, 19), 50);
            }
            case 66 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 20));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1));
            }
            case 68 -> {
                ExtraFunctions.addRandomEnchtToRandomItems(world, new ItemStack[]{new ItemStack(ModItems.item("jerome_boots")), new ItemStack(ModItems.item("jerome_chestplate"))}, v4_1, 5, pos, v5_1);
            }
            case 69 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("jerome_chestplate")), v4_1, 10, world, pos);
            }
            case 70 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 71 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 72 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 73 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 60, world, pos);
            }
            case 74 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 50, world, pos, v5_1);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 77 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_SWORD, "I AM NOT DIAMOND", Ench.byId(world, 16), (v5_1.nextInt(50) + 1));
            }
            case 78 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 15, world, pos, v5_1);
            }
            case 79 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 5, world, pos, v5_1);
            }
            case 80 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("youtube_lucky_block")));
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("alexircraft_lucky_block"));
            }
            case 82 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.WATER);
            }
            case 83 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 84 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 85 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("jerome_leggings")));
            }
            case 86 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("jerome_helmet")));
            }
            case 87 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 60, world, pos);
            }
            case 88 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v5_1);
                ExtraFunctions.chat("KILL THE COW", player);
            }
            case 89 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 90 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.TNT), 64, 1, 5);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 91 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 92 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("snow_sword")), v4_1, 5, world, pos);
            }
            case 93 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.RED_BED), Ench.list(world, 16, 19), 4, world, pos);
            }
            case 94 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 95 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 96 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEDROCK));
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 1, 50);
            }
            case 98 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), 1, world, pos);
            }
            case 99 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 15, world, pos, v5_1);
            }
            case 100 -> {
                ExtraFunctions.sandRain(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v4_1, 10, world, pos);
                ExtraFunctions.chat(("" + "\u00a7b" + "What is this? Defence or offence?"), player);
            }
        }
    }

    // ---- ldshadowlady_lucky_block (LDShadowLadyLuckyBlock) ----
    static void drops_ldshadowlady_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 15, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_boots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_chestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_helmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_leggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 30, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 22 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 23 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(6) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_boots")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_chestplate")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_helmet")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ld_leggings")));
            }
            case 31 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 32 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 34 -> {
                ExtraFunctions.tntRain(world, pos, (v5_1.nextInt(100) + 1), 20, player);
            }
            case 35 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.COMMAND_BLOCK));
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.ARROW), 64, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HORSE_ARMOR));
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 30, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 50 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 51 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LDShadowLady"), 15, world, pos, v5_1);
            }
            case 52 -> {
                ExtraFunctions.chat("WHY NOT ONLY 200 CREEPS?", player);
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 5, world, pos, v5_1);
            }
            case 53 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 54 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("thnxcya_lucky_block"));
            }
            case 55 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("snow_sword"), "Icy", Ench.byId(world, 17), 10);
            }
            case 56 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mega_sword"), "MegaKilla", Ench.byId(world, 16), 6);
            }
            case 57 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 58 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 59 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MILK_BUCKET), 50, 1, 2);
            }
            case 61 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 62 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 5, pos);
            }
            case 63 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 60, world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
                ExtraFunctions.chat("Here, take this one potato (which you cant even plant :v) for your efforts", player);
            }
            case 65 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.POISONOUS_POTATO, "Eat Me!", Ench.byId(world, 19), 50);
            }
            case 66 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 20));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1));
            }
            case 68 -> {
                ExtraFunctions.addRandomEnchtToRandomItems(world, new ItemStack[]{new ItemStack(ModItems.item("jerome_boots")), new ItemStack(ModItems.item("jerome_chestplate"))}, v4_1, 5, pos, v5_1);
            }
            case 69 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("ld_chestplate")), v4_1, 10, world, pos);
            }
            case 70 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 71 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 72 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 73 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 60, world, pos);
            }
            case 74 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 35, world, pos, v5_1);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 5, world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 77 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_SWORD, "I AM NOT DIAMOND", Ench.byId(world, 16), (v5_1.nextInt(50) + 1));
            }
            case 78 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 10, world, pos, v5_1);
            }
            case 79 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 15, world, pos, v5_1);
            }
            case 80 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("youtube_lucky_block")));
            }
            case 81 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 82 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 83 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 15, world, pos, v5_1);
            }
            case 84 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 85 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BUCKET));
            }
            case 86 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 24));
            }
            case 87 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 40, world, pos, v5_1);
            }
            case 88 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 89 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
            }
            case 90 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 94 -> {
                ExtraFunctions.tntFix(world, pos, 10, player);
            }
            case 95 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
            }
            case 96 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 97 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 98 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "SSundee"), 5, world, pos, v5_1);
            }
            case 99 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "IhasCupquake"), 40, world, pos, v5_1);
            }
            case 100 -> {
                ExtraFunctions.lookUp(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.slimeFort(world, player);
            }
        }
    }

    // ---- lachlan_lucky_block (LachlanLuckyBlock) ----
    static void drops_lachlan_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Lachlan"), 5, world, pos, v5_1);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Lachlan"), 29, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 10, world, pos);
            }
            case 3 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("exploadingtnt_lucky_block"));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 5 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 6 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.WHITE_WOOL);
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_AXE));
            }
            case 8 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.APPLE, 10, 0, 0);
            }
            case 9 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 15 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Lachlan"), 50, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.LEAD));
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.NETHER_STAR));
            }
            case 22 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.SNOWBALL), 64, 1, 1);
            }
            case 23 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 24 -> {
                ExtraFunctions.setOneBlock(world, BlockPos.containing(player.getX(), player.getY(), player.getZ()), Blocks.LAVA);
            }
            case 25 -> {
                ExtraFunctions.setOneBlock(world, BlockPos.containing(player.getX(), player.getY(), player.getZ()), Blocks.WATER);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLDEN_APPLE));
            }
            case 27 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 28 -> {
                ExtraFunctions.tntRain(world, pos, 100, 1, player);
            }
            case 29 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 5, world, pos, v5_1);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BLAZE_ROD), 15, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DIAMOND_BLOCK);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.EMERALD_BLOCK);
            }
            case 33 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_PICKAXE), v4_1, 3, world, pos);
            }
            case 34 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 35 -> {
                ExtraFunctions.chat(("" + "\u00a7b" + "Hello There ~"), player);
            }
            case 36 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 37 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 38 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.ELDER_GUARDIAN);
                
                ExtraFunctions.summonMobsNearby(v6_1, 5, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.MILK_BUCKET));
            }
            case 40 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v5_1);
            }
            case 41 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 300, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BOOKSHELF);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 45 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 46 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.REGENERATION, 10, 500));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("lac_boots")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("lac_chestplate")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("lac_helmet")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("lac_leggings")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Lachlan"), 5, world, pos, v5_1);
            }
        }
    }

    // ---- little_ally_lucky_block (LittleAllyLuckyBlock) ----
    static void drops_little_ally_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 15, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyboots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allychestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyhelmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyleggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 30, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 22 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 23 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(6) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyboots")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allychestplate")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyleggings")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("allyhelmet")));
            }
            case 31 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 32 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 34 -> {
                ExtraFunctions.tntRain(world, pos, (v5_1.nextInt(100) + 1), 20, player);
            }
            case 35 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 32, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 41 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleAlly"), 30, world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleAlly"), (v5_1.nextInt(30) + 1), world, pos);
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 44 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 46 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleAlly"), 50, world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 48 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 49 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 50 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 40, world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.slimeFort(world, player);
            }
        }
    }

    // ---- little_angel_lucky_block (LittleAngelLuckyBlock) ----
    static void drops_little_angel_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("angelboots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("angelchestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("angelhelmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("angelleggings")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 9 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GLOWSTONE);
            }
            case 10 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PeteZahHutt"), 25, world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 15, world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.FLOWER_POT), 23, 1, 2);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 14 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 70, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 17 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 21 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 22 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 23 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 24 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 25 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 26 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyAngel"), 15, world, pos);
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "BabyAngel"), 10, world, pos);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a76" + "I Wonder If You Can Do Anything With This Command Block.."), player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.MELON), 25, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.PUMPKIN), 25, 0, 0);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 33 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 34 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.APPLE), new ItemStack(Items.ARROW), new ItemStack(Items.BAKED_POTATO), new ItemStack(Items.BLAZE_POWDER), new ItemStack(Items.MAP), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HORSE_ARMOR)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v4_1, 8, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BAKED_POTATO, 50, 1, 10);
                ExtraFunctions.chat("ItS PoTaT RaIn!", player);
            }
            case 36 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.IRON_AXE), 5, 1, 50);
            }
            case 37 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 38 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 8, world, pos);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 41 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 46 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 20, world, pos);
            }
            case 48 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 50 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
        }
    }

    // ---- little_carly_lucky_block (LittleCarlyMcLuckyBlock) ----
    static void drops_little_carly_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v4_1, 10, world, pos);
                ExtraFunctions.chat(("" + "\u00a7b" + "What is this? Defence or offence?"), player);
            }
            case 1 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 1));
            }
            case 2 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.POISON, 2000, 100));
            }
            case 3 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 6 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleCarlyMC"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 7 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 8 -> {
                ExtraFunctions.orcArmy(world, pos, 30, v5_1);
            }
            case 9 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleCarlyMC"), 30, world, pos);
            }
            case 10 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.POISON, 600, 5));
            }
            case 11 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 12 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleCarlyMC"), 50, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 19 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 30));
            }
            case 20 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 21 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 22 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 23 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 24 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 25 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 26 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("carlyboots")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("carlychestplate")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("carlyhelmet")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("carlyleggings")));
            }
            case 31 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 32 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 34 -> {
                ExtraFunctions.tntRain(world, pos, (v5_1.nextInt(100) + 1), 20, player);
            }
            case 35 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 41 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleCarlyMC"), 15, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 44 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 40, world, pos);
            }
            case 47 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 48 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 49 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 50 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 40, world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v4_1, 10, world, pos);
                ExtraFunctions.chat(("" + "\u00a7b" + "What is this? Defence or offence?"), player);
            }
        }
    }

    // ---- little_donny_lucky_block (LittleDonnyLuckyBlock) ----
    static void drops_little_donny_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donnyboots")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donnychestplate")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donnyhelmet")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("donnyleggings")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 6 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleDonny"), 40, world, pos);
            }
            case 7 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleDonny"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 8 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BOW), 1, 0, 0);
            }
            case 9 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.BOW), Ench.list(world, 50, 49, 48), 8, world, pos);
            }
            case 10 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 100, v5_1);
            }
            case 11 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 12 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 17 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("diamond_button_block"));
            }
            case 18 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 19 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("black_sword")), 1, 0, 0);
            }
            case 20 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 50, world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mic_block"));
            }
            case 22 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 23 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 25 -> {
                ExtraFunctions.tntFix(world, pos, 30, player);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 31 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 32 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 50, 1, 4);
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 36 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 37 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
                ExtraFunctions.chat("GET THE COWS BEFORE OTHERS!", player);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleDonny"), 5, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.NETHER_BRICKS);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("petazahhutt_lucky_block")), 10, 1, 4);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COMMAND_BLOCK_MINECART));
            }
            case 43 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.WOODEN_SWORD), new ItemStack(Items.BONE), new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(Items.DIAMOND_PICKAXE)};
                var v7_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v7_1, 8, pos, v5_1);
            }
            case 44 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
                ExtraFunctions.trollChat(player);
            }
            case 45 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.STONE_AXE), new ItemStack(Items.STONE_HOE), new ItemStack(Items.STONE_PICKAXE), new ItemStack(Items.STONE_SWORD), new ItemStack(Items.DIAMOND_CHESTPLATE), new ItemStack(Items.ACACIA_DOOR)};
                var v7_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v7_1, 8, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 47 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("pop_lucky_block"));
            }
            case 50 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleDonny"), 40, world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
        }
    }

    // ---- little_kelly_lucky_block (LittleKellyMcLuckyBlock) ----
    static void drops_little_kelly_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 3 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 4 -> {
                var v6_1 = Ench.list(world, 16, 18, 20, 17);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SHOVEL), v6_1, 9, world, pos);
                ExtraFunctions.chat(("" + "Someone Just Got " + "\u00a73" + "GOD" + "\u00a7f" + " Shovel"), player);
            }
            case 5 -> {
                ExtraFunctions.summonCowNearby(world, pos, 64, v5_1);
            }
            case 6 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 7 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 9 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 10 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 11 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 12 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 15, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 2, world, pos);
            }
            case 15 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 16 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, v5_1.nextInt(50), world, pos);
            }
            case 17 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 25, world, pos);
            }
            case 19 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 20 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 22 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 23 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 24 -> {
                ExtraFunctions.chat("You May Want To Craft Anything :3", player);
                ExtraFunctions.setOneBlock(world, pos, Blocks.CRAFTING_TABLE);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleKellyMC"), 40, world, pos);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlekellyboots")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlekellychestplate")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlekellyhelmet")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlekellyleggings")));
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 31 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 32 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 50, 1, 4);
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 36 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 37 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
                ExtraFunctions.chat("GET THE COWS BEFORE OTHERS!", player);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleKellyMC"), 15, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.NETHER_BRICKS);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("petazahhutt_lucky_block")), 10, 1, 4);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COMMAND_BLOCK_MINECART));
            }
            case 43 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.WOODEN_SWORD), new ItemStack(Items.BONE), new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(Items.DIAMOND_PICKAXE)};
                var v7_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v7_1, 8, pos, v5_1);
            }
            case 44 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
                ExtraFunctions.trollChat(player);
            }
            case 45 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.STONE_AXE), new ItemStack(Items.STONE_HOE), new ItemStack(Items.STONE_PICKAXE), new ItemStack(Items.STONE_SWORD), new ItemStack(Items.DIAMOND_CHESTPLATE), new ItemStack(Items.ACACIA_DOOR)};
                var v7_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v7_1, 8, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 47 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("pop_lucky_block"));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- little_lizard_gaming_lucky_block (LittleLizardGamingLuckyBlock) ----
    static void drops_little_lizard_gaming_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlelizardboots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlelizardchestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlelizardhelmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlelizardleggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 6 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleLizardGaming"), 34, world, pos);
            }
            case 7 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 8 -> {
                ExtraFunctions.tornadoStruct(world, pos, v5_1);
            }
            case 9 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 12 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.ELDER_GUARDIAN);
                ExtraFunctions.summonMobsNearby(v6_1, 15, world, pos, v5_1);
                
                ExtraFunctions.summonMobsNearby(v6_1, 5, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 17 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 18 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 19 -> {
                var v6_1 = Ench.list(world, 20, 19);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.RED_BED), v6_1, 10, world, pos);
            }
            case 20 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.tntFix(world, pos, 200, player);
            }
            case 22 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 23 -> {
                ExtraFunctions.chat(("" + "\u00a74" + "BEEP BEEP NUKE =WARNING="), player);
                ExtraFunctions.tntNearby(world, pos, 200, player, v5_1);
            }
            case 24 -> {
                ExtraFunctions.orcArmy(world, pos, 5, v5_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 30, world, pos);
            }
            case 26 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleLizardGaming"), 25, world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 35, world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 31 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 32 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 34 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BAKED_POTATO, 50, 1, 10);
                ExtraFunctions.chat("ItS PoTaT RaIn!", player);
            }
            case 36 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.IRON_AXE), 5, 1, 50);
            }
            case 37 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 38 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 8, world, pos);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 41 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LittleLizardGaming"), 40, world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "AlexirCraft"), 50, world, pos, v5_1);
            }
            case 49 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 30, world, pos);
            }
            case 50 -> {
                ExtraFunctions.deathHole(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("littlelizardboots")));
            }
        }
    }

    // ---- little_ropo_lucky_block (LittleRopoLuckyBlock) ----
    static void drops_little_ropo_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 2, 0, 0);
            }
            case 3 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("mic")), 1, 0, 0);
            }
            case 4 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 5 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 7 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 8 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ropoboots")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ropoleggings")));
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 0, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v5_1.nextInt(0) + 1), world, pos);
            }
            case 13 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
                ExtraFunctions.chat(("" + "\u00a71" + "You Should Be Happy It Dint Fell On Ya"), player);
            }
            case 14 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 15 -> {
            }
            case 16 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 17 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 12, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 19 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("logdotzip_sword"), ("" + "\u00a7c" + "LogDotZip's Best Sword"), Ench.byId(world, 20), 7);
            }
            case 20 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 22 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a7a" + "Try To Use This :D"), player);
            }
            case 23 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 5, world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ropochestplate")));
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("ropohelmet")));
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a76" + "I Wonder If You Can Do Anything With This Command Block.."), player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.MELON), 25, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 34 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("thnxcya_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleRopo"), 25, world, pos, v5_1);
            }
            case 37 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LittleRopo"), 15, world, pos, v5_1);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.WITHER), 5, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 15, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BAKED_POTATO), 1, 0, 0);
                ExtraFunctions.chat("Take this for your affords :D", player);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 43 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("rainbow_blade"), "RAINBOW", Ench.byId(world, 16), 6);
            }
            case 44 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 45 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 46 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 40, world, pos);
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 48 -> {
                var v6_1 = Ench.list(world, 6, 18, 3, 19, 48, 21, 20, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_AXE), v6_1, 3, world, pos);
            }
            case 49 -> {
                var v6_1 = Ench.list(world, 6, 18, 3, 48, 21, 20, 16, 32, 2);
                var v7_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HOE), new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_SHOVEL)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v7_1, v6_1, 8, pos, v5_1);
            }
            case 50 -> {
                ExtraFunctions.tpPlayer(player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- youtube_lucky_block (LuckyBlock) ----
    static void drops_youtube_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 15, world, pos, v4_1);
            }
            case 1 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.DIAMOND_BLOCK, 10, 0, 0);
            }
            case 2 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.GOLD_BLOCK, 64, 1, 0);
            }
            case 3 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.COBBLESTONE, 128, 1, 2);
            }
            case 4 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 5 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.APPLE, "Super Apple", Ench.byId(world, 16), 10);
            }
            case 6 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LogDotZip"), 15, world, pos, v4_1);
            }
            case 7 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.MELON_SEEDS, "Seeds?", Ench.byId(world, 20), 20);
            }
            case 8 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 30, pos);
            }
            case 10 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v4_1);
            }
            case 11 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 12 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.RED_BED, 64, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LogDotZip"), 51, world, pos, v4_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "LogDotZip"), 21, world, pos, v4_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v4_1);
            }
            case 16 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 17 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.CAKE, 20, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v4_1);
            }
            case 19 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("black_sword")), 1, 0, 0);
            }
            case 20 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 52, world, pos, v4_1);
            }
            case 21 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mic_block"));
            }
            case 22 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_BOOTS, ("" + "\u00a79" + "Log.zip Not So Lucky Boots"), Ench.byId(world, 2), 30);
            }
            case 23 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_CHESTPLATE, ("" + "\u00a79" + "Log.zip Not So Lucky Chestplate"), Ench.byId(world, 7), 10);
            }
            case 24 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_LEGGINGS, ("" + "\u00a79" + "Log.zip Not So Lucky Leggings"), Ench.byId(world, 3), 6);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_HELMET, ("" + "\u00a79" + "Log.zip Not So Lucky Helmet"), Ench.byId(world, 4), 15);
            }
            case 25 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_HELMET, ("" + "\u00a79" + "Log.zip Not So Lucky Helmet"), Ench.byId(world, 4), 15);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEACON));
            }
            case 27 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BUCKET, 64, 0, 0);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BUCKET, ("" + "You Found Me~!" + "\u00a7b"), Ench.byId(world, 20), 10);
            }
            case 28 -> {
                ExtraFunctions.trollChat(player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 32 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("youtube_block")), 30, 1, 5);
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 34 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_block"));
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 36 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 37 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("gold_button_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 39 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.ENCHANTING_TABLE, 4, 0, 0);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("mic")), 60, 1, 10);
            }
            case 41 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 42 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 43 -> {
                var v5_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.WOODEN_SWORD), new ItemStack(Items.BONE), new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(Items.DIAMOND_PICKAXE)};
                var v6_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v5_1, v6_1, 8, pos, v4_1);
            }
            case 44 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
                ExtraFunctions.trollChat(player);
            }
            case 45 -> {
                var v5_1 = new ItemStack[]{new ItemStack(Items.STONE_AXE), new ItemStack(Items.STONE_HOE), new ItemStack(Items.STONE_PICKAXE), new ItemStack(Items.STONE_SWORD), new ItemStack(Items.DIAMOND_CHESTPLATE), new ItemStack(Items.ACACIA_DOOR)};
                var v6_1 = Ench.list(world, 35, 20, 49, 32, 50, 34, 51, 21);
                ExtraFunctions.addRandomEnchtToRandomItems(world, v5_1, v6_1, 8, pos, v4_1);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 47 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("pop_lucky_block"));
            }
            case 50 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("log_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("log_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("log_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("log_leggings")));
            }
            default -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 52, world, pos, v4_1);
            }
        }
    }

    // ---- max_the_monkey_lucky_block (MaxTheMonkeyLuckyBlock) ----
    static void drops_max_the_monkey_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Frizzleandpop"), 13, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxboots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxchestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxhelmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("maxleggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_PICKAXE));
            }
            case 7 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_PICKAXE), Ench.list(world, 35, 34), 4, world, pos);
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_CHESTPLATE));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEACON));
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.END_PORTAL_FRAME), 8, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "MaxTheMonkey"), 40, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 20 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 22 -> {
                ExtraFunctions.tpPlayer(player);
                ExtraFunctions.chat("Fresh Air :'D", player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 1, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(30) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a76" + "I Wonder If You Can Do Anything With This Command Block.."), player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.MELON), 25, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 34 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("thnxcya_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MaxTheMonkey"), 25, world, pos, v5_1);
            }
            case 37 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MaxTheMonkey"), 15, world, pos, v5_1);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.WITHER), 5, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 15, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BAKED_POTATO), 1, 0, 0);
                ExtraFunctions.chat("Take this for your affords :D", player);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 43 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("rainbow_blade"), "RAINBOW", Ench.byId(world, 16), 6);
            }
            case 44 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 45 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 46 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 40, world, pos);
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 48 -> {
                var v6_1 = Ench.list(world, 6, 18, 3, 19, 48, 21, 20, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_AXE), v6_1, 3, world, pos);
            }
            case 49 -> {
                var v6_1 = Ench.list(world, 6, 18, 3, 48, 21, 20, 16, 32, 2);
                var v7_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HOE), new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Items.DIAMOND_SHOVEL)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v7_1, v6_1, 8, pos, v5_1);
            }
            case 50 -> {
                ExtraFunctions.tpPlayer(player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), (v5_1.nextInt(5) + 1), world, pos);
            }
        }
    }

    // ---- mrcrainer_lucky_block (MrCrainerLuckyBlock) ----
    static void drops_mrcrainer_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.chat("HeeeLLLOO!!! My Crazie Family!... and welcome back to yet another episode", player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "MrCrainer"), 20, world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "MrCrainer"), 10, world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos);
            }
            case 4 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 20, world, pos);
            }
            case 5 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 7 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_boots")), 1, 0, 0);
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_chestplate")), 1, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_leggings")), 1, 0, 0);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_helmet")), 1, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 16 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 17 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
            }
            case 20 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("crainerboots")));
            }
            case 22 -> {
                ExtraFunctions.tpPlayer(player);
                ExtraFunctions.chat("Fresh Air :'D", player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("crainerleggings")));
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("crainerchestplate")));
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 0, 0);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 30 -> {
                ExtraFunctions.tntNearby(world, pos, 500, player, v5_1);
                ExtraFunctions.chat("Only 500 Tnts Are About To Blast", player);
            }
            case 31 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.chat("HeeeLLLOO!!! My Crazie Family!... and welcome back to yet another episode", player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.chat("HeeeLLLOO!!! My Crazie Family!... and welcome back to yet another episode", player);
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_LEGGINGS));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 34 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 35 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DARK_OAK_DOOR);
            }
            case 38 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 39 -> {
                var v6_1 = Ench.list(world, 16, 19, 20);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v6_1, 60, world, pos);
                ExtraFunctions.chat("Someone Just Got A God Hoe", player);
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("crainerhelmet")));
            }
            case 41 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MrCrainer"), 10, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 44 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 45 -> {
                ExtraFunctions.orcArmy(world, pos, 60, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
        }
    }

    // ---- mrwoofless_lucky_block (MrWooflessLuckyBlockLuckyBlock) ----
    static void drops_mrwoofless_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.chat(("" + "\u00a7c" + "Passive Aggression. We win games. With no kills."), player);
            }
            case 1 -> {
                ExtraFunctions.chat("What's going on guys? It is Wednesday, and if it's Wednesday, it is time for Story Time With Taffy! \t", player);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 23, world, pos);
            }
            case 3 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.SOUL_SAND);
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 8 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MrWoofless"), 14, world, pos, v5_1);
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 10 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 20, world, pos);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.EMERALD), 64, 1, 4);
            }
            case 12 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 13 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 14 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.ENDERMITE), 64, world, pos);
            }
            case 15 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_AXE));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 3, world, pos);
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MrWoofless"), 51, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.ARROW), v4_1, 5, world, pos);
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 22 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 23 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 41, world, pos, v5_1);
            }
            case 24 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.FIRE);
            }
            case 25 -> {
                ExtraFunctions.tntFix(world, pos, 30, player);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 31 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 32 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 50, 1, 4);
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 36 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 37 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
                ExtraFunctions.chat("GET THE COWS BEFORE OTHERS", player);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "MrWoofless"), 25, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.NETHER_BRICKS);
            }
            case 41 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModBlocks.block("petazahhutt_lucky_block")), 10, 1, 4);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COMMAND_BLOCK_MINECART));
            }
            case 43 -> {
                ExtraFunctions.tntRain(world, pos, 30, 1, player);
            }
            case 44 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mr_boots")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mr_chestplate")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mr_helmet")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mr_leggings")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.chat(("" + "\u00a7c" + "Passive Aggression. We win games. With no kills."), player);
            }
        }
    }

    // ---- petazahhutt_lucky_block (PetaZahHuttLuckyBlock) ----
    static void drops_petazahhutt_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("peta_boots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("peta_chestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("peta_helmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("peta_leggings")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 9 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GLOWSTONE);
            }
            case 10 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PeteZahHutt"), 15, world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 5, world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.FLOWER_POT), 23, 1, 2);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 14 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 111, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 17 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 21 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 22 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 23 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 24 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 25 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 26 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 27 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.SPONGE);
            }
            case 28 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 29 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("peta_helmet")), 15, 0, 0);
            }
            case 30 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 31 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 32 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HELMET));
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_CHESTPLATE));
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_LEGGINGS));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLDEN_SHOVEL));
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BARRIER));
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.RED_BED);
            }
            case 41 -> {
                ExtraFunctions.chat("Hello Its ME!!", player);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEACON));
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 5, world, pos, v5_1);
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BOOKSHELF);
            }
            case 46 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 25, world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.tntFix(world, pos, 30, player);
            }
            case 49 -> {
                ExtraFunctions.tntNearby(world, pos, 50, player, v5_1);
            }
            case 50 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
        }
    }

    // ---- pinksheep_lucky_block (PinkSheepYTLuckyBlock) ----
    static void drops_pinksheep_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pink_boots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pink_chestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pink_helmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pink_leggings")));
            }
            case 8 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 9 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.coalCheckerboard(world, pos);
            }
            case 11 -> {
            }
            case 12 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 13 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 15 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.QUARTZ_BLOCK);
            }
            case 16 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 500));
            }
            case 17 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 18 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 19 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 20 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 21 -> {
                ExtraFunctions.chat(("" + "\u00a75" + "THE MOD MAKER AND " + player.getName().getString() + " " + "\u00a75" + "ARE PRANKSTER GANGSTER"), player);
            }
            case 22 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 23 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.WHITE_CARPET);
            }
            case 24 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 25, world, pos, v5_1);
            }
            case 25 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 28 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 30 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 55, world, pos, v5_1);
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
                ExtraFunctions.chat("IAM PRNKSTRGNGSTR", player);
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("diamond_button_block"));
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("iron_button_block"));
            }
            case 34 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("exploadingtnt_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.tntNearby(world, pos, 100, player, v5_1);
            }
            case 37 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PinkSheep"), 54, world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 30, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAULDRON);
            }
            case 43 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 23, world, pos, v5_1);
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PinkSheep"), 23, world, pos, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLDEN_APPLE));
            }
            case 47 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 4, world, pos);
            }
            case 48 -> {
                ExtraFunctions.coalCheckerboard(world, pos);
            }
            case 49 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.ICE), 64, 1, 1);
            }
            case 50 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 35, world, pos, v5_1);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
        }
    }

    // ---- pop_lucky_block (PopularMMOLuckyBlock) ----
    static void drops_pop_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 3 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 4 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, 20, world, pos);
            }
            case 5 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, v4_1.nextInt(30), world, pos);
            }
            case 6 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 7 -> {
                var v5_1 = Ench.list(world, 48, 49, 51);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.BOW), v5_1, (v4_1.nextInt(5) + 1), world, pos);
            }
            case 8 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_PICKAXE, "Ore Eater", Ench.byId(world, 35), 20);
            }
            case 9 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_PICKAXE, "Ore Placer", Ench.byId(world, 32), 30);
            }
            case 10 -> {
                var v5_1 = Ench.list(world, 16, 32, 33, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.SHEARS), v5_1, (v4_1.nextInt(15) + 1), world, pos);
            }
            case 11 -> {
                var v5_1 = Ench.list(world, 0, 1, 2, 3, 3, 4, 7);
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_BOOTS), new ItemStack(Items.DIAMOND_CHESTPLATE)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v5_1, 10, pos, v4_1);
            }
            case 12 -> {
                var v5_1 = Ench.list(world, 16, 32, 33, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v5_1, (v4_1.nextInt(15) + 1), world, pos);
            }
            case 13 -> {
                var v5_1 = Ench.list(world, 16, 17, 18, 20, 21, 34, 34, 34);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), v5_1, 10, world, pos);
            }
            case 14 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v4_1.nextInt(10) + 1), world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v4_1);
            }
            case 17 -> {
                ExtraFunctions.chat(("" + "\u00a7b" + "Oh Well"), player);
            }
            case 18 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 19 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 22 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 23 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v4_1);
            }
            case 26 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DIAMOND_BLOCK);
            }
            case 27 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEACON);
            }
            case 28 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.EMERALD_BLOCK, 5, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 34 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEACON);
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 39 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.GOLDEN_APPLE, 64, 1, 30);
            }
            case 40 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.GOLDEN_CARROT, 5, 1, 5);
            }
            case 41 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 42 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 43 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 45 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 51, world, pos, v4_1);
            }
            case 46 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 47 -> {
                ExtraFunctions.tntRain(world, pos, 10, 2, player);
            }
            case 48 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 49 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 25, pos);
            }
            case 50 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 53, world, pos, v4_1);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pop_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pop_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pop_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("pop_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- prestonplayz_lucky_block (PrestonPlayzLuckyBlock) ----
    static void drops_prestonplayz_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 2, 0, 0);
            }
            case 3 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("mic")), 1, 0, 0);
            }
            case 4 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 5 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 7 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 8 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 35, world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 0, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PrestonPlayz"), 35, world, pos, v5_1);
            }
            case 13 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ANVIL);
                ExtraFunctions.chat(("" + "\u00a71" + "You Should Be Happy It Dint Fell On Ya"), player);
            }
            case 14 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 17 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.DIAMOND, 12, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 19 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("logdotzip_sword"), ("" + "\u00a7c" + "LogDotZip's Best Sword"), Ench.byId(world, 20), 7);
            }
            case 20 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 22 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a7a" + "Try To Use This :D"), player);
            }
            case 23 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 5, world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PrestonPlayz"), 5, world, pos, v5_1);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLDEN_APPLE), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(10) + 1), world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos);
            }
            case 33 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 34 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(40) + 1), world, pos);
            }
            case 35 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mic"), "mic", Ench.byId(world, 20), 8);
            }
            case 36 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_BOOTS), v6_1, 8, world, pos);
            }
            case 37 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_LEGGINGS), v6_1, 5, world, pos);
            }
            case 38 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_CHESTPLATE), v6_1, 4, world, pos);
            }
            case 39 -> {
                var v6_1 = Ench.list(world, 20, 6, 1, 0, 5, 4, 3);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_HELMET), v6_1, 6, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), 5, world, pos);
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_boots")));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_chestplate")));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_helmet")));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_leggings")));
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_helmet")));
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_chestplate")));
            }
            case 47 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_leggings")));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("preston_boots")));
            }
            case 49 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 50 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 51 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 52 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 53 -> {
                ExtraFunctions.tntFix(world, pos, 100, player);
            }
            case 54 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 55 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 56 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ssundee_lucky_block"));
            }
            case 57 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ldshadowlady_lucky_block"));
            }
            case 58 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 59 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.WHITE_STAINED_GLASS), 40, 1, 50);
            }
            case 61 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 62 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 63 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.orcArmy(world, pos, 10, v5_1);
            }
            case 65 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 66 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 68 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 69 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 70 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.INFESTED_STONE);
            }
            case 71 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SUGAR_CANE));
            }
            case 72 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.REDSTONE_ORE);
            }
            case 73 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GLOWSTONE);
            }
            case 74 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 75 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
            }
            case 76 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("mic")), v4_1, 4, world, pos);
                ExtraFunctions.chat("Is This God Mic?", player);
            }
            case 77 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.END_PORTAL_FRAME);
            }
            case 78 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GOLD_BLOCK);
            }
            case 79 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.IRON_BLOCK);
            }
            case 80 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COAL_BLOCK);
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 82 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 40, world, pos);
            }
            case 83 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 51, world, pos, v5_1);
            }
            case 84 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 70, world, pos, v5_1);
            }
            case 85 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 86 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 87 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 25, world, pos, v5_1);
            }
            case 88 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.INFESTED_STONE));
            }
            case 89 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("frizzleandpop_lucky_block")));
            }
            case 90 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 51, world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 94 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 95 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.APPLE), 64, 1, 40);
            }
            case 96 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 1, 40);
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.REDSTONE), 120, 0, 0);
            }
            case 98 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 99 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 100 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLD_INGOT));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- sp_lucky_block (SPLuckyBlock) ----
    static void drops_sp_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
            case 1 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos);
            }
            case 4 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 20, world, pos);
            }
            case 5 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 7 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_boots")), 1, 0, 0);
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_chestplate")), 1, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_leggings")), 1, 0, 0);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_helmet")), 1, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 16 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 17 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 25, world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
            }
            case 20 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 22 -> {
                ExtraFunctions.tpPlayer(player);
                ExtraFunctions.chat("Fresh Air :'D", player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 1, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(30) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
                ExtraFunctions.chat(("" + "\u00a76" + "I Wonder If You Can Do Anything With This Command Block.."), player);
            }
            case 29 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.MELON), 25, 0, 0);
            }
            case 31 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.PUMPKIN), 25, 0, 0);
            }
            case 32 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), (v5_1.nextInt(50) + 1), world, pos);
            }
            case 33 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 34 -> {
                var v6_1 = new ItemStack[]{new ItemStack(Items.APPLE), new ItemStack(Items.ARROW), new ItemStack(Items.BAKED_POTATO), new ItemStack(Items.BLAZE_POWDER), new ItemStack(Items.MAP), new ItemStack(Items.DIAMOND_AXE), new ItemStack(Items.DIAMOND_HORSE_ARMOR)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v4_1, 8, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BAKED_POTATO, 50, 1, 10);
                ExtraFunctions.chat("ItS PoTaT RaIn!", player);
            }
            case 36 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.IRON_AXE), 5, 1, 50);
            }
            case 37 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 38 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("logdotzip_sword")), v4_1, 8, world, pos);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 41 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("cap_lucky_block"));
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("jen_lucky_block"));
            }
            case 46 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 20, world, pos);
            }
            case 48 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 50 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sp_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sp_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sp_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sp_leggings")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
        }
    }

    // ---- ssundee_lucky_block (SSundeeLuckyBlock) ----
    static void drops_ssundee_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
            case 1 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 20, world, pos);
            }
            case 4 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 20, world, pos);
            }
            case 5 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 7 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 8 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_boots")), 1, 0, 0);
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_chestplate")), 1, 0, 0);
            }
            case 11 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_leggings")), 1, 0, 0);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("yt_helmet")), 1, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 5, world, pos, v5_1);
            }
            case 14 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 15, world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("devil_sword")), 1, 0, 0);
            }
            case 16 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 1, 0, 0);
            }
            case 17 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
            }
            case 20 -> {
                ExtraFunctions.chat("Something Is Not Right Here....", player);
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 22 -> {
                ExtraFunctions.tpPlayer(player);
                ExtraFunctions.chat("Fresh Air :'D", player);
            }
            case 23 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 1, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(30) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 0, 0);
            }
            case 28 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 0, 0);
            }
            case 29 -> {
                ExtraFunctions.tntRain(world, pos, 50, 0, player);
            }
            case 30 -> {
                ExtraFunctions.tntNearby(world, pos, 500, player, v5_1);
                ExtraFunctions.chat("Only 500 Tnts Are About To Blast", player);
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "SSundee"), 50, world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 34 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 36 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("squid_lucky_block"));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BREWING_STAND);
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.EMERALD_BLOCK, 20, 0, 0);
            }
            case 41 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(6) + 1), world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 20, world, pos);
            }
            case 43 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DIAMOND_BLOCK), 10, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.trollChat(player);
            }
            case 46 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_block"));
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 20, world, pos);
            }
            case 48 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 49 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 50 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("s_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("s_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("s_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("s_leggings")));
            }
            case 55 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "SSundee"), 44, world, pos, v5_1);
            }
            case 56 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 57 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 30, world, pos);
            }
            case 58 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 59 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 60 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 54, world, pos, v5_1);
            }
            case 61 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.OBSIDIAN);
            }
            case 62 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 63 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 64 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 65 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 66 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 68 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 69 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ihascupquake_lucky_block"));
            }
            case 70 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ldshadowlady_lucky_block"));
            }
            case 71 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 11, world, pos, v5_1);
            }
            case 72 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("ant_lucky_block"));
            }
            case 73 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 51, world, pos, v5_1);
            }
            case 74 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 25, world, pos, v5_1);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), (v5_1.nextInt(40) + 1), world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.BAKED_POTATO), v4_1, 1, world, pos);
            }
            case 77 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 78 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 79 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 80 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 60, world, pos);
            }
            case 81 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 82 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 83 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 84 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COOKED_PORKCHOP));
            }
            case 85 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BOW, "BOWWWW", Ench.byId(world, 49), 4);
            }
            case 86 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 87 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.OAK_BOAT), 10, 1, 10);
            }
            case 88 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 89 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 10, pos);
            }
            case 90 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BLAZE_POWDER));
            }
            case 92 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 93 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 94 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 95 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 10, world, pos);
            }
            case 96 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MUSHROOM_STEW), 10, 0, 0);
            }
            case 98 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 99 -> {
                ExtraFunctions.tntFix(world, pos, 40, player);
            }
            case 100 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COMMAND_BLOCK);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
            }
        }
    }

    // ---- scuba_steve_lucky_block (ScubaSteveLuckyBlock) ----
    static void drops_scuba_steve_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ScubaSteve"), 50, world, pos, v5_1);
            }
            case 4 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 5, world, pos, v5_1);
            }
            case 5 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ScubaSteve"), 25, world, pos, v5_1);
            }
            case 6 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 8 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 9 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 10 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("lucky_pressure_plate"));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GHAST_TEAR));
            }
            case 13 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 14 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.EGG), Ench.list(world, 20), 2, world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 2, world, pos);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 17 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v4_1, 10, world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("scubaboots")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("scubachestplate")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("scubahelmet")));
            }
            case 21 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("scubaleggings")));
            }
            case 22 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 23 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 24 -> {
                ExtraFunctions.musicKit(world, pos);
                ExtraFunctions.chat(("" + "\u00a7a" + "Go Listen To Some Music..."), player);
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 26 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 50, world, pos);
            }
            case 27 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 32 -> {
                var v6_1 = Ench.list(world, 6, 18, 3, 19, 48, 21, 20, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_AXE), v6_1, 3, world, pos);
            }
            case 33 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 34 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 35 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("youtube_block")));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.NETHER_STAR));
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.COMMAND_BLOCK));
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.ARROW), 64, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HORSE_ARMOR));
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 42, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 50 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- sharky_lucky_block (SharkyLuckyBlock) ----
    static void drops_sharky_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.tntFix(world, pos, 100, player);
            }
            case 3 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 4 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 5 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 6 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 7 -> {
                var v6_1 = Ench.list(world, 4, 0, 3, 1);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v6_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_chestplate")), v6_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_helmet")), v6_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_leggings")), v6_1, 10, world, pos);
                ExtraFunctions.chat("Congracts On Getting <GOD> Kit", player);
            }
            case 8 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 25, world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 15, world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.DIAMOND_BLOCK, 10, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.MELON_SEEDS, "Seeds?", Ench.byId(world, 20), 20);
            }
            case 14 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 15 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BUCKET, 64, 0, 0);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BUCKET, ("" + "You Found Me~!" + "\u00a7b"), Ench.byId(world, 20), 10);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v5_1);
                ExtraFunctions.chat("Believe It Or Not I Think Its The Most Lucky Drop", player);
            }
            case 17 -> {
                ExtraFunctions.redstoneKit(world, pos);
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEACON);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 19 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 20 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 50, world, pos);
            }
            case 21 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Sharky"), 30, world, pos);
            }
            case 22 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sharkyboots")));
            }
            case 23 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sharkychestplate")));
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sharkyhelmet")));
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sharkyleggings")));
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 28 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 30 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 31 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 32 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.BONE), 50, 1, 4);
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.BEDROCK);
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SADDLE));
            }
            case 35 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 36 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 37 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
                ExtraFunctions.chat("GET THE COWS BEFORE OTHERS GETS!", player);
            }
            case 38 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Sharky"), 45, world, pos, v5_1);
            }
            case 39 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 40 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 41 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Sharky"), 25, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 44 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 45 -> {
                ExtraFunctions.orcArmy(world, pos, 20, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- sky_lucky_block (SkyDoesMinecraftLuckyBlock) ----
    static void drops_sky_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DIAMOND_BLOCK);
            }
            case 3 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.GOLD_INGOT, ("" + "\u00a76" + "Butter"), Ench.byId(world, 19), 10);
            }
            case 4 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 5 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 6 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 7 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 8 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 9 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("pop_lucky_block"));
            }
            case 10 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 11 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, ModItems.item("devil_sword"), 1, 0, 0);
            }
            case 12 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SkyDoesMinecraft"), 5, world, pos);
            }
            case 13 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 14 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.CAKE);
            }
            case 15 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 20 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 100, world, pos, v4_1);
            }
            case 21 -> {
                ExtraFunctions.tntFix(world, pos, 1, player);
            }
            case 22 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos);
            }
            case 23 -> {
                ExtraFunctions.tntNearby(world, pos, 52, player, v4_1);
            }
            case 24 -> {
                ExtraFunctions.mountain(world, pos, v4_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 26 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 27 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 1, pos);
            }
            case 28 -> {
                ExtraFunctions.orcArmy(world, pos, 25, v4_1);
            }
            case 29 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.RED_BED);
            }
            case 30 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v4_1.nextInt(10) + 1), world, pos);
            }
            case 31 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SkyDoesMinecraft"), (v4_1.nextInt(10) + 1), world, pos);
            }
            case 32 -> {
                var v5_1 = Ench.list(world, 16, 19, 17, 18);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), v5_1, 4, world, pos);
            }
            case 33 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 34 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 35 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 36 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 37 -> {
                ExtraFunctions.materialKit(world, pos, v4_1);
            }
            case 38 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 39 -> {
                ExtraFunctions.tntRain(world, pos, 5, 10, player);
            }
            case 40 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "SkyDoesMinecraft"), 35, world, pos, v4_1);
            }
            case 41 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 42 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 43 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 15, world, pos, v4_1);
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 52, world, pos, v4_1);
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.TNT);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 25, world, pos);
            }
            case 48 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.GOLD_BLOCK, 64, 1, 25);
            }
            case 49 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SuperGirlyGamer"), 1, world, pos);
            }
            case 50 -> {
                ExtraFunctions.summonCowNearby(world, pos, 25, v4_1);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sky_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sky_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sky_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("sky_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- stampy_lucky_block (StampyLongHeadLuckyBlock) ----
    static void drops_stampy_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_boots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_chestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_helmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_leggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 6 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 8 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 9 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 10 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.orcArmy(world, pos, 20, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.GOLDEN_APPLE, 15, 1, 5);
            }
            case 13 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.APPLE, 64, 0, 0);
            }
            case 14 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(10) + 1), world, pos);
            }
            case 16 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, v5_1.nextInt(5), world, pos);
            }
            case 17 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 35, world, pos, v5_1);
            }
            case 18 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 20 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 22 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 23 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 24 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("frizzleandpop_lucky_block"));
            }
            case 25 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 26 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 27 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 30, 0, 0);
            }
            case 28 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 29 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_CHESTPLATE));
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HELMET));
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_LEGGINGS));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_BOOTS));
            }
            case 34 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 35 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.DARK_OAK_DOOR);
            }
            case 38 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 39 -> {
                var v6_1 = Ench.list(world, 16, 19, 20);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_HOE), v6_1, 60, world, pos);
                ExtraFunctions.chat("Someone Just Got A God Hoe", player);
            }
            case 40 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 41 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 42 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Stampylonghead"), 25, world, pos, v5_1);
            }
            case 43 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 44 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 45 -> {
                ExtraFunctions.orcArmy(world, pos, 60, v5_1);
            }
            case 46 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_helmet")));
            }
            case 52 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("stampy_boots"), "Boots", Ench.byId(world, 0), 5);
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_chestplate")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_leggings")));
            }
            case 55 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("snow_sword"), "Icy", Ench.byId(world, 17), 10);
            }
            case 56 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("mega_sword"), "MegaKilla", Ench.byId(world, 16), 6);
            }
            case 57 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 58 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 59 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MILK_BUCKET), 50, 1, 2);
                ExtraFunctions.chat("Use these to clean any bad effects you get while opening these lucky blocks", player);
            }
            case 61 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 62 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 5, pos);
            }
            case 63 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Stampylonghead"), 50, world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
                ExtraFunctions.chat("Here, take this one potato (which you cant even plant :v) for your efforts", player);
            }
            case 65 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.POISONOUS_POTATO, "Eat Me!", Ench.byId(world, 19), 50);
            }
            case 66 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 20));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1));
            }
            case 68 -> {
                ExtraFunctions.addRandomEnchtToRandomItems(world, new ItemStack[]{new ItemStack(ModItems.item("stampy_boots")), new ItemStack(ModItems.item("stampy_leggings"))}, v4_1, 5, pos, v5_1);
            }
            case 69 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("stampy_chestplate")), v4_1, 10, world, pos);
            }
            case 70 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 71 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 72 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 73 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 60, world, pos);
            }
            case 74 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 51, world, pos, v5_1);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 20, world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 77 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.END_PORTAL_FRAME);
            }
            case 78 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GOLD_BLOCK);
            }
            case 79 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.IRON_BLOCK);
            }
            case 80 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.COAL_BLOCK);
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 82 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 40, world, pos);
            }
            case 83 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 84 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 35, world, pos, v5_1);
            }
            case 85 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 86 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 87 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 5, world, pos, v5_1);
            }
            case 88 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.INFESTED_STONE));
            }
            case 89 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("frizzleandpop_lucky_block")));
            }
            case 90 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 40, world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 10, world, pos);
            }
            case 94 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 95 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.APPLE), 64, 1, 40);
            }
            case 96 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.BEDROCK), 64, 1, 40);
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.REDSTONE), 120, 0, 0);
            }
            case 98 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.ARROW));
            }
            case 99 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.SPONGE));
            }
            case 100 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLD_INGOT));
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("stampy_boots")));
            }
        }
    }

    // ---- tewity_lucky_block (TewityLuckyBlock) ----
    static void drops_tewity_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 21, 48, 7);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 1 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 5, world, pos, v5_1);
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_boots")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_chestplate")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_helmet")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_leggings")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 11 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 12 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 13 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 14 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 15 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 16 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 17 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 19 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 32, world, pos, v5_1);
            }
            case 20 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("dan_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 22 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 23 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 24 -> {
                ExtraFunctions.summonCowNearby(world, pos, 20, v5_1);
            }
            case 25 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), (v5_1.nextInt(6) + 1), world, pos);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_boots")));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_chestplate")));
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_helmet")));
            }
            case 30 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("tewity_leggings")));
            }
            case 31 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 32 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 34 -> {
                ExtraFunctions.tntRain(world, pos, (v5_1.nextInt(100) + 1), 20, player);
            }
            case 35 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 36, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.COMMAND_BLOCK));
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.ARROW), 64, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HORSE_ARMOR));
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "BajanCanadian"), 42, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 50 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 51 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.IRON_PICKAXE), Ench.list(world, 32, 35), 4, world, pos);
            }
            case 52 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE);
            }
            case 53 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 54 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 25, world, pos, v5_1);
            }
            case 55 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 20, world, pos);
            }
            case 56 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "LogDotZip"), 3, world, pos);
            }
            case 57 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 58 -> {
                ExtraFunctions.tntNearby(world, pos, 100, player, v5_1);
            }
            case 59 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 60 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 61 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 20, world, pos);
            }
            case 62 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 63 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 20, world, pos);
            }
            case 64 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.SKELETON_SKULL);
            }
            case 65 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Frizzleandpop"), 52, world, pos, v5_1);
            }
            case 66 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 67 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 68 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.COMMAND_BLOCK_MINECART));
            }
            case 69 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.LAVA);
            }
            case 70 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLDEN_SWORD));
            }
            case 71 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.STONE_SWORD));
            }
            case 72 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.IRON_SWORD));
            }
            case 73 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 27, world, pos, v5_1);
            }
            case 74 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.GOLD_INGOT), 20, 1, 20);
            }
            case 75 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 700, 20));
            }
            case 76 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 77 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 78 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 79 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 80 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 81 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 82 -> {
                ExtraFunctions.tntFix(world, pos, 70, player);
            }
            case 83 -> {
                ExtraFunctions.towerStruct(world, pos);
            }
            case 84 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.SHEARS));
            }
            case 85 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("levin_sword")), 3, 0, 0);
            }
            case 86 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.EMERALD_BLOCK);
            }
            case 87 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BREWING_STAND);
            }
            case 88 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), (v5_1.nextInt(20) + 1), world, pos);
            }
            case 89 -> {
                ExtraFunctions.trollChat(player);
            }
            case 90 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Tewity"), 20, world, pos, v5_1);
            }
            case 91 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 15, world, pos, v5_1);
            }
            case 92 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.HORSE), 35, world, pos, v5_1);
            }
            case 93 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.ENDERMITE), 70, world, pos);
            }
            case 94 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 50, world, pos, v5_1);
            }
            case 95 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "DanTDM"), 3, world, pos);
            }
            case 96 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SkyDoesMinecraft"), 5, world, pos);
            }
            case 97 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 20, world, pos, v5_1);
            }
            case 98 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BREAD, 20, 0, 0);
            }
            case 99 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 100 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.slimeFort(world, player);
            }
        }
    }

    // ---- thnxcya_lucky_block (ThnxCyaLuckyBlock) ----
    static void drops_thnxcya_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(101)) {
            case 0 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.APPLE));
            }
            case 2 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("ldshadowlady_lucky_block"));
            }
            case 3 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("iron_button_block"));
            }
            case 4 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("diamond_button_block"));
            }
            case 5 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 6 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 7 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 8 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 9 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 10 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 11 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 13 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 14 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 15 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.mountain(world, pos, v5_1);
            }
            case 17 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 18 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 19 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 20 -> {
                ExtraFunctions.parabolaStruct(world, pos);
            }
            case 21 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 22 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 23 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 24 -> {
                ExtraFunctions.saflyTeleportPlayer(world, player);
            }
            case 25 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 26 -> {
                ExtraFunctions.setHoleWithMites(world, player);
            }
            case 27 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("sp_lucky_block"));
            }
            case 28 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 30 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 31 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ThnxCya"), 58, world, pos, v5_1);
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_boots")));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_chestplate")));
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_helmet")));
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_leggings")));
            }
            case 36 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
            }
            case 37 -> {
                ExtraFunctions.tntNearby(world, pos, 200, player, v5_1);
            }
            case 38 -> {
                ExtraFunctions.tntRain(world, pos, 10, 1, player);
            }
            case 39 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 40 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 44 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 45 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 46 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 50, world, pos, v5_1);
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 35, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("black_sword")));
            }
            case 49 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("logdotzip_sword")));
            }
            case 50 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 51 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("levin_sword"), "ThnxCya's Own Sword", Ench.byId(world, 21), 10);
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("snow_sword")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("rainbow_blade")));
            }
            case 55 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 56 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Ghost"), 5, world, pos, v5_1);
            }
            case 57 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.STICKY_PISTON), 10, 1, 10);
            }
            case 58 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("tewity_lucky_block"));
            }
            case 59 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("frizzleandpop_lucky_block"));
            }
            case 60 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.MILK_BUCKET), 50, 1, 2);
            }
            case 61 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 62 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 5, pos);
            }
            case 63 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 25, world, pos, v5_1);
            }
            case 64 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.BAKED_POTATO));
            }
            case 65 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.POISONOUS_POTATO, "Eat Me!", Ench.byId(world, 19), 50);
            }
            case 66 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 20));
            }
            case 67 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1));
            }
            case 68 -> {
                ExtraFunctions.addRandomEnchtToRandomItems(world, new ItemStack[]{new ItemStack(ModItems.item("thnx_helmet")), new ItemStack(ModItems.item("thnx_boots"))}, v4_1, 5, pos, v5_1);
            }
            case 69 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("thnx_chestplate")), v4_1, 10, world, pos);
            }
            case 70 -> {
                ExtraFunctions.endWellStruct(world, pos, v5_1);
            }
            case 71 -> {
                ExtraFunctions.hellWellStructure(world, pos, v5_1);
            }
            case 72 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 73 -> {
                var v6_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v6_1);
                ExtraFunctions.summonMobsOnBreakBlock(v6_1, 60, world, pos);
            }
            case 74 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 15, world, pos, v5_1);
            }
            case 75 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 11, world, pos, v5_1);
            }
            case 76 -> {
                ExtraFunctions.potionKit(world, pos, v5_1);
            }
            case 77 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.DIAMOND_SWORD, "I AM NOT DIAMOND", Ench.byId(world, 16), (v5_1.nextInt(50) + 1));
            }
            case 78 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.BLAZE), 15, world, pos, v5_1);
            }
            case 79 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.ZOMBIE), 5, world, pos, v5_1);
            }
            case 80 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("youtube_lucky_block")));
            }
            case 81 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("alexircraft_lucky_block"));
            }
            case 82 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.WATER);
            }
            case 83 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 84 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 10, world, pos);
            }
            case 85 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_leggings")));
            }
            case 86 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("thnx_boots")));
            }
            case 87 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 60, world, pos);
            }
            case 88 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v5_1);
                ExtraFunctions.chat("KILL THE COW", player);
            }
            case 89 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v5_1);
            }
            case 90 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.TNT), 64, 1, 5);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 91 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 92 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("snow_sword")), v4_1, 5, world, pos);
            }
            case 93 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.RED_BED), Ench.list(world, 16, 19), 4, world, pos);
            }
            case 94 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 95 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 96 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.BEDROCK));
            }
            case 97 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.OBSIDIAN), 64, 1, 50);
            }
            case 98 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "AntVenom"), 1, world, pos);
            }
            case 99 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "JeromeASF"), 35, world, pos, v5_1);
            }
            case 100 -> {
                ExtraFunctions.sandRain(world, player);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
        }
    }

    // ---- tiny_turtle_lucky_block (TinyTurtleLuckyBlock) ----
    static void drops_tiny_turtle_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("nasty_sword")));
            }
            case 2 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "TinyTurtle"), 40, world, pos);
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("turtleboots")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("turtlechestplate")));
            }
            case 9 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("turtlehelmet")));
            }
            case 10 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("turtleleggings")));
            }
            case 11 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 12 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 13 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 14 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 700, v5_1);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 51, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 17 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.CAKE, 20, 0, 0);
            }
            case 18 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 19 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(ModItems.item("black_sword")), 1, 0, 0);
            }
            case 20 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 5, world, pos, v5_1);
            }
            case 21 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mic_block"));
            }
            case 22 -> {
                ExtraFunctions.tntNearby(world, pos, 400, player, v5_1);
            }
            case 23 -> {
                ExtraFunctions.chat(("" + "\u00a7l" + "This One Was Empty"), player);
            }
            case 24 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 5, world, pos);
            }
            case 25 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("devil_sword")));
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("levin_sword")));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 28 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            case 29 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v5_1);
            }
            case 30 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            case 31 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 32 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 33 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v5_1);
            }
            case 34 -> {
                ExtraFunctions.effectPlayer(player, new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 20));
            }
            case 35 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 36 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.WOODEN_SWORD), v4_1, 2, world, pos);
            }
            case 37 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("youtube_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("mic_block"));
            }
            case 39 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "TinyTurtle"), 35, world, pos, v5_1);
            }
            case 40 -> {
                ExtraFunctions.materialKit(world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.DRAGON_EGG));
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.CAKE));
            }
            case 43 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.COMMAND_BLOCK));
            }
            case 44 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.ARROW), 64, 0, 0);
            }
            case 45 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_HORSE_ARMOR));
            }
            case 47 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "TinyTurtle"), 55, world, pos, v5_1);
            }
            case 48 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 49 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENCHANTING_TABLE);
            }
            case 50 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEDROCK);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
        }
    }

    // ---- truemu_lucky_block (TrueMuLuckyBlock) ----
    static void drops_truemu_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(55)) {
            case 0 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 1 -> {
                ExtraFunctions.foodKit(world, pos);
            }
            case 2 -> {
                ExtraFunctions.tntFix(world, pos, 100, player);
            }
            case 3 -> {
                ExtraFunctions.orcArmy(world, pos, 50, v4_1);
            }
            case 4 -> {
                ExtraFunctions.burgerStructOne(world, pos);
            }
            case 5 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Truemu"), 10, world, pos);
            }
            case 6 -> {
                ExtraFunctions.mountainOne(world, pos, v4_1);
            }
            case 7 -> {
                var v5_1 = Ench.list(world, 4, 0, 3, 1);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_boots")), v5_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_chestplate")), v5_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_helmet")), v5_1, 10, world, pos);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("yt_leggings")), v5_1, 10, world, pos);
                ExtraFunctions.chat("Congracts On Getting <GOD> Kit", player);
            }
            case 8 -> {
                var v5_1 = ExtraFunctions.mob(world, EntityType.RABBIT);
                ExtraFunctions.killerBunny(v5_1);
                ExtraFunctions.summonMobsOnBreakBlock(v5_1, 25, world, pos);
            }
            case 9 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 25, world, pos, v4_1);
            }
            case 10 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 11 -> {
                ExtraFunctions.potionKit(world, pos, v4_1);
            }
            case 12 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.DIAMOND_BLOCK, 10, 0, 0);
            }
            case 13 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.MELON_SEEDS, "Seeds?", Ench.byId(world, 20), 20);
            }
            case 14 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, Blocks.DRAGON_EGG);
            }
            case 15 -> {
                ExtraFunctions.summonItemWithLoop(world, pos, Items.BUCKET, 64, 0, 0);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.BUCKET, ("" + "You Found Me~!" + "\u00a7b"), Ench.byId(world, 20), 10);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 50, v4_1);
                ExtraFunctions.chat("Believe It Or Not I Think Its The Most Lucky Drop", player);
            }
            case 17 -> {
                ExtraFunctions.redstoneKit(world, pos);
                ExtraFunctions.setOneBlock(world, pos, Blocks.BEACON);
            }
            case 18 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "SerialPlayer"), 10, world, pos);
            }
            case 19 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 20 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "CaptainSparklez"), 50, world, pos);
            }
            case 21 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1), 30, 0, 0);
            }
            case 22 -> {
                ExtraFunctions.lookUp(world, player);
            }
            case 23 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, v4_1.nextBoolean());
            }
            case 24 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 25 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.BARRIER);
                ExtraFunctions.chat("Its Barrier", player);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 27 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), (v4_1.nextInt(25) + 1), world, pos);
            }
            case 28 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Truemu"), 25, world, pos, v4_1);
            }
            case 29 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "Ghost"), 50, world, pos);
            }
            case 30 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 25, world, pos);
            }
            case 31 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 32 -> {
                ExtraFunctions.chat("Ths r lky blks", player);
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 33 -> {
                ExtraFunctions.hellWellStructure(world, pos, v4_1);
            }
            case 34 -> {
                ExtraFunctions.endWellStruct(world, pos, v4_1);
            }
            case 35 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.SKELETON), 25, world, pos, v4_1);
            }
            case 36 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 15, world, pos, v4_1);
            }
            case 37 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 38 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 39 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v4_1);
            }
            case 40 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAKE);
            }
            case 41 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PopularMMO"), 5, world, pos, v4_1);
            }
            case 42 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.DRAGON_EGG), 50, 1, 5);
                ExtraFunctions.chat("How Are You Going To Train These Many Dragons?", player);
            }
            case 43 -> {
                var v5_1 = Ench.list(world, 16, 32, 33, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.SHEARS), v5_1, (v4_1.nextInt(15) + 1), world, pos);
            }
            case 44 -> {
                var v5_1 = Ench.list(world, 0, 1, 2, 3, 3, 4, 7);
                var v6_1 = new ItemStack[]{new ItemStack(Items.DIAMOND_BOOTS), new ItemStack(Items.DIAMOND_CHESTPLATE)};
                ExtraFunctions.addRandomEnchtToRandomItems(world, v6_1, v5_1, 10, pos, v4_1);
            }
            case 45 -> {
                var v5_1 = Ench.list(world, 16, 32, 33, 16);
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v5_1, (v4_1.nextInt(15) + 1), world, pos);
            }
            case 46 -> {
                var v5_1 = Ench.list(world, 16, 17, 18, 20, 21, 34, 34, 34);
                ExtraFunctions.addEnchantsMany(new ItemStack(ModItems.item("devil_sword")), v5_1, 10, world, pos);
            }
            case 47 -> {
                ExtraFunctions.summonBlockWithLoop(world, pos, Blocks.EMERALD_BLOCK, 5, 0, 0);
            }
            case 48 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, ExtraFunctions.stack(Items.GOLDEN_APPLE, 1, 1), 15, 0, 0);
            }
            case 49 -> {
                ExtraFunctions.tntFix(world, pos, 50, player);
            }
            case 50 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 35, world, pos, v4_1);
            }
            case 51 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("true_boots")));
            }
            case 52 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("true_chestplate")));
            }
            case 53 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("true_helmet")));
            }
            case 54 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("true_leggings")));
            }
            default -> {
                ExtraFunctions.lookUp(world, player);
            }
        }
    }

    // ---- vikkstar123_lucky_block (Vikkstar123LuckyBlock) ----
    static void drops_vikkstar123_lucky_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = Ench.list(world, 50, 19, 48, 7, 21);
        var v5_1 = new Random();
        switch (v5_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 1 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 2 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 3 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 4 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("vik_boots")));
            }
            case 5 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("vik_chestplate")));
            }
            case 6 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("vik_helmet")));
            }
            case 7 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("vik_leggings")));
            }
            case 8 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mega_sword")));
            }
            case 9 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.GLOWSTONE);
            }
            case 10 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "PeteZahHutt"), 25, world, pos, v5_1);
            }
            case 11 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.IRON_GOLEM), 15, world, pos, v5_1);
            }
            case 12 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.FLOWER_POT), 23, 1, 2);
            }
            case 13 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 14 -> {
                ExtraFunctions.holeDeathTrap(world, pos);
            }
            case 15 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.CREEPER), 70, world, pos, v5_1);
            }
            case 16 -> {
                ExtraFunctions.summonCowNearby(world, pos, 10, v5_1);
            }
            case 17 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 19 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 20 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 21 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 22 -> {
                ExtraFunctions.flyingIsle(world, pos);
            }
            case 23 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 24 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v5_1);
            }
            case 25 -> {
                ExtraFunctions.mountainOne(world, pos, v5_1);
            }
            case 26 -> {
                ExtraFunctions.setTntWithBlock(world, pos, v5_1);
            }
            case 27 -> {
                ExtraFunctions.toVoid(world, pos);
            }
            case 28 -> {
                ExtraFunctions.randomSixtyFourTower(world, pos, v5_1);
            }
            case 29 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("m_sword")));
            }
            case 30 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "ExplodingTNT"), 50, world, pos, v5_1);
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("mic")));
            }
            case 32 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("diamond_button_block"));
            }
            case 33 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("iron_button_block"));
            }
            case 34 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("gold_button_block"));
            }
            case 35 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("exploadingtnt_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.tntNearby(world, pos, 100, player, v5_1);
            }
            case 37 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("battle_axe")));
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 40 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Vikkstar123"), 50, world, pos, v5_1);
            }
            case 41 -> {
                ExtraFunctions.tntPlaceNearby(world, pos, 30, v5_1);
            }
            case 42 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.CAULDRON);
            }
            case 43 -> {
                ExtraFunctions.summonCowNearby(world, pos, 40, v5_1);
            }
            case 44 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.mob(world, EntityType.GUARDIAN), 5, world, pos, v5_1);
            }
            case 45 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.youtuberMob(world, "ISquid"), 150, world, pos);
            }
            case 46 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.GOLDEN_APPLE));
            }
            case 47 -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 4, world, pos);
            }
            case 48 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.WATER);
            }
            case 49 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Blocks.ICE), 64, 1, 1);
            }
            case 50 -> {
                ExtraFunctions.summonMobsNearby(ExtraFunctions.youtuberMob(world, "Vikkstar123"), 31, world, pos, v5_1);
            }
            default -> {
                ExtraFunctions.addEnchantsMany(new ItemStack(Items.DIAMOND_SWORD), v4_1, 5, world, pos);
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
        }
    }

    // ---- youtube_block (YoutubeBlock) ----
    static void drops_youtube_block(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        var v4_1 = new Random();
        switch (v4_1.nextInt(46)) {
            case 0 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("youtube_lucky_block"));
            }
            case 1 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("ant_lucky_block"));
            }
            case 2 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("cap_lucky_block"));
            }
            case 3 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("dan_lucky_block"));
            }
            case 4 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("jen_lucky_block"));
            }
            case 5 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("squid_lucky_block"));
            }
            case 6 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("pop_lucky_block"));
            }
            case 7 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("sp_lucky_block"));
            }
            case 8 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("sky_lucky_block"));
            }
            case 9 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("alexircraft_lucky_block"));
            }
            case 10 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("bajancanadian_lucky_block"));
            }
            case 11 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("frizzleandpop_lucky_block"));
            }
            case 12 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("jeromeasf_lucky_block"));
            }
            case 13 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("tewity_lucky_block"));
            }
            case 14 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("truemu_lucky_block"));
            }
            case 15 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("ihascupquake_lucky_block"));
            }
            case 16 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("ldshadowlady_lucky_block"));
            }
            case 17 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("prestonplayz_lucky_block"));
            }
            case 18 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("ssundee_lucky_block"));
            }
            case 19 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("stampy_lucky_block"));
            }
            case 20 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("thnxcya_lucky_block"));
            }
            case 21 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("exploadingtnt_lucky_block"));
            }
            case 22 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("lachlan_lucky_block"));
            }
            case 23 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mrwoofless_lucky_block"));
            }
            case 24 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("petazahhutt_lucky_block"));
            }
            case 25 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("pinksheep_lucky_block"));
            }
            case 26 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("vikkstar123_lucky_block"));
            }
            case 27 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("baby_duck_lucky_block"));
            }
            case 28 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("baby_leah_lucky_block"));
            }
            case 29 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("baby_max_lucky_block"));
            }
            case 30 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("cassie_the_cat_lucky_block"));
            }
            case 31 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("donut_the_dog_lucky_block"));
            }
            case 32 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("evil_little_kelly_lucky_block"));
            }
            case 33 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_ally_lucky_block"));
            }
            case 34 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_carly_lucky_block"));
            }
            case 35 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_donny_lucky_block"));
            }
            case 36 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_kelly_lucky_block"));
            }
            case 37 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_lizard_gaming_lucky_block"));
            }
            case 38 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("max_the_monkey_lucky_block"));
            }
            case 39 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("sharky_lucky_block"));
            }
            case 40 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("tiny_turtle_lucky_block"));
            }
            case 41 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("aphmau_lucky_block"));
            }
            case 42 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_angel_lucky_block"));
            }
            case 43 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("scuba_steve_lucky_block"));
            }
            case 44 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("little_ropo_lucky_block"));
            }
            case 45 -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("mrcrainer_lucky_block"));
            }
            default -> {
                ExtraFunctions.summonBlockAsDrop(pos, world, ModBlocks.block("gold_button_block"));
            }
        }
    }

    // ---- lucky_pressure_plate (LuckyPressurePlate) ----
    static void drops_lucky_pressure_plate(ServerLevel world, BlockPos pos, Player player, Block thisBlock) {
        ExtraFunctions.setOneBlock(world, pos, Blocks.AIR);
        var v3_1 = new Random();
        switch (v3_1.nextInt(51)) {
            case 0 -> {
                ExtraFunctions.materialKit(world, pos, v3_1);
            }
            case 1 -> {
                ExtraFunctions.deathHole(world, player);
            }
            case 2 -> {
                ExtraFunctions.anvilRain(world, pos);
            }
            case 3 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, false);
            }
            case 4 -> {
                ExtraFunctions.trollDiamondTrapWithChanceOfNotTroll(world, pos, true);
            }
            case 5 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            case 6 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 21, pos);
            }
            case 7 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 8 -> {
                ExtraFunctions.tpPlayer(player);
            }
            case 9 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.DIAMOND), 40, 1, 4);
            }
            case 10 -> {
                ExtraFunctions.summonItemStackWithLoop(world, pos, new ItemStack(Items.EMERALD), 15, 1, 6);
            }
            case 11 -> {
                ExtraFunctions.setOneBlock(world, pos, ModBlocks.block("baby_duck_lucky_block"));
            }
            case 12 -> {
                ExtraFunctions.flyingIsle(world, pos);
                ExtraFunctions.chat("Look Up ^", player);
            }
            case 13 -> {
                ExtraFunctions.setOneBlock(world, BlockPos.containing(pos.getX(), (pos.getY() + 2), pos.getZ()), Blocks.LAVA);
            }
            case 14 -> {
                ExtraFunctions.burgerStruct(world, pos);
            }
            case 15 -> {
                ExtraFunctions.tntNearby(world, pos, 150, player, v3_1);
            }
            case 16 -> {
                ExtraFunctions.musicKit(world, pos);
            }
            case 17 -> {
                ExtraFunctions.luckyBlockTower(world, pos);
            }
            case 18 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.FLINT_AND_STEEL));
            }
            case 19 -> {
                ExtraFunctions.summonTammedWolfs(world, player, 21, pos);
            }
            case 20 -> {
                ExtraFunctions.obsidianCageStruct(world, player);
            }
            case 21 -> {
                ExtraFunctions.sandRain(world, player);
            }
            case 22 -> {
                ExtraFunctions.tntFix(world, pos, 5, player);
            }
            case 23 -> {
                ExtraFunctions.chat("DONT EAT ME! I BEG! :3", player);
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, Items.GOLDEN_APPLE, "apule", Ench.byId(world, 20), 60);
            }
            case 24 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ExtraFunctions.randomBlock()));
            }
            case 25 -> {
                ExtraFunctions.slimeFort(world, player);
            }
            case 26 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_AXE));
            }
            case 27 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_PICKAXE));
            }
            case 28 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Items.DIAMOND_SWORD));
            }
            case 29 -> {
                ExtraFunctions.summonEnchantedItemAsDrop(world, pos, ModItems.item("rainbow_blade"), "Rainbow", Ench.byId(world, 16), 10);
            }
            case 30 -> {
                ExtraFunctions.potionKit(world, pos, v3_1);
            }
            case 31 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_boots")));
            }
            case 32 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_sword")));
            }
            case 33 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_chestplate")));
            }
            case 34 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_helmet")));
            }
            case 35 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModItems.item("yt_leggings")));
            }
            case 36 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("iron_button_block")));
            }
            case 37 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("gold_button_block")));
            }
            case 38 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(ModBlocks.block("diamond_button_block")));
            }
            case 39 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.WITHER), 1, world, pos);
            }
            case 40 -> {
                ExtraFunctions.luckyBlockBox(world, pos, v3_1);
            }
            case 41 -> {
                ExtraFunctions.summonLuckyMobs(world, 5, pos);
            }
            case 42 -> {
                ExtraFunctions.summonItemAsDrop(pos, world, new ItemStack(Blocks.WHEAT));
            }
            case 43 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.JACK_O_LANTERN);
            }
            case 44 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.END_PORTAL);
            }
            case 45 -> {
                ExtraFunctions.setOneBlock(world, pos, Blocks.ENDER_CHEST);
            }
            case 46 -> {
                ExtraFunctions.tpPlayerInGround(player);
            }
            case 47 -> {
                ExtraFunctions.orcArmy(world, pos, 25, v3_1);
            }
            case 48 -> {
                ExtraFunctions.redstoneKit(world, pos);
            }
            case 49 -> {
                ExtraFunctions.summonMobsOnBreakBlock(ExtraFunctions.mob(world, EntityType.GHAST), 25, world, pos);
            }
            case 50 -> {
                ExtraFunctions.fireCamp(world, player);
            }
            default -> {
                ExtraFunctions.chat("EMPTY", player);
                ExtraFunctions.materialKit(world, pos, v3_1);
            }
        }
    }
}
