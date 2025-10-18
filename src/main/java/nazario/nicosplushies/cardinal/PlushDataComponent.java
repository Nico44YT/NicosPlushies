package nazario.nicosplushies.cardinal;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import nazario.liby.api.util.nbt.LibyNbtCompound;
import nazario.nicosplushies.NicosPlushiesMain;
import nazario.nicosplushies.block.custom.PlushBlock;
import nazario.nicosplushies.block.custom.PlushBlockEntity;
import nazario.nicosplushies.util.SoundInstance;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.NotNull;

public class PlushDataComponent implements AutoSyncedComponent {

    public static final ComponentKey<PlushDataComponent> KEY = ComponentRegistry.getOrCreate(NicosPlushiesMain.id("plush_data"), PlushDataComponent.class);

    private double squash;
    private Vec3d scale;
    private Vec3d rotation;

    private SoundInstance[] soundInstances;

    public PlushDataComponent(PlushBlockEntity blockEntity) {
        this.soundInstances = ((PlushBlock)blockEntity.getCachedState().getBlock()).getSoundInstances();

        this.squash = 0;
        this.scale = new Vec3d(1, 1, 1);
        this.rotation = Vec3d.ZERO;
    }

    public double getSquash() {
        return squash;
    }

    public void addSquash(double squash) {
        this.squash += squash;
    }

    public PlushDataComponent setSquash(double squash) {
        this.squash = squash;
        return this;
    }

    public Vec3d getScale() {
        return scale;
    }

    public PlushDataComponent setScale(Vec3d scale) {
        this.scale = scale;
        return this;
    }

    public Vec3d getRotation() {
        return rotation;
    }

    public PlushDataComponent setRotation(Vec3d rotation) {
        this.rotation = rotation;
        return this;
    }

    public SoundInstance[] getSoundInstances() {
        return soundInstances;
    }

    public PlushDataComponent setSoundInstances(SoundInstance[] soundInstances) {
        this.soundInstances = soundInstances;
        return this;
    }

    @Override
    public void readFromNbt(@NotNull NbtCompound tag) {
        LibyNbtCompound nbt = new LibyNbtCompound(tag);
        this.squash = nbt.getDouble("squash");
        this.scale = nbt.getVec3d("scale");
        this.rotation = nbt.getVec3d("rotation");
    }

    @Override
    public void writeToNbt(@NotNull NbtCompound tag) {
        LibyNbtCompound nbt = new LibyNbtCompound(tag);
        nbt.putDouble("squash", this.squash);
        nbt.putVec3d("scale", this.scale);
        nbt.putVec3d("rotation", this.rotation);

        tag.copyFrom(nbt);
    }

    public SoundInstance getRandomSound(Random random) {
        if(this.soundInstances.length == 0) return null;
        return this.soundInstances[random.nextBetweenExclusive(0, this.soundInstances.length)];
    }
}
