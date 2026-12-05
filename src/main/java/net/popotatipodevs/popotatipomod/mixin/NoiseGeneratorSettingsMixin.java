package net.popotatipodevs.popotatipomod.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.popotatipodevs.popotatipomod.init.PopotatipomodModBiomes;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements PopotatipomodModBiomes.PopotatipomodModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> popotatipomod_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> popotatipomod_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.popotatipomod_dimensionTypeReference != null) {
			retval = Holder.direct(PopotatipomodModBiomes.adaptMaterialRule(retval.value(), this.popotatipomod_dimensionTypeReference, this.popotatipomod_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setpopotatipomodReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.popotatipomod_dimensionTypeReference = dimensionType;
		this.popotatipomod_materialRuleLookup = materialRules;
	}
}