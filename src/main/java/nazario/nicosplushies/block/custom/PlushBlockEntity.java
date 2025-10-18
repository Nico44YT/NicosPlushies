package nazario.nicosplushies.block.custom;

import nazario.nicosplushies.block.ModBlocks;
import nazario.nicosplushies.cardinal.PlushDataComponent;
import nazario.nicosplushies.util.SoundInstance;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class PlushBlockEntity extends BlockEntity {
    private Optional<PlushDataComponent> cachedComponent;

    public PlushBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.Entities.PLUSH_TYPE, pos, state);
    }

    public Optional<PlushDataComponent> getDataComponent() {
        if (this.cachedComponent == null) {
            this.cachedComponent = PlushDataComponent.KEY.maybeGet(this);
        }

        return this.cachedComponent;
    }

    public void syncData() {
        PlushDataComponent.KEY.sync(this);
        this.cachedComponent = PlushDataComponent.KEY.maybeGet(this);
    }

    public static void tick(World world, BlockPos pos, BlockState state, @NotNull PlushBlockEntity plushEntity) {
        if (!world.isClient) {
            plushEntity.getDataComponent().ifPresent((data) -> {
                data.setSquash(plushEntity.modifySquash(data.getSquash()));
                if (data.getSquash() < 0.01 && world != null && !world.isClient) {
                    world.updateListeners(pos, state, state, 2);
                    plushEntity.syncData();
                }

            });
        }
    }

    public double modifySquash(double squash) {
        squash = Math.max(0.0, squash);
        squash /= 1.0 + squash;
        squash *= 1.25;
        double eased = easeInOutSine(squash);
        return eased;
    }

    public static double easeInOutSine(double x) {
        return -(Math.cos(Math.PI * x) - 1.0) / 2.0;
    }
}

