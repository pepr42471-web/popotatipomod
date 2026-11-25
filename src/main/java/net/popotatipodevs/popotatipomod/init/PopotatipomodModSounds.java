/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class PopotatipomodModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, PopotatipomodMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_SAY = REGISTRY.register("popotatipo.say", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.say")));
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_ANGRY = REGISTRY.register("popotatipo.angry", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.angry")));
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_DEATH = REGISTRY.register("popotatipo.death", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.death")));
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_HURT = REGISTRY.register("popotatipo.hurt", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.hurt")));
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_HIT = REGISTRY.register("popotatipo.hit", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.hit")));
	public static final DeferredHolder<SoundEvent, SoundEvent> GENADIGORIN_ANGRY = REGISTRY.register("genadigorin.angry", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "genadigorin.angry")));
}