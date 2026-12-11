package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import org.apache.commons.lang3.Range;

import ad_astra_giselle_addon.common.content.oxygen.FluidHandlerOxygenStorage;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

public class BackpackOxygenStorage extends FluidHandlerOxygenStorage
{
	private final Range<Integer> temperatureThreshold;

	public BackpackOxygenStorage(IStorageFluidHandler fluidHandler, Range<Integer> temperatureThreshold)
	{
		super(fluidHandler);

		this.temperatureThreshold = temperatureThreshold;
	}

	@Override
	public Range<Integer> getTemperatureThreshold()
	{
		return this.temperatureThreshold;
	}

}
