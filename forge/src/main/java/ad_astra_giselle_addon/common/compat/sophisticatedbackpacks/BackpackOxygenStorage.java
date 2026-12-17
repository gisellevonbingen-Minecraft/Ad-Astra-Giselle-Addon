package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.content.oxygen.FluidHandlerOxygenStorage;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import earth.terrarium.botarium.common.item.ItemStackHolder;
import net.p3pp3rf1y.sophisticatedbackpacks.api.CapabilityBackpackWrapper;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.IBackpackWrapper;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

public class BackpackOxygenStorage extends FluidHandlerOxygenStorage
{
	@Nullable
	public static IOxygenStorage getOxygenStorage(ItemStackHolder item)
	{
		IBackpackWrapper backpackWrapper = item.getStack().getCapability(CapabilityBackpackWrapper.getCapabilityInstance()).orElse(null);

		if (backpackWrapper == null)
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

	private final boolean canUseOnCold;
	private final boolean canUseOnHot;

	public BackpackOxygenStorage(IStorageFluidHandler fluidHandler, boolean canUseOnCold, boolean canUseOnHot)
	{
		super(fluidHandler);

		this.canUseOnCold = canUseOnCold;
		this.canUseOnHot = canUseOnHot;
	}

	@Override
	public boolean canUseOnCold()
	{
		return this.canUseOnCold;
	}

	@Override
	public boolean canUseOnHot()
	{
		return this.canUseOnHot;
	}

}
