package ad_astra_giselle_addon.common.compat.travelersbackpack;

import java.util.List;

import com.mojang.datafixers.util.Pair;
import com.tiviacz.travelersbackpack.client.screens.BackpackScreen;
import com.tiviacz.travelersbackpack.client.screens.widgets.UpgradeWidgetBase;
import com.tiviacz.travelersbackpack.client.screens.widgets.WidgetBase;
import com.tiviacz.travelersbackpack.inventory.BackpackWrapper;
import com.tiviacz.travelersbackpack.inventory.UpgradeManager;
import com.tiviacz.travelersbackpack.inventory.menu.BackpackBaseMenu;
import com.tiviacz.travelersbackpack.inventory.upgrades.IEnable;
import com.tiviacz.travelersbackpack.inventory.upgrades.Point;
import com.tiviacz.travelersbackpack.inventory.upgrades.UpgradeBase;

import net.minecraft.world.inventory.Slot;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class OxygenCanUpgrade extends UpgradeBase<OxygenCanUpgrade> implements IEnable
{
	private final boolean canUseOnCold;
	private final boolean canUseOnHot;

	public OxygenCanUpgrade(UpgradeManager manager, int slot, boolean canUseOnCold, boolean canUseOnHot)
	{
		super(manager, slot, new Point(66, 24));

		this.canUseOnCold = canUseOnCold;
		this.canUseOnHot = canUseOnHot;
	}

	public boolean canUseOnCold()
	{
		return this.canUseOnCold;
	}

	public boolean canUseOnHot()
	{
		return this.canUseOnHot;
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public WidgetBase<BackpackScreen> createWidget(BackpackScreen screen, int x, int y)
	{
		Point position = new Point(screen.getGuiLeft() + x, screen.getGuiTop() + y);
		return new UpgradeWidgetBase<>(screen, this, position, new Point(137, 0), this.getDataHolderStack().getDescriptionId());
	}

	@Override
	public List<Pair<Integer, Integer>> getUpgradeSlotsPosition(int x, int y)
	{
		return List.of();
	}

	@Override
	public List<? extends Slot> getUpgradeSlots(BackpackBaseMenu menu, BackpackWrapper wrapper, int x, int y)
	{
		return List.of();
	}

}
