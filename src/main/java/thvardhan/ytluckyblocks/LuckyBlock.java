package thvardhan.ytluckyblocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** A lucky block: breaking it runs that YouTuber's drop logic (the old Java "drops()" method). */
public class LuckyBlock extends Block {
    private final String id;

    public LuckyBlock(Properties properties, String id) {
        super(properties);
        this.id = id;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel) {
            LuckyDrops.run(id, serverLevel, pos, player, this);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(2) == 0) {
            level.addParticle(ParticleTypes.PORTAL,
                pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.5, pos.getY() + random.nextDouble(),
                pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.5,
                (random.nextDouble() - 0.5) * 0.25, (random.nextDouble() - 0.5) * 0.25, (random.nextDouble() - 0.5) * 0.125);
        }
    }
}
