package golemknights.tinkersgolem.content.entity;

import dev.xkmc.l2library.base.menu.base.MenuLayoutConfig;
import dev.xkmc.modulargolems.content.core.GolemMenuControl;
import dev.xkmc.modulargolems.content.core.GolemScreenControl;
import dev.xkmc.modulargolems.init.data.MGLangData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;

import java.util.List;

public class SlimeScreenControl extends GolemScreenControl<SlimeGolemEntity> {

	public SlimeScreenControl(GolemMenuControl<SlimeGolemEntity> ctrl) {
		super(ctrl);
	}

	@Override
	public void render(MenuLayoutConfig.ScreenRenderer sr, GuiGraphics g, float v) {
		sr.draw(g, "chest", "slot", -1, -1);
		if (this.menu.isSlotEmpty("chest")) {
			sr.draw(g, "chest", "altas_helmet", -1, -1);
		}
	}

	@Override
	public List<Component> addSlotTooltip(Slot hoveredSlot) {
		switch (this.menu.getSlotNameAtMenuSlot(hoveredSlot.index)) {
			case "chest" -> {
				return List.of(MGLangData.SLOT_ARMOR.get(), MGLangData.SLOT_ARMOR_DESC.get());
			}
			default -> {
				return List.of();
			}
		}
	}
}
