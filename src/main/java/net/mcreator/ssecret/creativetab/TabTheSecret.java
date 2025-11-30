
package net.mcreator.ssecret.creativetab;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

import net.mcreator.ssecret.block.BlockVaxseBlock;
import net.mcreator.ssecret.ElementsSSecretMod;

@ElementsSSecretMod.ModElement.Tag
public class TabTheSecret extends ElementsSSecretMod.ModElement {
	public TabTheSecret(ElementsSSecretMod instance) {
		super(instance, 1);
	}

	@Override
	public void initElements() {
		tab = new CreativeTabs("tabthe_secret") {
			@SideOnly(Side.CLIENT)
			@Override
			public ItemStack getTabIconItem() {
				return new ItemStack(BlockVaxseBlock.block, (int) (1));
			}

			@SideOnly(Side.CLIENT)
			public boolean hasSearchBar() {
				return true;
			}
		}.setBackgroundImageName("item_search.png");
	}
	public static CreativeTabs tab;
}
