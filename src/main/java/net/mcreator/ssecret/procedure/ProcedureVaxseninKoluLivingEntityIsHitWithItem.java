package net.mcreator.ssecret.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.client.gui.GuiTextField;

import net.mcreator.ssecret.SSecretModVariables;
import net.mcreator.ssecret.ElementsSSecretMod;

import java.util.Map;
import java.util.HashMap;

@ElementsSSecretMod.ModElement.Tag
public class ProcedureVaxseninKoluLivingEntityIsHitWithItem extends ElementsSSecretMod.ModElement {
	public ProcedureVaxseninKoluLivingEntityIsHitWithItem(ElementsSSecretMod instance) {
		super(instance, 5);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("guistate") == null) {
			System.err.println("Failed to load dependency guistate for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure VaxseninKoluLivingEntityIsHitWithItem!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		HashMap guistate = (HashMap) dependencies.get("guistate");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if ((9 == ((new Object() {
			public String getText() {
				GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
				if (textField != null) {
					return textField.getText();
				}
				return "";
			}
		}.getText())).length())) {
			if ((0.5 > Math.random())) {
				SSecretModVariables.WorldVariables.get(world).vaxsebotname = (String) (new Object() {
					public String getText() {
						GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
						if (textField != null) {
							return textField.getText();
						}
						return "";
					}
				}.getText());
				SSecretModVariables.WorldVariables.get(world).syncData(world);
				if (!world.isRemote && world.getMinecraftServer() != null) {
					world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
						@Override
						public String getName() {
							return "";
						}

						@Override
						public boolean canUseCommand(int permission, String command) {
							return true;
						}

						@Override
						public World getEntityWorld() {
							return world;
						}

						@Override
						public MinecraftServer getServer() {
							return world.getMinecraftServer();
						}

						@Override
						public boolean sendCommandFeedback() {
							return false;
						}

						@Override
						public BlockPos getPosition() {
							return new BlockPos((int) x, (int) y, (int) z);
						}

						@Override
						public Vec3d getPositionVector() {
							return new Vec3d(x, y, z);
						}
					}, (("summon  s_secret:vaxse_bot ~ ~ ~  {Owner:\"") + "" + ((entity.getDisplayName().getUnformattedText())) + ""
							+ ("\",CustomName:\"") + "" + ((new Object() {
								public String getText() {
									GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
									if (textField != null) {
										return textField.getText();
									}
									return "";
								}
							}.getText())) + "" + ("\"}")));
				}
				if (!world.isRemote && world.getMinecraftServer() != null) {
					world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
						@Override
						public String getName() {
							return "";
						}

						@Override
						public boolean canUseCommand(int permission, String command) {
							return true;
						}

						@Override
						public World getEntityWorld() {
							return world;
						}

						@Override
						public MinecraftServer getServer() {
							return world.getMinecraftServer();
						}

						@Override
						public boolean sendCommandFeedback() {
							return false;
						}

						@Override
						public BlockPos getPosition() {
							return new BlockPos((int) x, (int) y, (int) z);
						}

						@Override
						public Vec3d getPositionVector() {
							return new Vec3d(x, y, z);
						}
					}, (("tellraw @a [\"\",{\"color\":\"yellow\",\"text\":\"") + "" + ((new Object() {
						public String getText() {
							GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
							if (textField != null) {
								return textField.getText();
							}
							return "";
						}
					}.getText())) + "" + (" joined the game\"}]")));
				}
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).addExperienceLevel(-((int) 2));
			} else {
				SSecretModVariables.WorldVariables.get(world).vaxsebotname = (String) (new Object() {
					public String getText() {
						GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
						if (textField != null) {
							return textField.getText();
						}
						return "";
					}
				}.getText());
				SSecretModVariables.WorldVariables.get(world).syncData(world);
				if (!world.isRemote && world.getMinecraftServer() != null) {
					world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
						@Override
						public String getName() {
							return "";
						}

						@Override
						public boolean canUseCommand(int permission, String command) {
							return true;
						}

						@Override
						public World getEntityWorld() {
							return world;
						}

						@Override
						public MinecraftServer getServer() {
							return world.getMinecraftServer();
						}

						@Override
						public boolean sendCommandFeedback() {
							return false;
						}

						@Override
						public BlockPos getPosition() {
							return new BlockPos((int) x, (int) y, (int) z);
						}

						@Override
						public Vec3d getPositionVector() {
							return new Vec3d(x, y, z);
						}
					}, (("summon  s_secret:vaxse_bot ~ ~ ~  {Owner:\"") + "" + ((entity.getDisplayName().getUnformattedText())) + ""
							+ ("\",CustomName:\"") + "" + ((new Object() {
								public String getText() {
									GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
									if (textField != null) {
										return textField.getText();
									}
									return "";
								}
							}.getText())) + "" + ("\"}")));
				}
				if (!world.isRemote && world.getMinecraftServer() != null) {
					world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
						@Override
						public String getName() {
							return "";
						}

						@Override
						public boolean canUseCommand(int permission, String command) {
							return true;
						}

						@Override
						public World getEntityWorld() {
							return world;
						}

						@Override
						public MinecraftServer getServer() {
							return world.getMinecraftServer();
						}

						@Override
						public boolean sendCommandFeedback() {
							return false;
						}

						@Override
						public BlockPos getPosition() {
							return new BlockPos((int) x, (int) y, (int) z);
						}

						@Override
						public Vec3d getPositionVector() {
							return new Vec3d(x, y, z);
						}
					}, (("tellraw @a [\"\",{\"color\":\"yellow\",\"text\":\"") + "" + ((new Object() {
						public String getText() {
							GuiTextField textField = (GuiTextField) guistate.get("text:vexsebot");
							if (textField != null) {
								return textField.getText();
							}
							return "";
						}
					}.getText())) + "" + (" joined the game\"}]")));
				}
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).addExperienceLevel(-((int) 2));
			}
		}
	}
}
