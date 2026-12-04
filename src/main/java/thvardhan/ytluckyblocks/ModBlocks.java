package thvardhan.ytluckyblocks;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(YTLuckyBlocks.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(YTLuckyBlocks.MODID);

    /** Registry names are the same as in the 1.9.4 mod (they match the blockstate/model file names). */
    public static final String[] LUCKY_BLOCKS = {
        "alexircraft_lucky_block", "ant_lucky_block", "aphmau_lucky_block", "baby_duck_lucky_block",
        "baby_leah_lucky_block", "baby_max_lucky_block", "bajancanadian_lucky_block", "cap_lucky_block",
        "cassie_the_cat_lucky_block", "dan_lucky_block", "donut_the_dog_lucky_block", "evil_little_kelly_lucky_block",
        "exploadingtnt_lucky_block", "frizzleandpop_lucky_block", "ihascupquake_lucky_block", "jen_lucky_block",
        "jeromeasf_lucky_block", "lachlan_lucky_block", "ldshadowlady_lucky_block", "little_ally_lucky_block",
        "little_angel_lucky_block", "little_carly_lucky_block", "little_donny_lucky_block", "little_kelly_lucky_block",
        "little_lizard_gaming_lucky_block", "little_ropo_lucky_block", "max_the_monkey_lucky_block",
        "mrcrainer_lucky_block", "mrwoofless_lucky_block", "petazahhutt_lucky_block", "pinksheep_lucky_block",
        "pop_lucky_block", "prestonplayz_lucky_block", "scuba_steve_lucky_block", "sharky_lucky_block",
        "sky_lucky_block", "sp_lucky_block", "squid_lucky_block", "ssundee_lucky_block", "stampy_lucky_block",
        "tewity_lucky_block", "thnxcya_lucky_block", "tiny_turtle_lucky_block", "truemu_lucky_block",
        "vikkstar123_lucky_block", "youtube_lucky_block"
    };

    /** Non-lucky blocks. Plain blocks for now; their special behaviour is ported in a later step. */
    public static final String[] PLAIN_BLOCKS = {
        "diamond_button_block", "gold_button_block", "iron_button_block"
    };

    public static final List<DeferredItem<BlockItem>> ALL_ITEMS = new ArrayList<>();

    private static void special(String name, java.util.function.Supplier<Block> factory) {
        DeferredBlock<Block> block = BLOCKS.register(name, factory);
        ALL_ITEMS.add(ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
    }

    static {
        for (String name : LUCKY_BLOCKS) {
            DeferredBlock<Block> block = BLOCKS.register(name, () -> new LuckyBlock(props(), name));
            ALL_ITEMS.add(ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
        }
        special("youtube_block", () -> new LuckyBlock(props(), "youtube_block"));
        special("lucky_pressure_plate", () -> new LuckyPlateBlock(props().noCollission().noOcclusion()));
        special("mic_block", () -> new MicBlock(props().lightLevel(state -> 15)));
        for (String name : PLAIN_BLOCKS) {
            DeferredBlock<Block> block = BLOCKS.register(name, () -> new Block(props().lightLevel(state -> 15)));
            ALL_ITEMS.add(ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
        }
    }

    /** Looks up one of this mod's blocks by registry name (used by the drop code). */
    public static Block block(String name) {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(YTLuckyBlocks.MODID, name));
    }

    private static BlockBehaviour.Properties props() {
        return BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.STONE).noOcclusion();
    }
}
