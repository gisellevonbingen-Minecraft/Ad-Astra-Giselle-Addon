package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import ad_astra_giselle_addon.common.AdAstraGiselleAddon;
import ad_astra_giselle_addon.common.registry.ItemRegistryCollection;
import ad_astra_giselle_addon.common.registry.ObjectRegistryHolder;

public class AddonSophisticatedBackpacksItems
{
	public static final ItemRegistryCollection ITEMS = new ItemRegistryCollection(AdAstraGiselleAddon.MOD_ID);
	public static final ObjectRegistryHolder<OxygenCanUpgradeItem> OXYGEN_CAN_UPGRADE = ITEMS.add("spbackbacks_oxygen_can_upgrade", () -> new OxygenCanUpgradeItem());
	public static final ObjectRegistryHolder<NetheriteOxygenCanUpgradeItem> NETHERITE_OXYGEN_CAN_UPGRADE = ITEMS.add("spbackbacks_netherite_oxygen_can_upgrade", () -> new NetheriteOxygenCanUpgradeItem());

	private AddonSophisticatedBackpacksItems()
	{

	}

}
