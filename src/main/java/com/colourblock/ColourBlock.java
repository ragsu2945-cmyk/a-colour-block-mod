package com.colourblock;

import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.random.Random;

public class ColourBlock extends Block {

    public static final IntProperty COLOUR = IntProperty.of("colour", 0, 15);

    private static final String[] COLOUR_NAMES = {
        "White", "Orange", "Magenta", "Light Blue",
        "Yellow", "Lime", "Pink", "Gray",
        "Light Gray", "Cyan", "Purple", "Blue",
        "Brown", "Green", "Red", "Black"
    };

    private static final int[] LIGHT_LEVELS = {
        15, 12, 10, 11, 13, 10, 9, 3, 5, 9, 6, 5, 2, 4, 4, 0
    };

    public ColourBlock(AbstractBlock.Settings settings) {
        super(settings.luminance(state -> LIGHT_LEVELS[state.get(COLOUR)]));
        setDefaultState(getStateManager().getDefaultState().with(COLOUR, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(COLOUR);
    }

    // Drop block if pickaxe, 9 shards otherwise
    @Override
    public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient) {
            boolean hasPickaxe = player.getMainHandStack().isIn(
                net.minecraft.registry.tag.ItemTags.PICKAXES
            );
            if (hasPickaxe) {
                Block.dropStack(world, pos, new ItemStack(ColourBlockMod.COLOUR_BLOCK));
            } else {
                Block.dropStack(world, pos, new ItemStack(ColourBlockMod.COLOUR_SHARD, 9));
            }
        }
        super.onBreak(world, pos, state, player);
    }

    // Make pickaxe mine it faster
    @Override
    public float calcBlockBreakingDelta(BlockState state, PlayerEntity player, net.minecraft.world.BlockView world, BlockPos pos) {
        boolean hasPickaxe = player.getMainHandStack().isIn(
            net.minecraft.registry.tag.ItemTags.PICKAXES
        );
        if (hasPickaxe) {
            return super.calcBlockBreakingDelta(state, player, world, pos) * 5.0f;
        }
        return super.calcBlockBreakingDelta(state, player, world, pos);
    }

    // Redstone neighbour update
    @Override
    public void neighborUpdate(BlockState state, World world, BlockPos pos,
                                Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!world.isClient) {
            boolean powered = world.isReceivingRedstonePower(pos);
            if (powered) {
                randomiseColour(state, world, pos, null);
            }
        }
        super.neighborUpdate(state, world, pos, sourceBlock, sourcePos, notify);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                               PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!world.isClient) {
            randomiseColour(state, world, pos, player);
        }
        return ActionResult.SUCCESS;
    }

    private void randomiseColour(BlockState state, World world, BlockPos pos, PlayerEntity player) {
        java.util.Random rand = new java.util.Random();
        int newColour = rand.nextInt(16);
        world.setBlockState(pos, state.with(COLOUR, newColour));
        world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(),
            SoundCategory.BLOCKS, 1.0f, 0.5f + (newColour * 0.05f));
        if (player != null) {
            player.sendMessage(
                Text.literal("✦ Block changed to " + COLOUR_NAMES[newColour] +
                    "! (Light: " + LIGHT_LEVELS[newColour] + ")"),
                true
            );
        }
    }
}
