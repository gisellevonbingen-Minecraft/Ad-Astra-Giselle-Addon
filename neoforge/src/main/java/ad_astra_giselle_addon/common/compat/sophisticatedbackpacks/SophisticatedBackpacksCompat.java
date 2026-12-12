package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.CompatibleMod;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import ad_astra_giselle_addon.common.item.StorageSlotContext;
import net.minecraft.resources.ResourceLocation;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.BackpackWrapper;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.IBackpackWrapper;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

public class SophisticatedBackpacksCompat extends CompatibleMod
{
	public static final String MOD_ID = "sophisticatedbackpacks";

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
		AddonSophisticatedBackpacksItems.ITEMS.register();
	}

	@Nullable
	public IOxygenStorage getOxygenStorage(StorageSlotContext slot)
	{
		IBackpackWrapper backpackWrapper = BackpackWrapper.fromStack(slot.getLiveOrSlotStack());

		if (!backpackWrapper.supportsBackpackContents())
		{
			return null;
		}

		IStorageFluidHandler fluidHandler = backpackWrapper.getFluidHandler().orElse(null);

		if (fluidHandler == null)
		{
			return null;
		}

		for (OxygenCanUpgradeItem.Wrapper wrapper : backpackWrapper.getUpgradeHandler().getTypeWrappers(OxygenCanUpgradeItem.UPGRADE_TYPE))
		{
			if (wrapper.isEnabled())
			{
				return new BackpackOxygenStorage(fluidHandler, wrapper.canUseOnCold(), wrapper.canUseOnHot());
			}

		}

		return null;
	}

}
