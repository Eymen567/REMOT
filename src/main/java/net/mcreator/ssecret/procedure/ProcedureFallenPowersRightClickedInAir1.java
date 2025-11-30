package net.mcreator.ssecret.procedure;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.potion.PotionEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

import net.mcreator.ssecret.potion.PotionAa;
import net.mcreator.ssecret.item.ItemVaxseA;
import net.mcreator.ssecret.ElementsSSecretMod;

import java.util.Map;

@ElementsSSecretMod.ModElement.Tag
public class ProcedureFallenPowersRightClickedInAir1 extends ElementsSSecretMod.ModElement {
	public ProcedureFallenPowersRightClickedInAir1(ElementsSSecretMod instance) {
		super(instance, 9);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure FallenPowersRightClickedInAir1!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure FallenPowersRightClickedInAir1!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		World world = (World) dependencies.get("world");
		new Object() {
			private int ticks = 0;
			private int waitTicks;
			private World world;
			public void start(World world, int waitTicks) {
				this.waitTicks = waitTicks;
				MinecraftForge.EVENT_BUS.register(this);
				this.world = world;
			}

			@SubscribeEvent
			public void tick(TickEvent.ServerTickEvent event) {
				if (event.phase == TickEvent.Phase.END) {
					this.ticks += 1;
					if (this.ticks >= this.waitTicks) {
						run();
					}
				}
			}

			private void run() {
				if (entity instanceof EntityPlayer) {
					((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(ItemVaxseA.helmet, (int) (1)));
					if (entity instanceof EntityPlayerMP)
						((EntityPlayerMP) entity).inventory.markDirty();
				}
				/* @ItemStack */
				new Object() {
					private int ticks = 0;
					private int waitTicks;
					private World world;
					public void start(World world, int waitTicks) {
						this.waitTicks = waitTicks;
						MinecraftForge.EVENT_BUS.register(this);
						this.world = world;
					}

					@SubscribeEvent
					public void tick(TickEvent.ServerTickEvent event) {
						if (event.phase == TickEvent.Phase.END) {
							this.ticks += 1;
							if (this.ticks >= this.waitTicks) {
								run();
							}
						}
					}

					private void run() {
						if (entity instanceof EntityPlayer) {
							((EntityPlayer) entity).inventory.armorInventory.set(1, new ItemStack(ItemVaxseA.body, (int) (1)));
							if (entity instanceof EntityPlayerMP)
								((EntityPlayerMP) entity).inventory.markDirty();
						}
						/* @ItemStack */
						new Object() {
							private int ticks = 0;
							private int waitTicks;
							private World world;
							public void start(World world, int waitTicks) {
								this.waitTicks = waitTicks;
								MinecraftForge.EVENT_BUS.register(this);
								this.world = world;
							}

							@SubscribeEvent
							public void tick(TickEvent.ServerTickEvent event) {
								if (event.phase == TickEvent.Phase.END) {
									this.ticks += 1;
									if (this.ticks >= this.waitTicks) {
										run();
									}
								}
							}

							private void run() {
								if (entity instanceof EntityPlayer) {
									((EntityPlayer) entity).inventory.armorInventory.set(2, new ItemStack(ItemVaxseA.legs, (int) (1)));
									if (entity instanceof EntityPlayerMP)
										((EntityPlayerMP) entity).inventory.markDirty();
								}
								/* @ItemStack */
								new Object() {
									private int ticks = 0;
									private int waitTicks;
									private World world;
									public void start(World world, int waitTicks) {
										this.waitTicks = waitTicks;
										MinecraftForge.EVENT_BUS.register(this);
										this.world = world;
									}

									@SubscribeEvent
									public void tick(TickEvent.ServerTickEvent event) {
										if (event.phase == TickEvent.Phase.END) {
											this.ticks += 1;
											if (this.ticks >= this.waitTicks) {
												run();
											}
										}
									}

									private void run() {
										if (entity instanceof EntityPlayer) {
											((EntityPlayer) entity).inventory.armorInventory.set(3, new ItemStack(ItemVaxseA.boots, (int) (1)));
											if (entity instanceof EntityPlayerMP)
												((EntityPlayerMP) entity).inventory.markDirty();
										}
										/* @ItemStack */
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 3);
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 3);
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 3);
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 3);
		if (entity instanceof EntityLivingBase)
			((EntityLivingBase) entity).addPotionEffect(new PotionEffect(PotionAa.potion, (int) 9999, (int) 255));
	}
}
