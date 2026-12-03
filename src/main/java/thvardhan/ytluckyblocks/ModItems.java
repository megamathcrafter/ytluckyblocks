package thvardhan.ytluckyblocks;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Swords, armor sets and misc items from the 1.9.4 mod. Special on-hit effects of the swords are NOT ported yet. */
@SuppressWarnings("unused")
public final class ModItems {
    private ModItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(YTLuckyBlocks.MODID);
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
        DeferredRegister.create(Registries.ARMOR_MATERIAL, YTLuckyBlocks.MODID);

    public static final List<DeferredItem<? extends Item>> MAIN_ITEMS = new ArrayList<>();
    public static final List<DeferredItem<? extends Item>> ARMOR_ITEMS = new ArrayList<>();

    record SimpleTier(int uses, float speed, float damage, int enchantability) implements Tier {
        @Override public int getUses() { return uses; }
        @Override public float getSpeed() { return speed; }
        @Override public float getAttackDamageBonus() { return damage; }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_WOODEN_TOOL; }
        @Override public int getEnchantmentValue() { return enchantability; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
    }

    private static DeferredHolder<ArmorMaterial, ArmorMaterial> armor(String name, int[] red, int ench, float toughness) {
        return ARMOR_MATERIALS.register(name, () -> {
            EnumMap<ArmorItem.Type, Integer> def = new EnumMap<>(ArmorItem.Type.class);
            def.put(ArmorItem.Type.HELMET, red[0]);
            def.put(ArmorItem.Type.CHESTPLATE, red[1]);
            def.put(ArmorItem.Type.LEGGINGS, red[2]);
            def.put(ArmorItem.Type.BOOTS, red[3]);
            return new ArmorMaterial(def, ench, SoundEvents.ARMOR_EQUIP_GENERIC, () -> Ingredient.EMPTY,
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(YTLuckyBlocks.MODID, name))),
                toughness, 0.0F);
        });
    }

    static final Tier TIER_NastySword = new SimpleTier(20, 0.0F, 0.0F, 0);
    static final Tier TIER_YTSword = new SimpleTier(1000, 0.0F, 5.0F, 0);
    static final Tier TIER_MSword = new SimpleTier(1000, 0.0F, 3.0F, 0);
    static final Tier TIER_Black = new SimpleTier(2005, 0.0F, 1.0F, 22);
    static final Tier TIER_Log = new SimpleTier(4000, 0.0F, 1.5F, 40);
    static final Tier TIER_Devil = new SimpleTier(5000, 0.0F, 3.0F, 100);
    static final Tier TIER_Levin = new SimpleTier(1, 0.0F, 996.0F, 0);
    static final Tier TIER_Snow = new SimpleTier(150, 0.0F, 0.5F, 0);
    static final Tier TIER_Mega = new SimpleTier(1000, 0.0F, 1.5F, 30);
    static final Tier TIER_Battle = new SimpleTier(2000, 0.0F, 2.0F, 100);
    static final Tier TIER_Rainbow = new SimpleTier(300, 0.0F, 3.0F, 0);

    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_duckarmor = armor("duckarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_leaharmor = armor("leaharmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_maxarmor = armor("maxarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_cassiethecat = armor("cassiethecat", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_donutarmor = armor("donutarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_evillittlekellyarmor = armor("evillittlekellyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_littleallyarmor = armor("littleallyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_littlecarlyarmor = armor("littlecarlyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_littledonnyarmor = armor("littledonnyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_littlekellyarmor = armor("littlekellyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_littlelizardgaming = armor("littlelizardgaming", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_maxthemonkeyarmor = armor("maxthemonkeyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_sharkyarmor = armor("sharkyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_tinyturtulearmor = armor("tinyturtulearmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_aphmauarmor = armor("aphmauarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_ropoarmor = armor("ropoarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_scubaarmor = armor("scubaarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_crainerarmor = armor("crainerarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_angelarmor = armor("angelarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_tnt = armor("tnt", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_lac = armor("lac", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_mr = armor("mr", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_peta = armor("peta", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_pink = armor("pink", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_vik = armor("vik", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_ihasarmor = armor("ihasarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_ldarmor = armor("ldarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_prestonarmor = armor("prestonarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_sarmor = armor("sarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_stampyarmor = armor("stampyarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_thnxarmor = armor("thnxarmor", new int[]{4, 8, 6, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_ytarmor = armor("ytarmor", new int[]{4, 7, 5, 4}, 1, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_antarmor = armor("antarmor", new int[]{7, 4, 5, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_caparmor = armor("caparmor", new int[]{4, 8, 5, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_danarmor = armor("danarmor", new int[]{4, 7, 5, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_squidarmor = armor("squidarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_logarmor = armor("logarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_poparmor = armor("poparmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_sparmor = armor("sparmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_skyarmor = armor("skyarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_superarmor = armor("superarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_truearmor = armor("truearmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_alexarmor = armor("alexarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_bajanarmor = armor("bajanarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_frizzarmor = armor("frizzarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_jeromearmor = armor("jeromearmor", new int[]{4, 8, 6, 4}, 25, 2.5F);
    static final DeferredHolder<ArmorMaterial, ArmorMaterial> MAT_tewityarmor = armor("tewityarmor", new int[]{4, 8, 6, 4}, 25, 2.5F);

    private static void sword(String name, Tier tier) {
        MAIN_ITEMS.add(ITEMS.register(name, () -> new SwordItem(tier,
            new Item.Properties().attributes(SwordItem.createAttributes(tier, 3, -2.4F)))));
    }

    private static void armorPiece(String name, Holder<ArmorMaterial> mat, ArmorItem.Type type, int durabilityFactor) {
        ARMOR_ITEMS.add(ITEMS.register(name, () -> new ArmorItem(mat, type,
            new Item.Properties().durability(type.getDurability(durabilityFactor)))));
    }

    private static void plain(String name) {
        MAIN_ITEMS.add(ITEMS.register(name, () -> new Item(new Item.Properties())));
    }

    static {
        sword("nasty_sword", TIER_NastySword);
        sword("black_sword", TIER_Black);
        sword("logdotzip_sword", TIER_Log);
        sword("devil_sword", TIER_Devil);
        sword("levin_sword", TIER_Levin);
        plain("mic");
        plain("yticon");
        sword("snow_sword", TIER_Snow);
        sword("mega_sword", TIER_Mega);
        sword("battle_axe", TIER_Battle);
        sword("rainbow_blade", TIER_Rainbow);
        sword("m_sword", TIER_MSword);
        sword("yt_sword", TIER_YTSword);
        armorPiece("tnt_helmet", MAT_tnt, ArmorItem.Type.HELMET, 80);
        armorPiece("tnt_chestplate", MAT_tnt, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("tnt_leggings", MAT_tnt, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("tnt_boots", MAT_tnt, ArmorItem.Type.BOOTS, 80);
        armorPiece("lac_helmet", MAT_lac, ArmorItem.Type.HELMET, 80);
        armorPiece("lac_chestplate", MAT_lac, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("lac_leggings", MAT_lac, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("lac_boots", MAT_lac, ArmorItem.Type.BOOTS, 80);
        armorPiece("mr_helmet", MAT_mr, ArmorItem.Type.HELMET, 80);
        armorPiece("mr_chestplate", MAT_mr, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("mr_leggings", MAT_mr, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("mr_boots", MAT_mr, ArmorItem.Type.BOOTS, 80);
        armorPiece("peta_helmet", MAT_peta, ArmorItem.Type.HELMET, 80);
        armorPiece("peta_chestplate", MAT_peta, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("peta_leggings", MAT_peta, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("peta_boots", MAT_peta, ArmorItem.Type.BOOTS, 80);
        armorPiece("pink_helmet", MAT_pink, ArmorItem.Type.HELMET, 80);
        armorPiece("pink_chestplate", MAT_pink, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("pink_leggings", MAT_pink, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("pink_boots", MAT_pink, ArmorItem.Type.BOOTS, 80);
        armorPiece("vik_helmet", MAT_vik, ArmorItem.Type.HELMET, 80);
        armorPiece("vik_chestplate", MAT_vik, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("vik_leggings", MAT_vik, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("vik_boots", MAT_vik, ArmorItem.Type.BOOTS, 80);
        armorPiece("yt_helmet", MAT_ytarmor, ArmorItem.Type.HELMET, 100);
        armorPiece("yt_chestplate", MAT_ytarmor, ArmorItem.Type.CHESTPLATE, 100);
        armorPiece("yt_leggings", MAT_ytarmor, ArmorItem.Type.LEGGINGS, 100);
        armorPiece("yt_boots", MAT_ytarmor, ArmorItem.Type.BOOTS, 100);
        armorPiece("ant_helmet", MAT_antarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("ant_chestplate", MAT_antarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("ant_leggings", MAT_antarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("ant_boots", MAT_antarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("cap_helmet", MAT_caparmor, ArmorItem.Type.HELMET, 80);
        armorPiece("cap_chestplate", MAT_caparmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("cap_leggings", MAT_caparmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("cap_boots", MAT_caparmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("dan_helmet", MAT_danarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("dan_chestplate", MAT_danarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("dan_leggings", MAT_danarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("dan_boots", MAT_danarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("squid_helmet", MAT_squidarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("squid_chestplate", MAT_squidarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("squid_leggings", MAT_squidarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("squid_boots", MAT_squidarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("log_helmet", MAT_logarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("log_chestplate", MAT_logarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("log_leggings", MAT_logarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("log_boots", MAT_logarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("pop_helmet", MAT_poparmor, ArmorItem.Type.HELMET, 80);
        armorPiece("pop_chestplate", MAT_poparmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("pop_leggings", MAT_poparmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("pop_boots", MAT_poparmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("sp_helmet", MAT_sparmor, ArmorItem.Type.HELMET, 80);
        armorPiece("sp_chestplate", MAT_sparmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("sp_leggings", MAT_sparmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("sp_boots", MAT_sparmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("sky_helmet", MAT_skyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("sky_chestplate", MAT_skyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("sky_leggings", MAT_skyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("sky_boots", MAT_skyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("super_helmet", MAT_superarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("super_chestplate", MAT_superarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("super_leggings", MAT_superarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("super_boots", MAT_superarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("true_helmet", MAT_truearmor, ArmorItem.Type.HELMET, 80);
        armorPiece("true_chestplate", MAT_truearmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("true_leggings", MAT_truearmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("true_boots", MAT_truearmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("alex_helmet", MAT_alexarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("alex_chestplate", MAT_alexarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("alex_leggings", MAT_alexarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("alex_boots", MAT_alexarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("bajan_helmet", MAT_bajanarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("bajan_chestplate", MAT_bajanarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("bajan_leggings", MAT_bajanarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("bajan_boots", MAT_bajanarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("frizz_helmet", MAT_frizzarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("frizz_chestplate", MAT_frizzarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("frizz_leggings", MAT_frizzarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("frizz_boots", MAT_frizzarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("jerome_helmet", MAT_jeromearmor, ArmorItem.Type.HELMET, 80);
        armorPiece("jerome_chestplate", MAT_jeromearmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("jerome_leggings", MAT_jeromearmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("jerome_boots", MAT_jeromearmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("tewity_helmet", MAT_tewityarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("tewity_chestplate", MAT_tewityarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("tewity_leggings", MAT_tewityarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("tewity_boots", MAT_tewityarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("ihas_helmet", MAT_ihasarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("ihas_chestplate", MAT_ihasarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("ihas_leggings", MAT_ihasarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("ihas_boots", MAT_ihasarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("ld_helmet", MAT_ldarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("ld_chestplate", MAT_ldarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("ld_leggings", MAT_ldarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("ld_boots", MAT_ldarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("preston_helmet", MAT_prestonarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("preston_chestplate", MAT_prestonarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("preston_leggings", MAT_prestonarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("preston_boots", MAT_prestonarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("s_helmet", MAT_sarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("s_chestplate", MAT_sarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("s_leggings", MAT_sarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("s_boots", MAT_sarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("stampy_helmet", MAT_stampyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("stampy_chestplate", MAT_stampyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("stampy_leggings", MAT_stampyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("stampy_boots", MAT_stampyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("thnx_helmet", MAT_thnxarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("thnx_chestplate", MAT_thnxarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("thnx_leggings", MAT_thnxarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("thnx_boots", MAT_thnxarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("duckhelmet", MAT_duckarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("duckchestplate", MAT_duckarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("duckleggings", MAT_duckarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("duckboots", MAT_duckarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("leahhelmet", MAT_leaharmor, ArmorItem.Type.HELMET, 80);
        armorPiece("leahchestplate", MAT_leaharmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("leahleggings", MAT_leaharmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("leahboots", MAT_leaharmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("maxhelmet", MAT_maxarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("maxchestplate", MAT_maxarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("maxleggings", MAT_maxarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("maxboots", MAT_maxarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("cassiethecathelmet", MAT_cassiethecat, ArmorItem.Type.HELMET, 80);
        armorPiece("cassiethecatchestplate", MAT_cassiethecat, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("cassiethecatleggings", MAT_cassiethecat, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("cassiethecatboots", MAT_cassiethecat, ArmorItem.Type.BOOTS, 80);
        armorPiece("donuthelmet", MAT_donutarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("donutchestplate", MAT_donutarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("donutleggings", MAT_donutarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("donutboots", MAT_donutarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("evillittlekellyhelmet", MAT_evillittlekellyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("evillittlekellychestplate", MAT_evillittlekellyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("evillittlekellyleggings", MAT_evillittlekellyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("evillittlekellyboots", MAT_evillittlekellyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("allyhelmet", MAT_littleallyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("allychestplate", MAT_littleallyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("allyleggings", MAT_littleallyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("allyboots", MAT_littleallyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("carlyhelmet", MAT_littlecarlyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("carlychestplate", MAT_littlecarlyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("carlyleggings", MAT_littlecarlyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("carlyboots", MAT_littlecarlyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("donnyhelmet", MAT_littledonnyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("donnychestplate", MAT_littledonnyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("donnyleggings", MAT_littledonnyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("donnyboots", MAT_littledonnyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("littlekellyhelmet", MAT_littlekellyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("littlekellychestplate", MAT_littlekellyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("littlekellyleggings", MAT_littlekellyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("littlekellyboots", MAT_littlekellyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("littlelizardhelmet", MAT_littlelizardgaming, ArmorItem.Type.HELMET, 80);
        armorPiece("littlelizardchestplate", MAT_littlelizardgaming, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("littlelizardleggings", MAT_littlelizardgaming, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("littlelizardboots", MAT_littlelizardgaming, ArmorItem.Type.BOOTS, 80);
        armorPiece("monkeyhelmet", MAT_maxthemonkeyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("monkeychestplate", MAT_maxthemonkeyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("monkeyleggings", MAT_maxthemonkeyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("monkeyboots", MAT_maxthemonkeyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("sharkyhelmet", MAT_sharkyarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("sharkychestplate", MAT_sharkyarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("sharkyleggings", MAT_sharkyarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("sharkyboots", MAT_sharkyarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("turtlehelmet", MAT_tinyturtulearmor, ArmorItem.Type.HELMET, 80);
        armorPiece("turtlechestplate", MAT_tinyturtulearmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("turtleleggings", MAT_tinyturtulearmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("turtleboots", MAT_tinyturtulearmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("aphmauhelmet", MAT_aphmauarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("aphmauchestplate", MAT_aphmauarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("aphmauleggings", MAT_aphmauarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("aphmauboots", MAT_aphmauarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("ropohelmet", MAT_ropoarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("ropochestplate", MAT_ropoarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("ropoleggings", MAT_ropoarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("ropoboots", MAT_ropoarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("scubahelmet", MAT_scubaarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("scubachestplate", MAT_scubaarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("scubaleggings", MAT_scubaarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("scubaboots", MAT_scubaarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("crainerhelmet", MAT_crainerarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("crainerchestplate", MAT_crainerarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("crainerleggings", MAT_crainerarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("crainerboots", MAT_crainerarmor, ArmorItem.Type.BOOTS, 80);
        armorPiece("angelhelmet", MAT_angelarmor, ArmorItem.Type.HELMET, 80);
        armorPiece("angelchestplate", MAT_angelarmor, ArmorItem.Type.CHESTPLATE, 80);
        armorPiece("angelleggings", MAT_angelarmor, ArmorItem.Type.LEGGINGS, 80);
        armorPiece("angelboots", MAT_angelarmor, ArmorItem.Type.BOOTS, 80);
    }

    /** Looks up one of this mod's items by registry name; falls back to a diamond sword if it is missing. */
    public static Item item(String name) {
        Item i = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(YTLuckyBlocks.MODID, name));
        return i == Items.AIR ? Items.DIAMOND_SWORD : i;
    }
}
