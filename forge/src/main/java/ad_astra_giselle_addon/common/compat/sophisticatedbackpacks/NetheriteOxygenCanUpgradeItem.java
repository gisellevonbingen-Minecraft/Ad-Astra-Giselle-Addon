package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import org.apache.commons.lang3.Range;

import earth.terrarium.ad_astra.common.item.armor.SpaceSuit;
import earth.terrarium.ad_astra.common.registry.ModItems;

public class NetheriteOxygenCanUpgradeItem extends OxygenCanUpgradeItem
{
	public NetheriteOxygenCanUpgradeItem()
	{
		super();
	}

	@Override
	public Range<Integer> getTemperatureThreshold()
	{
		return ((SpaceSuit) ModItems.NETHERITE_SPACE_SUIT.get()).getTemperatureThreshold();
	}

}
