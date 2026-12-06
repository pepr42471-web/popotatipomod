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
	public static final DeferredHolder<SoundEvent, SoundEvent> PANEL_SPARING = REGISTRY.register("panel.sparing", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "panel.sparing")));
	public static final DeferredHolder<SoundEvent, SoundEvent> NUCLEAR_EXPLOSION = REGISTRY.register("nuclear.explosion", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "nuclear.explosion")));
	public static final DeferredHolder<SoundEvent, SoundEvent> ANTIMATTER_ACTIVATION = REGISTRY.register("antimatter.activation", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "antimatter.activation")));
	public static final DeferredHolder<SoundEvent, SoundEvent> ANTIMATTER_ACTION = REGISTRY.register("antimatter.action", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "antimatter.action")));
	public static final DeferredHolder<SoundEvent, SoundEvent> MISUWAWA_SAY = REGISTRY.register("misuwawa.say", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "misuwawa.say")));
	public static final DeferredHolder<SoundEvent, SoundEvent> ENTRACE_MUSIC = REGISTRY.register("entrace.music", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "entrace.music")));
	public static final DeferredHolder<SoundEvent, SoundEvent> GENADIGORIN_HURT = REGISTRY.register("genadigorin.hurt", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "genadigorin.hurt")));
	public static final DeferredHolder<SoundEvent, SoundEvent> GENADIGORIN_LAUGH = REGISTRY.register("genadigorin.laugh", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "genadigorin.laugh")));
	public static final DeferredHolder<SoundEvent, SoundEvent> GENADIGORIN_DEATH = REGISTRY.register("genadigorin.death", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "genadigorin.death")));
	public static final DeferredHolder<SoundEvent, SoundEvent> POPOTATIPO_LAUGH = REGISTRY.register("popotatipo.laugh", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "popotatipo.laugh")));
	public static final DeferredHolder<SoundEvent, SoundEvent> IGNATILAPKIN_HURT = REGISTRY.register("ignatilapkin.hurt", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "ignatilapkin.hurt")));
	public static final DeferredHolder<SoundEvent, SoundEvent> IGNATILAPKIN_DEATH = REGISTRY.register("ignatilapkin.death", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "ignatilapkin.death")));
	public static final DeferredHolder<SoundEvent, SoundEvent> IGNATILAPKIN_SAY = REGISTRY.register("ignatilapkin.say", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("popotatipomod", "ignatilapkin.say")));
}