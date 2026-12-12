package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import ad_astra_giselle_addon.common.content.oxygen.FluidHandlerOxygenStorage;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

public class BackpackOxygenStorage extends FluidHandlerOxygenStorage
{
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
