
package net.mcreator.ssecret.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.Item;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

import net.mcreator.ssecret.creativetab.TabTheSecret;
import net.mcreator.ssecret.ElementsSSecretMod;

@ElementsSSecretMod.ModElement.Tag
public class ItemVaxseA extends ElementsSSecretMod.ModElement {
	@GameRegistry.ObjectHolder("s_secret:vaxse_ahelmet")
	public static final Item helmet = null;
	@GameRegistry.ObjectHolder("s_secret:vaxse_abody")
	public static final Item body = null;
	@GameRegistry.ObjectHolder("s_secret:vaxse_alegs")
	public static final Item legs = null;
	@GameRegistry.ObjectHolder("s_secret:vaxse_aboots")
	public static final Item boots = null;
	public ItemVaxseA(ElementsSSecretMod instance) {
		super(instance, 3);
	}

	@Override
	public void initElements() {
		ItemArmor.ArmorMaterial enuma = EnumHelper.addArmorMaterial("VAXSE_A", "s_secret:vaxse1_", 0, new int[]{0, 0, 0, 0}, 0,
				(net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("")), 0f);
		elements.items.add(() -> new ItemArmor(enuma, 0, EntityEquipmentSlot.HEAD).setUnlocalizedName("vaxse_ahelmet")
				.setRegistryName("vaxse_ahelmet").setCreativeTab(TabTheSecret.tab));
		elements.items.add(() -> new ItemArmor(enuma, 0, EntityEquipmentSlot.CHEST).setUnlocalizedName("vaxse_abody").setRegistryName("vaxse_abody")
				.setCreativeTab(TabTheSecret.tab));
		elements.items.add(() -> new ItemArmor(enuma, 0, EntityEquipmentSlot.LEGS).setUnlocalizedName("vaxse_alegs").setRegistryName("vaxse_alegs")
				.setCreativeTab(TabTheSecret.tab));
		elements.items.add(() -> new ItemArmor(enuma, 0, EntityEquipmentSlot.FEET).setUnlocalizedName("vaxse_aboots").setRegistryName("vaxse_aboots")
				.setCreativeTab(TabTheSecret.tab));
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void registerModels(ModelRegistryEvent event) {
		ModelLoader.setCustomModelResourceLocation(helmet, 0, new ModelResourceLocation("s_secret:vaxse_ahelmet", "inventory"));
		ModelLoader.setCustomModelResourceLocation(body, 0, new ModelResourceLocation("s_secret:vaxse_abody", "inventory"));
		ModelLoader.setCustomModelResourceLocation(legs, 0, new ModelResourceLocation("s_secret:vaxse_alegs", "inventory"));
		ModelLoader.setCustomModelResourceLocation(boots, 0, new ModelResourceLocation("s_secret:vaxse_aboots", "inventory"));
	}
}
