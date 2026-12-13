package ad_astra_giselle_addon.common.compat.travelersbackpack;

import ad_astra_giselle_addon.common.AdAstraGiselleAddon;
import ad_astra_giselle_addon.common.registry.AddonItems;
import ad_astra_giselle_addon.common.registry.ItemRegistryCollection;
import ad_astra_giselle_addon.common.registry.ObjectRegistryHolder;

public class AddonTravelersBackpackItems
{
	public static final ItemRegistryCollection ITEMS = new ItemRegistryCollection(AdAstraGiselleAddon.MOD_ID);
	public static final ObjectRegistryHolder<OxygenCanUpgradeItem> OXYGEN_CAN_UPGRADE = ITEMS.add("trbackpack_oxygen_can_upgrade", () -> new OxygenCanUpgradeItem(AddonItems.getMainItemProperties()));
	public static final ObjectRegistryHolder<NetheriteOxygenCanUpgradeItem> NETHERITE_OXYGEN_CAN_UPGRADE = ITEMS.add("trbackpack_netherite_oxygen_can_upgrade", () -> new NetheriteOxygenCanUpgradeItem(AddonItems.getMainItemProperties()));

	private AddonTravelersBackpackItems()
	{

	}

}
