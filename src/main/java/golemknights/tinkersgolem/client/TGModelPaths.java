package golemknights.tinkersgolem.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;

import static golemknights.tinkersgolem.TinkersGolem.getResource;

public class TGModelPaths {
	public static final ResourceLocation METAL_GOLEM_ARMOR = getResource("metal_golem_armor");
	public static final ResourceLocation METAL_GOLEM_ARMOR_V2 = getResource("metal_golem_armor_2");
	public static final ResourceLocation METAL_GOLEM_ARMOR_V4 = getResource("metal_golem_armor_4");
	public static final ResourceLocation CANNON_LEFT = getResource("cannon_left");
	public static final ResourceLocation CANNON_DOG = getResource("cannon_dog");
	public static final ResourceLocation CANNON_RIGHT = getResource("cannon_right");

	public static ResourceLocation metalGolemArmorV4(ArmorItem.Type type) {
		return getResource("metal_golem_armor_4/" + type.getName());
	}
}
