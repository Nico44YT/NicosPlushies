package nazario.nicosplushies.block.custom;

import nazario.nicosplushies.block.ModBlocks;
import nazario.nicosplushies.cardinal.PlushDataComponent;
import nazario.nicosplushies.util.SoundInstance;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class PlushBlock extends BlockWithEntity implements Waterloggable {
    private VoxelShape SHAPE = Block.createCuboidShape(3.0, 0.0, 3.0, 13.0, 15.0, 13.0);
    private final SoundInstance[] soundInstances;
    public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;;
    public static final BooleanProperty RENDERING = BooleanProperty.of("rendering");;
    public Integer rotation;

    public PlushBlock(AbstractBlock.Settings settings, SoundInstance[] soundInstances) {
        super(settings);
        this.soundInstances = soundInstances;
        this.setDefaultState((BlockState)((BlockState)this.getDefaultState().with(WATERLOGGED, false)).with(RENDERING, false));
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());

        assert ctx.getPlayer() != null;

        int rotation = -Math.floorMod(Math.round(ctx.getPlayer().getYaw() / 45.0F), 8);
        if (!ctx.getPlayer().isSneaking()) {
            rotation = rotation / 2 * 2;
        }

        this.rotation = rotation * 45;
        return (BlockState)((BlockState)this.getDefaultState().with(WATERLOGGED, fluidState.getFluid() == Fluids.WATER)).with(RENDERING, false);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return checkType(type, ModBlocks.Entities.PLUSH_TYPE, PlushBlockEntity::tick);
    }

    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        PlushBlockEntity entity = new PlushBlockEntity(pos, state);
        if (this.rotation != null) {
            entity.getDataComponent().ifPresent((data) -> {
                data.setRotation(new Vec3d(0.0, (double)this.rotation, 0.0));
            });
        }

        return entity;
    }

    @Override
    public void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!world.isClient) {
            PlushBlockEntity plushBlockEntity = (PlushBlockEntity)world.getBlockEntity(pos);
            assert plushBlockEntity != null;
            Optional<PlushDataComponent> component = plushBlockEntity.getDataComponent();
            if(component.isPresent()) {
                PlushDataComponent data = component.get();

                boolean bl = data.getSquash() < 0.02f;
                if (bl && world.isReceivingRedstonePower(pos)) {
                    squashPlush(world, plushBlockEntity);
                }
            }

        }
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        PlushBlockEntity plushBlockEntity = (PlushBlockEntity)world.getBlockEntity(pos);
        assert plushBlockEntity != null;
        Optional<PlushDataComponent> component = plushBlockEntity.getDataComponent();
        if(component.isPresent()) {
            PlushDataComponent data = component.get();

            if(!world.isReceivingRedstonePower(pos)) {
                data.setSquash(0);
            }
        }

        //    if ((Boolean)state.get(LIT) && !world.isReceivingRedstonePower(pos)) {
        //    world.setBlockState(pos, (BlockState)state.cycle(LIT), 2);
        //}

    }

    public SoundInstance[] getSoundInstances() {
        return this.soundInstances;
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return this.SHAPE;
    }

    public BlockRenderType getRenderType(BlockState state) {
        return (Boolean)state.get(RENDERING) ? BlockRenderType.MODEL : BlockRenderType.INVISIBLE;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{WATERLOGGED, RENDERING});
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!player.getStackInHand(hand).isEmpty() && player.getStackInHand(hand).getItem().equals(Items.STICK)) {
            ((PlushBlockEntity)world.getBlockEntity(pos)).getDataComponent().ifPresent((data) -> {
                player.sendMessage(Text.literal(String.format("Client: %b,\nRotation: %s,\nScale: %s,\nSquash: %s", world.isClient(), data.getRotation().toString(), data.getScale().toString(), data.getSquash())));
            });
        }

        if (hand != Hand.MAIN_HAND) {
            return ActionResult.PASS;
        } else {
            if (!world.isClient) {
                BlockEntity blockEntity = world.getBlockEntity(pos);
                if (blockEntity instanceof PlushBlockEntity) {
                    squashPlush(world, (PlushBlockEntity)blockEntity);
                }
            }

            return ActionResult.SUCCESS;
        }
    }

    private void squashPlush(World world, PlushBlockEntity plushEntity) {
        plushEntity.getDataComponent().ifPresent((data) -> {
            data.addSquash(0.25);
            SoundInstance randomSound = data.getRandomSound(world.getRandom());
            if (randomSound != null) {
                this.playSound(world, plushEntity.getPos().toCenterPos(), plushEntity.getPos(), randomSound);
            }

            plushEntity.syncData();
        });
    }

    private void playSound(World world, Vec3d hitPos, BlockPos pos, SoundInstance soundInstance) {
        float pitchRand = soundInstance.pitch() + world.getRandom().nextFloat() * soundInstance.pitchRandomness();
        BlockState noteBlockState = world.getBlockState(pos.down());
        if (noteBlockState.contains(Properties.NOTE)) {
            pitchRand = (float)Math.pow(2.0, (double)(((float)(Integer)noteBlockState.get(Properties.NOTE) - 12.0F) / 12.0F));
        }

        world.playSound((PlayerEntity)null, hitPos.x, hitPos.y, hitPos.z, soundInstance.soundEvent(), SoundCategory.BLOCKS, soundInstance.volume(), pitchRand + 1.0F);
    }

    public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
        return List.of(new ItemStack(state.getBlock()));
    }
}
