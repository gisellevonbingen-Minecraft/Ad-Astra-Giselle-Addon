package ad_astra_giselle_addon.common.compat.travelersbackpack;

import net.minecraft.world.item.Item;

public class NetheriteOxygenCanUpgradeItem extends OxygenCanUpgradeItem
{
	public NetheriteOxygenCanUpgradeItem(Item.Properties properties)
	{
		super(properties);
	}

	@Override
	public boolean canUseOnHot()
	{
		return true;
	}

}
