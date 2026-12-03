package thvardhan.ytluckyblocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** The mic block: spawns enchanting-table glyph particles above itself, like the original. */
public class MicBlock extends Block {
    public MicBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        level.addParticle(ParticleTypes.ENCHANT, pos.getX() + 0.5, pos.getY() + 2.0, pos.getZ() + 0.5,
            random.nextFloat() - 0.5, random.nextFloat() - 0.5, random.nextFloat() - 0.5);
    }
}
