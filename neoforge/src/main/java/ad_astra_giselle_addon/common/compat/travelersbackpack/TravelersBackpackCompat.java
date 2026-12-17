package ad_astra_giselle_addon.common.compat.travelersbackpack;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.CompatibleMod;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import ad_astra_giselle_addon.common.item.StorageSlotContext;
import net.minecraft.resources.ResourceLocation;

public class TravelersBackpackCompat extends CompatibleMod
{
	public static final String MOD_ID = "travelersbackpack";

	public static ResourceLocation rl(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public String getModId()
	{
		return MOD_ID;
	}

	@Override
	protected void onLoad()
	{
		AddonTravelersBackpackItems.ITEMS.register();
	}

	@Nullable
	public IOxygenStorage getOxygenStorage(StorageSlotContext slot)
	{
		return BackpackOxygenStorage.getOxygenStorage(slot);
	}

}
