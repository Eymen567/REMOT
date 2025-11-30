package net.mcreator.ssecret.procedure;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;

import net.mcreator.ssecret.gui.GuiA;
import net.mcreator.ssecret.SSecretMod;
import net.mcreator.ssecret.ElementsSSecretMod;

import java.util.Map;

@ElementsSSecretMod.ModElement.Tag
public class ProcedureVaxseninKoluRightClickedInAir extends ElementsSSecretMod.ModElement {
	public ProcedureVaxseninKoluRightClickedInAir(ElementsSSecretMod instance) {
		super(instance, 7);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure VaxseninKoluRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure VaxseninKoluRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure VaxseninKoluRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure VaxseninKoluRightClickedInAir!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure VaxseninKoluRightClickedInAir!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if (entity instanceof EntityPlayer)
			((EntityPlayer) entity).openGui(SSecretMod.instance, GuiA.GUIID, world, x, y, z);
	}
}
