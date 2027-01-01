package xyz.minimus.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }
//    @Inject(at = @At("HEAD"), method = "loadLevel")
//    private void init(CallbackInfo info) {
//        // This code is injected into the start of MinecraftServer.loadLevel()V
//    }
}