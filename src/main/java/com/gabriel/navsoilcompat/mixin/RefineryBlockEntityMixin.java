package com.gabriel.navsoilcompat.mixin;

import com.navaronee.vehicle.block.entity.RefineryBlockEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RefineryBlockEntity.class, remap = false)
public abstract class RefineryBlockEntityMixin {

    @Unique
    private static final TagKey<Fluid> NAVSOILCOMPAT$FORGE_OIL =
            FluidTags.create(new ResourceLocation("forge", "oil"));

    @Unique
    private static final TagKey<Fluid> NAVSOILCOMPAT$FORGE_CRUDE_OIL =
            FluidTags.create(new ResourceLocation("forge", "crude_oil"));


    @Shadow
    @Final
    @Mutable
    private FluidTank crude;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void navsoilcompat$replaceCrudeTank(CallbackInfo ci){
        this.crude = new FluidTank(
                16000,
                fluidStack -> fluidStack.getFluid().is(NAVSOILCOMPAT$FORGE_OIL)
                || fluidStack.getFluid().is(NAVSOILCOMPAT$FORGE_CRUDE_OIL)
                );
    }

}