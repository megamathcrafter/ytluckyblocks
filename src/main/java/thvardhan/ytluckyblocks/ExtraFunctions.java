package thvardhan.ytluckyblocks;

import java.util.List;
import java.util.Random;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Ports of the helper methods from the 1.9.4 mod's ExtraFunctions class.
 * Item/drop helpers follow the original code closely. The big structures (towers, wells, mountains...) are
 * RECREATED from the block types and sizes found in the original, so their exact shape may differ.
 */
@SuppressWarnings("unused")
public final class ExtraFunctions {
    private ExtraFunctions() {}

    private static final Random R = new Random();

    // ------------------------------------------------------------------ basics
    private static void put(ServerLevel w, int x, int y, int z, Block b) {
        w.setBlock(new BlockPos(x, y, z), b.defaultBlockState(), 2);
    }

    private static void fill(ServerLevel w, int x1, int y1, int z1, int x2, int y2, int z2, Block b) {
        for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++)
            for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++)
                for (int z = Math.min(z1, z2); z <= Math.max(z1, z2); z++)
                    put(w, x, y, z, b);
    }

    private static void hollowBox(ServerLevel w, int x1, int y1, int z1, int x2, int y2, int z2, Block wall) {
        fill(w, x1, y1, z1, x2, y2, z2, wall);
        fill(w, x1 + 1, y1 + 1, z1 + 1, x2 - 1, y2 - 1, z2 - 1, Blocks.AIR);
    }

    private static int surfaceY(ServerLevel w, int x, int z) {
        return w.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
    }

    public static void setOneBlock(ServerLevel w, BlockPos pos, Block b) {
        w.setBlock(pos, b.defaultBlockState(), 2);
    }

    public static void chat(String message, Player player) {
        player.sendSystemMessage(Component.literal(message));
    }

    public static void trollChat(Player player) {
        chat("\u00a79It Was A Troll... Or Maybe....", player);
    }

    public static void effectPlayer(Player player, MobEffectInstance effect) {
        player.addEffect(effect);
    }

    public static void noop(Object o) {}

    public static void named(ItemStack stack, String name) {
        stack.set(DataComponents.CUSTOM_NAME, Component.literal(name));
    }

    /** Old item "damage"/metadata values mapped to the separate items they became after 1.13. */
    public static ItemStack stack(ItemLike item, int count, int meta) {
        Item i = item.asItem();
        if (i == Items.GOLDEN_APPLE && meta == 1) return new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, count);
        if (i == Items.INK_SAC) {
            Item[] dyes = {Items.INK_SAC, Items.RED_DYE, Items.GREEN_DYE, Items.COCOA_BEANS, Items.LAPIS_LAZULI, Items.PURPLE_DYE,
                Items.CYAN_DYE, Items.LIGHT_GRAY_DYE, Items.GRAY_DYE, Items.PINK_DYE, Items.LIME_DYE, Items.YELLOW_DYE,
                Items.LIGHT_BLUE_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.BONE_MEAL};
            return new ItemStack(dyes[Math.floorMod(meta, 16)], count);
        }
        if (i == Items.SKELETON_SKULL) {
            Item[] heads = {Items.SKELETON_SKULL, Items.WITHER_SKELETON_SKULL, Items.ZOMBIE_HEAD, Items.PLAYER_HEAD, Items.CREEPER_HEAD};
            return new ItemStack(heads[Math.floorMod(meta, 5)], count);
        }
        if (i == Blocks.WHITE_WOOL.asItem()) {
            Block[] wool = {Blocks.WHITE_WOOL, Blocks.ORANGE_WOOL, Blocks.MAGENTA_WOOL, Blocks.LIGHT_BLUE_WOOL, Blocks.YELLOW_WOOL,
                Blocks.LIME_WOOL, Blocks.PINK_WOOL, Blocks.GRAY_WOOL, Blocks.LIGHT_GRAY_WOOL, Blocks.CYAN_WOOL, Blocks.PURPLE_WOOL,
                Blocks.BLUE_WOOL, Blocks.BROWN_WOOL, Blocks.GREEN_WOOL, Blocks.RED_WOOL, Blocks.BLACK_WOOL};
            return new ItemStack(wool[Math.floorMod(meta, 16)], count);
        }
        return new ItemStack(item, count);
    }

    // ------------------------------------------------------------------ item drops
    public static void summonItemAsDrop(BlockPos pos, ServerLevel w, ItemStack stack) {
        double x = pos.getX() + 0.5 + (R.nextDouble() - 0.5) * 0.5;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5 + (R.nextDouble() - 0.5) * 0.5;
        ItemEntity e = new ItemEntity(w, x, y, z, stack);
        e.setDefaultPickUpDelay();
        w.addFreshEntity(e);
    }

    public static void summonBlockAsDrop(BlockPos pos, ServerLevel w, Block block) {
        summonItemAsDrop(pos, w, new ItemStack(block));
    }

    private static void loopDrop(ServerLevel w, BlockPos pos, ItemStack stack, int count, int mode, int offset) {
        for (int i = 0; i < count; i++) {
            double x = pos.getX() + 0.5 + (R.nextDouble() - 0.5) * 0.5;
            double y = (mode == 1 ? pos.getY() + i + offset : pos.getY() + 0.5 + offset);
            double z = pos.getZ() + 0.5 + (R.nextDouble() - 0.5) * 0.5;
            ItemEntity e = new ItemEntity(w, x, y, z, stack.copy());
            e.setDefaultPickUpDelay();
            w.addFreshEntity(e);
        }
    }

    public static void summonItemWithLoop(ServerLevel w, BlockPos pos, Item item, int count, int mode, int offset) {
        loopDrop(w, pos, new ItemStack(item), count, mode, offset);
    }

    public static void summonBlockWithLoop(ServerLevel w, BlockPos pos, Block block, int count, int mode, int offset) {
        loopDrop(w, pos, new ItemStack(block), count, mode, offset);
    }

    public static void summonItemStackWithLoop(ServerLevel w, BlockPos pos, ItemStack stack, int count, int mode, int offset) {
        loopDrop(w, pos, stack, count, mode, offset);
    }

    public static void summonEnchantedItemAsDrop(ServerLevel w, BlockPos pos, Item item, String name,
                                                 Holder<Enchantment> ench, int level) {
        ItemStack s = new ItemStack(item);
        s.enchant(ench, level);
        named(s, name);
        summonItemAsDrop(pos, w, s);
    }

    public static void addEnchantsMany(ItemStack stack, List<Holder<Enchantment>> enchs, int level, ServerLevel w, BlockPos pos) {
        for (Holder<Enchantment> e : enchs) stack.enchant(e, level);
        summonItemAsDrop(pos, w, stack);
    }

    public static void addRandomEnchtToRandomItems(ServerLevel w, ItemStack[] items, List<Holder<Enchantment>> enchs,
                                                   int n, BlockPos pos, Random r) {
        for (int i = 0; i < n; i++) {
            ItemStack s = items[r.nextInt(items.length)].copy();
            s.enchant(enchs.get(r.nextInt(enchs.size())), 1 + r.nextInt(5));
            summonItemStackWithLoop(w, pos, s, 1, 0, 0);
        }
    }

    public static void foodKit(ServerLevel w, BlockPos pos) {
        summonBlockAsDrop(pos, w, Blocks.CAKE);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.GOLDEN_APPLE), 10, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.BREAD), 30, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.APPLE), 16, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.COOKED_BEEF), 34, 0, 0);
    }

    public static void materialKit(ServerLevel w, BlockPos pos, Random r) {
        Item[] mats = {Items.DIAMOND, Items.GOLD_INGOT, Items.IRON_INGOT, Items.EMERALD, Items.COAL, Items.BLAZE_POWDER};
        int[] max = {15, 30, 50, 10, 50, 10};
        for (int i = 0; i < mats.length; i++)
            summonItemStackWithLoop(w, pos, new ItemStack(mats[i], 1 + r.nextInt(max[i])), 1, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.CHEST_MINECART), 1 + r.nextInt(3), 0, 0);
    }

    public static void potionKit(ServerLevel w, BlockPos pos, Random r) {
        Item[] ing = {Items.ENDER_PEARL, Items.ENDER_EYE, Items.MAGMA_CREAM, Items.BREWING_STAND, Items.FERMENTED_SPIDER_EYE,
            Items.GLISTERING_MELON_SLICE, Items.GOLD_NUGGET, Items.SPIDER_EYE, Items.NETHER_WART, Items.GLASS_BOTTLE, Items.BLAZE_ROD};
        for (Item i : ing) summonItemStackWithLoop(w, pos, new ItemStack(i, 1 + r.nextInt(16)), 1, 0, 0);
    }

    public static void redstoneKit(ServerLevel w, BlockPos pos) {
        summonItemStackWithLoop(w, pos, new ItemStack(Items.REDSTONE, 64), 1, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.STICKY_PISTON, 20), 1, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.SLIME_BALL, 40), 1, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.REPEATER, 10), 1, 0, 0);
    }

    public static void musicKit(ServerLevel w, BlockPos pos) {
        summonItemStackWithLoop(w, pos, new ItemStack(Items.JUKEBOX, 2), 1, 0, 0);
        summonItemStackWithLoop(w, pos, new ItemStack(Items.NOTE_BLOCK, 16), 1, 0, 0);
        Item[] discs = {Items.MUSIC_DISC_13, Items.MUSIC_DISC_CAT, Items.MUSIC_DISC_BLOCKS, Items.MUSIC_DISC_CHIRP, Items.MUSIC_DISC_FAR,
            Items.MUSIC_DISC_MALL, Items.MUSIC_DISC_MELLOHI, Items.MUSIC_DISC_STAL, Items.MUSIC_DISC_STRAD, Items.MUSIC_DISC_WARD,
            Items.MUSIC_DISC_11, Items.MUSIC_DISC_WAIT};
        for (Item d : discs) summonItemAsDrop(pos, w, new ItemStack(d));
        summonItemStackWithLoop(w, pos, new ItemStack(Items.STICK, 16), 1, 0, 0);
    }

    /** The exact list of lucky blocks the original used for "random lucky block" drops. */
    private static final String[] RANDOM_BLOCKS = {
        "alexircraft_lucky_block",
        "ant_lucky_block",
        "bajancanadian_lucky_block",
        "cap_lucky_block",
        "dan_lucky_block",
        "exploadingtnt_lucky_block",
        "frizzleandpop_lucky_block",
        "jen_lucky_block",
        "squid_lucky_block",
        "ihascupquake_lucky_block",
        "jeromeasf_lucky_block",
        "lachlan_lucky_block",
        "ldshadowlady_lucky_block",
        "youtube_lucky_block",
        "vikkstar123_lucky_block",
        "truemu_lucky_block",
        "thnxcya_lucky_block",
        "tewity_lucky_block",
        "stampy_lucky_block",
        "ssundee_lucky_block",
        "sky_lucky_block",
        "sp_lucky_block",
        "prestonplayz_lucky_block",
        "mrwoofless_lucky_block",
        "petazahhutt_lucky_block",
        "pinksheep_lucky_block",
        "pop_lucky_block",
        "baby_duck_lucky_block",
        "baby_leah_lucky_block",
        "baby_max_lucky_block",
        "donut_the_dog_lucky_block",
        "evil_little_kelly_lucky_block",
        "little_ally_lucky_block",
        "little_carly_lucky_block",
        "little_donny_lucky_block",
        "little_kelly_lucky_block",
        "little_lizard_gaming_lucky_block",
        "max_the_monkey_lucky_block",
        "sharky_lucky_block",
        "tiny_turtle_lucky_block",
        "aphmau_lucky_block",
        "scuba_steve_lucky_block",
        "little_ropo_lucky_block",
        "mrcrainer_lucky_block",
        "little_angel_lucky_block"
    };

    public static Block randomLuckyBlock(Random r) {
        return ModBlocks.block(RANDOM_BLOCKS[r.nextInt(RANDOM_BLOCKS.length)]);
    }

    public static Item randomBlock() {
        return randomLuckyBlock(R).asItem();
    }

    public static void summonLuckyMobs(ServerLevel w, int count, BlockPos pos) {
        for (int i = 0; i < count; i++) {
            Entity e = YTMobs.create(w, "LuckyMob");
            if (e == null) continue;
            e.moveTo(pos.getX(), pos.getY(), pos.getZ());
            w.addFreshEntity(e);
        }
    }

    public static void tornadoStruct(ServerLevel w, BlockPos pos, Random r) {
        int n = 5 + r.nextInt(6);
        for (int i = 0; i < n; i++) summonBlockAsDrop(pos, w, randomLuckyBlock(r));
    }

    // ------------------------------------------------------------------ mobs
    public static Entity mob(ServerLevel w, EntityType<?> type) {
        return type.create(w);
    }

    /** One of the old custom YouTuber mobs, by its old class name without "Entity" (e.g. "DanTDM"). */
    public static Entity youtuberMob(ServerLevel w, String name) {
        Entity e = YTMobs.create(w, name);
        return e != null ? e : EntityType.ZOMBIE.create(w);
    }

    public static void killerBunny(Entity e) {
        if (e instanceof Rabbit r) r.setVariant(Rabbit.Variant.EVIL);
    }

    private static Entity cloneMob(Entity t, ServerLevel w) {
        if (t == null) return null;
        Entity e = t.getType().create(w);
        if (e == null) return null;
        if (t.hasCustomName()) {
            e.setCustomName(t.getCustomName());
            e.setCustomNameVisible(true);
        }
        if (t instanceof Rabbit tr && e instanceof Rabbit er) er.setVariant(tr.getVariant());
        return e;
    }

    public static void summonMobsOnBreakBlock(Entity template, int count, ServerLevel w, BlockPos pos) {
        for (int i = 0; i < count; i++) {
            Entity e = cloneMob(template, w);
            if (e == null) continue;
            e.moveTo(pos.getX() + 0.5 + (R.nextDouble() - 0.5) * 2, pos.getY(), pos.getZ() + 0.5 + (R.nextDouble() - 0.5) * 2,
                R.nextFloat() * 360F, 0F);
            w.addFreshEntity(e);
        }
    }

    public static void summonMobsNearby(Entity template, int count, ServerLevel w, BlockPos pos, Random r) {
        for (int i = 0; i < count; i++) {
            Entity e = cloneMob(template, w);
            if (e == null) continue;
            int x = pos.getX() + r.nextInt(30) - 15, z = pos.getZ() + r.nextInt(30) - 15;
            e.moveTo(x + 0.5, surfaceY(w, x, z), z + 0.5, r.nextFloat() * 360F, 0F);
            w.addFreshEntity(e);
        }
    }

    public static void summonCowNearby(ServerLevel w, BlockPos pos, int count, Random r) {
        for (int i = 0; i < count; i++) {
            Cow cow = EntityType.COW.create(w);
            if (cow == null) continue;
            int x = pos.getX() + r.nextInt(30) - 15, z = pos.getZ() + r.nextInt(30) - 15;
            cow.moveTo(x + 0.5, surfaceY(w, x, z), z + 0.5, r.nextFloat() * 360F, 0F);
            cow.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_APPLE));
            cow.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.GOLD_INGOT));
            cow.setDropChance(EquipmentSlot.MAINHAND, 1.0F);
            cow.setDropChance(EquipmentSlot.HEAD, 1.0F);
            w.addFreshEntity(cow);
        }
    }

    public static void summonTammedWolfs(ServerLevel w, Player player, int count, BlockPos pos) {
        for (int i = 0; i < count; i++) {
            Wolf wolf = EntityType.WOLF.create(w);
            if (wolf == null) continue;
            wolf.moveTo(pos.getX() + 0.5 + (R.nextDouble() - 0.5) * 3, pos.getY(), pos.getZ() + 0.5 + (R.nextDouble() - 0.5) * 3, 0F, 0F);
            wolf.tame(player);
            w.addFreshEntity(wolf);
        }
    }

    public static void orcArmy(ServerLevel w, BlockPos pos, int count, Random r) {
        Item[] weapons = {Items.DIAMOND_SWORD, Items.GOLDEN_SWORD, Items.STONE_AXE, Items.IRON_SWORD, ModItems.item("devil_sword")};
        for (int i = 0; i < count; i++) {
            Zombie z = EntityType.ZOMBIE.create(w);
            if (z == null) continue;
            int x = pos.getX() + r.nextInt(20) - 10, zz = pos.getZ() + r.nextInt(20) - 10;
            z.moveTo(x + 0.5, surfaceY(w, x, zz), zz + 0.5, r.nextFloat() * 360F, 0F);
            z.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ModItems.item("yt_helmet")));
            z.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(weapons[r.nextInt(weapons.length)]));
            w.addFreshEntity(z);
        }
    }

    // ------------------------------------------------------------------ player tricks
    private static void moveTo(Player p, double x, double y, double z) {
        if (p instanceof ServerPlayer sp) sp.connection.teleport(x, y, z, sp.getYRot(), sp.getXRot());
        else p.moveTo(x, y, z);
    }

    public static void tpPlayer(Player player) {
        if (!(player.level() instanceof ServerLevel w)) return;
        int x = player.getBlockX() + R.nextInt(1001) - 500, z = player.getBlockZ() + R.nextInt(1001) - 500;
        moveTo(player, x + 0.5, surfaceY(w, x, z) + 1, z + 0.5);
    }

    /** Original dropped the player into the ground; this port puts them on the surface instead (safer). */
    public static void tpPlayerInGround(Player player) {
        tpPlayer(player);
    }

    public static void saflyTeleportPlayer(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition().above(60);
        flyingIsle(w, p);
        moveTo(player, p.getX() + 0.5, p.getY() + 41, p.getZ() + 0.5);
    }

    public static void lookUp(ServerLevel w, Player player) {
        setOneBlock(w, player.blockPosition().above(12), Blocks.ANVIL);
    }

    public static void toVoid(ServerLevel w, BlockPos pos) {
        for (int x = -1; x <= 1; x++)
            for (int z = -1; z <= 1; z++)
                for (int y = pos.getY(); y >= w.getMinBuildHeight(); y--)
                    put(w, pos.getX() + x, y, pos.getZ() + z, Blocks.AIR);
    }

    public static void holeDeathTrap(ServerLevel w, BlockPos pos) {
        fill(w, pos.getX() - 1, pos.getY() - 12, pos.getZ() - 1, pos.getX() + 1, pos.getY(), pos.getZ() + 1, Blocks.AIR);
        fill(w, pos.getX() - 1, pos.getY() - 13, pos.getZ() - 1, pos.getX() + 1, pos.getY() - 12, pos.getZ() + 1, Blocks.LAVA);
    }

    public static void deathHole(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition();
        fill(w, p.getX(), p.getY() - 20, p.getZ(), p.getX(), p.getY() - 1, p.getZ(), Blocks.AIR);
        put(w, p.getX(), p.getY() - 21, p.getZ(), Blocks.LAVA);
    }

    public static void setHoleWithMites(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition();
        fill(w, p.getX(), p.getY() - 5, p.getZ(), p.getX(), p.getY() - 1, p.getZ(), Blocks.AIR);
        summonMobsOnBreakBlock(mob(w, EntityType.ENDERMITE), 50, w, p.below(4));
    }

    public static void sandRain(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition().above(10);
        fill(w, p.getX() - 2, p.getY(), p.getZ() - 2, p.getX() + 2, p.getY() + 1, p.getZ() + 2, Blocks.SAND);
    }

    public static void anvilRain(ServerLevel w, BlockPos pos) {
        fill(w, pos.getX() - 5, pos.getY() + 40, pos.getZ() - 5, pos.getX() + 4, pos.getY() + 40, pos.getZ() + 4, Blocks.ANVIL);
    }

    public static void slimeFort(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition();
        hollowBox(w, p.getX() - 3, p.getY() - 1, p.getZ() - 3, p.getX() + 3, p.getY() + 4, p.getZ() + 3, Blocks.SLIME_BLOCK);
    }

    public static void obsidianCageStruct(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition();
        hollowBox(w, p.getX() - 1, p.getY() - 1, p.getZ() - 1, p.getX() + 1, p.getY() + 3, p.getZ() + 1, Blocks.OBSIDIAN);
    }

    public static void fireCamp(ServerLevel w, Player player) {
        BlockPos p = player.blockPosition();
        for (int x = -2; x <= 2; x++)
            for (int z = -2; z <= 2; z++)
                if (Math.abs(x) == 2 || Math.abs(z) == 2) put(w, p.getX() + x, p.getY(), p.getZ() + z, Blocks.STONE);
        put(w, p.getX() + 1, p.getY(), p.getZ() + 1, Blocks.FIRE);
        put(w, p.getX() - 1, p.getY(), p.getZ() - 1, Blocks.FIRE);
        tntFix(w, p, 3, player);
    }

    // ------------------------------------------------------------------ TNT
    private static void primed(ServerLevel w, double x, double y, double z, int fuse) {
        PrimedTnt t = new PrimedTnt(w, x, y, z, null);
        t.setFuse(fuse);
        w.addFreshEntity(t);
    }

    public static void tntFix(ServerLevel w, BlockPos pos, int count, Player player) {
        for (int i = 0; i < count; i++)
            primed(w, pos.getX() + 0.5 + R.nextInt(5) - 2, pos.getY() + 1, pos.getZ() + 0.5 + R.nextInt(5) - 2, 40 + R.nextInt(8) * 5);
    }

    public static void tntNearby(ServerLevel w, BlockPos pos, int count, Player player, Random r) {
        for (int i = 0; i < count; i++)
            primed(w, pos.getX() + 0.5 + r.nextInt(41) - 20, pos.getY() + 1, pos.getZ() + 0.5 + r.nextInt(41) - 20, 40 + r.nextInt(8) * 5);
    }

    public static void tntRain(ServerLevel w, BlockPos pos, int count, int extraHeight, Player player) {
        for (int i = 0; i < count; i++)
            primed(w, pos.getX() + 0.5 + R.nextInt(21) - 10, pos.getY() + 30 + extraHeight, pos.getZ() + 0.5 + R.nextInt(21) - 10, 60 + R.nextInt(8) * 5);
    }

    public static void tntPlaceNearby(ServerLevel w, BlockPos pos, int count, Random r) {
        for (int i = 0; i < count; i++) {
            int x = pos.getX() + r.nextInt(61) - 30, z = pos.getZ() + r.nextInt(61) - 30;
            put(w, x, surfaceY(w, x, z), z, Blocks.TNT);
        }
    }

    public static void setTntWithBlock(ServerLevel w, BlockPos pos, Random r) {
        Block[] bs = {Blocks.DIAMOND_BLOCK, Blocks.OBSIDIAN, Blocks.STONE, Blocks.ANVIL, Blocks.DRAGON_EGG, Blocks.FIRE};
        setOneBlock(w, pos.above(), bs[r.nextInt(bs.length)]);
        primed(w, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 60);
    }

    // ------------------------------------------------------------------ structures (recreated)
    public static void burgerStruct(ServerLevel w, BlockPos pos) {
        int x = pos.getX() + 2, y = pos.getY(), z = pos.getZ() + 2;
        fill(w, x - 2, y, z - 2, x + 2, y, z + 2, Blocks.IRON_BLOCK);
        fill(w, x - 2, y + 1, z - 2, x + 2, y + 1, z + 2, Blocks.DIAMOND_BLOCK);
        fill(w, x - 2, y + 2, z - 2, x + 2, y + 2, z + 2, Blocks.EMERALD_BLOCK);
    }

    public static void burgerStructOne(ServerLevel w, BlockPos pos) {
        int x = pos.getX() + 2, y = pos.getY(), z = pos.getZ() + 2;
        fill(w, x - 2, y, z - 2, x + 2, y, z + 2, Blocks.GLOWSTONE);
        put(w, x, y + 1, z, Blocks.DRAGON_EGG);
        put(w, x, y + 2, z, Blocks.BEACON);
    }

    private static void pyramid(ServerLevel w, BlockPos pos, Block b) {
        for (int i = 0; i < 6; i++)
            fill(w, pos.getX() - 5 + i, pos.getY() + i, pos.getZ() - 5 + i, pos.getX() + 5 - i, pos.getY() + i, pos.getZ() + 5 - i, b);
    }

    public static void mountain(ServerLevel w, BlockPos pos, Random r) { pyramid(w, pos, Blocks.DIAMOND_BLOCK); }

    public static void mountainOne(ServerLevel w, BlockPos pos, Random r) { pyramid(w, pos, Blocks.EMERALD_BLOCK); }

    public static void towerStruct(ServerLevel w, BlockPos pos) {
        Block[] layers = {Blocks.REDSTONE_BLOCK, Blocks.STONE, Blocks.COAL_BLOCK, Blocks.GOLD_BLOCK, Blocks.IRON_BLOCK,
            Blocks.EMERALD_BLOCK, Blocks.DIAMOND_BLOCK, Blocks.OBSIDIAN};
        int y = pos.getY();
        for (Block b : layers) {
            fill(w, pos.getX() - 1, y, pos.getZ() - 1, pos.getX() + 1, y + 1, pos.getZ() + 1, b);
            y += 2;
        }
        put(w, pos.getX(), y, pos.getZ(), Blocks.DRAGON_EGG);
    }

    public static void randomSixtyFourTower(ServerLevel w, BlockPos pos, Random r) {
        Block[] bs = {Blocks.IRON_BLOCK, Blocks.DIAMOND_BLOCK, Blocks.GOLD_BLOCK, Blocks.EMERALD_BLOCK, Blocks.BEACON,
            Blocks.COAL_BLOCK, Blocks.REDSTONE_BLOCK, Blocks.DRAGON_EGG};
        for (int i = 0; i < 64; i++) put(w, pos.getX(), pos.getY() + i, pos.getZ(), bs[r.nextInt(bs.length)]);
    }

    public static void luckyBlockTower(ServerLevel w, BlockPos pos) {
        for (int i = 0; i < 10; i++) setOneBlock(w, pos.above(i), randomLuckyBlock(R));
    }

    public static void luckyBlockBox(ServerLevel w, BlockPos pos, Random r) {
        hollowBox(w, pos.getX() - 3, pos.getY(), pos.getZ() - 3, pos.getX() + 3, pos.getY() + 4, pos.getZ() + 3, Blocks.STONE);
        for (int i = 0; i < 12; i++)
            setOneBlock(w, new BlockPos(pos.getX() - 2 + r.nextInt(5), pos.getY() + 1, pos.getZ() - 2 + r.nextInt(5)), randomLuckyBlock(r));
    }

    public static void endWellStruct(ServerLevel w, BlockPos pos, Random r) {
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();
        fill(w, x - 3, y, z - 3, x + 3, y, z + 3, Blocks.OBSIDIAN);
        hollowBox(w, x - 2, y + 1, z - 2, x + 2, y + 4, z + 2, Blocks.STONE);
        fill(w, x - 1, y + 1, z - 1, x + 1, y + 3, z + 1, Blocks.WATER);
        put(w, x, y + 1, z, Blocks.BEACON);
        for (int dx = -3; dx <= 3; dx += 6)
            for (int dz = -3; dz <= 3; dz += 6) put(w, x + dx, y + 1, z + dz, Blocks.END_PORTAL_FRAME);
        setOneBlock(w, new BlockPos(x, y + 5, z), ModBlocks.block("lucky_pressure_plate"));
    }

    public static void hellWellStructure(ServerLevel w, BlockPos pos, Random r) {
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();
        fill(w, x - 3, y, z - 3, x + 3, y, z + 3, Blocks.NETHER_BRICKS);
        hollowBox(w, x - 2, y + 1, z - 2, x + 2, y + 4, z + 2, Blocks.NETHER_BRICKS);
        fill(w, x - 1, y + 1, z - 1, x + 1, y + 3, z + 1, Blocks.LAVA);
        for (int dx = -2; dx <= 2; dx += 4)
            for (int dz = -2; dz <= 2; dz += 4) put(w, x + dx, y + 5, z + dz, Blocks.GLOWSTONE);
        put(w, x, y + 5, z, Blocks.FIRE);
        setOneBlock(w, new BlockPos(x + 3, y + 1, z), ModBlocks.block("lucky_pressure_plate"));
    }

    public static void flyingIsle(ServerLevel w, BlockPos pos) {
        fill(w, pos.getX() - 2, pos.getY() + 40, pos.getZ() - 2, pos.getX() + 2, pos.getY() + 40, pos.getZ() + 2, Blocks.DIAMOND_BLOCK);
    }

    public static void parabolaStruct(ServerLevel w, BlockPos pos) {
        for (int t = 0; t <= 80; t++) {
            int y = pos.getY() + (int) (t * (80 - t) / 160.0);
            Block b = (t % 5 == 0) ? Blocks.STONE : Blocks.OBSIDIAN;
            put(w, pos.getX() + t, y, pos.getZ(), b);
            put(w, pos.getX() + t, y, pos.getZ() + 1, b);
        }
    }

    public static void trollDiamondTrapWithChanceOfNotTroll(ServerLevel w, BlockPos pos, boolean notTroll) {
        int x = pos.getX() + 2, y = pos.getY(), z = pos.getZ() + 2;
        Block liquid = notTroll ? Blocks.WATER : Blocks.LAVA;
        fill(w, x - 2, y, z - 2, x + 2, y, z + 2, Blocks.STONE);
        fill(w, x - 2, y + 1, z - 2, x + 2, y + 1, z + 2, liquid);
        put(w, x, y + 1, z, Blocks.DIAMOND_BLOCK);
    }

    /** Hand-ported from the PinkSheep block: two rows of a coal-block checkerboard. */
    public static void coalCheckerboard(ServerLevel w, BlockPos pos) {
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 10; j++) {
                if (j % 2 == 1 && i == 0) continue;
                if (j % 2 == 0 && i == 1) continue;
                put(w, pos.getX() + j, pos.getY() + i, pos.getZ(), Blocks.COAL_BLOCK);
            }
    }
}
