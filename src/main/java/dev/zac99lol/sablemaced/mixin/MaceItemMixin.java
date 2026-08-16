package dev.zac99lol.sablemaced.mixin;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import dev.zac99lol.sablemaced.Config;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MaceItem.class)
public class MaceItemMixin {
    @Shadow
    public static boolean canSmashAttack(LivingEntity entity) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "hurtEnemy", at = @At("HEAD"))
    private void sableMaced$applyForce(ItemStack stack, LivingEntity target, LivingEntity attacker, CallbackInfoReturnable<Boolean> cir) {
        if (!canSmashAttack(attacker)) return;

        ServerSubLevel subLevel = (ServerSubLevel) Sable.HELPER.getTrackingSubLevel(target);
        if (subLevel == null) return;

        final SubLevelPhysicsSystem physicsSystem = SubLevelContainer.getContainer(subLevel.getLevel()).physicsSystem();
        Vec3 subLevelImpulse = new Vec3(0, -10, 0);

        final int densityLevel = stack.getEnchantmentLevel(subLevel.getLevel().holderOrThrow(Enchantments.DENSITY));
        if (densityLevel != 0) subLevelImpulse = subLevelImpulse.multiply(1, densityLevel * Config.densityEffect, 1);
        final float fallDistance = attacker.fallDistance;
        subLevelImpulse = subLevelImpulse.multiply(1, fallDistance * Config.fallDistanceEffect, 1);
        final int windBurstLevel = stack.getEnchantmentLevel(subLevel.getLevel().holderOrThrow(Enchantments.WIND_BURST));
        if (windBurstLevel != 0) subLevelImpulse = subLevelImpulse.multiply(1, windBurstLevel * Config.windBurstEffect, 1);

        subLevelImpulse = subLevel.logicalPose().transformNormalInverse(subLevelImpulse);
        physicsSystem.getPhysicsHandle(subLevel).applyImpulseAtPoint(subLevel.logicalPose().transformPositionInverse(Sable.HELPER.getFeetPos(target, 0)), JOMLConversion.toJOML(subLevelImpulse));
    }
}
