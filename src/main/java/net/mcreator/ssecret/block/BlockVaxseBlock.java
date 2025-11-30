
package net.mcreator.ssecret.block;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.material.Material;
import net.minecraft.block.SoundType;
import net.minecraft.block.Block;

import net.mcreator.ssecret.procedure.ProcedureVaxseBlockVarlikBlogunUzerindeDurdugunda;
import net.mcreator.ssecret.creativetab.TabTheSecret;
import net.mcreator.ssecret.ElementsSSecretMod;

import java.util.Map;
import java.util.HashMap;

@ElementsSSecretMod.ModElement.Tag
public class BlockVaxseBlock extends ElementsSSecretMod.ModElement {
	@GameRegistry.ObjectHolder("s_secret:vaxse_block")
	public static final Block block = null;
	public BlockVaxseBlock(ElementsSSecretMod instance) {
		super(instance, 1);
	}

	@Override
	public void initElements() {
		elements.blocks.add(() -> new BlockCustom().setRegistryName("vaxse_block"));
		elements.items.add(() -> new ItemBlock(block).setRegistryName(block.getRegistryName()));
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void registerModels(ModelRegistryEvent event) {
		ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0, new ModelResourceLocation("s_secret:vaxse_block", "inventory"));
	}
	public static class BlockCustom extends Block {
		public BlockCustom() {
			super(Material.ROCK);
			setUnlocalizedName("vaxse_block");
			setSoundType(SoundType.GROUND);
			setHardness(1.4000000000000001F);
			setResistance(17F);
			setLightLevel(0F);
			setLightOpacity(255);
			setCreativeTab(TabTheSecret.tab);
		}

		@Override
		public void onEntityWalk(World world, BlockPos pos, Entity entity) {
			super.onEntityWalk(world, pos, entity);
			int x = pos.getX();
			int y = pos.getY();
			int z = pos.getZ();
			{
				Map<String, Object> $_dependencies = new HashMap<>();
				$_dependencies.put("entity", entity);
				$_dependencies.put("x", x);
				$_dependencies.put("y", y);
				$_dependencies.put("z", z);
				$_dependencies.put("world", world);
				ProcedureVaxseBlockVarlikBlogunUzerindeDurdugunda.executeProcedure($_dependencies);
			}
		}
	}
}
