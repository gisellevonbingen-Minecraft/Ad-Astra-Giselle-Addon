package ad_astra_giselle_addon.common.content.oxygen;

import org.jetbrains.annotations.Nullable;

import earth.terrarium.adastra.common.tags.ModFluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;

public abstract class FluidHandlerOxygenStorage implements IOxygenStorage
{
	private final IFluidHandler fluidHandler;

	protected FluidHandlerOxygenStorage(IFluidHandler fluidHandler)
	{
		this.fluidHandler = fluidHandler;
	}

	@Override
	public long extractOxygen(@Nullable LivingEntity entity, long amount, boolean simulate)
	{
		if (amount <= 0)
		{
			return 0L;
		}

		int requested = (int) Math.min(amount, Integer.MAX_VALUE);
		FluidAction action = simulate ? FluidAction.SIMULATE : FluidAction.EXECUTE;

		for (int tank = 0; tank < this.fluidHandler.getTanks(); tank++)
		{
			FluidStack fluid = this.fluidHandler.getFluidInTank(tank);

			if (fluid.is(ModFluidTags.OXYGEN))
			{
				FluidStack drained = this.fluidHandler.drain(fluid.copyWithAmount(requested), action);

				if (!drained.isEmpty())
				{
					return drained.getAmount();
				}

			}

		}

		return 0L;
	}

	@Override
	public long getOxygenAmount()
	{
		long amount = 0L;

		for (int tank = 0; tank < this.fluidHandler.getTanks(); tank++)
		{
			FluidStack fluid = this.fluidHandler.getFluidInTank(tank);

			if (fluid.is(ModFluidTags.OXYGEN))
			{
				amount += fluid.getAmount();
			}

		}

		return amount;
	}

	@Override
	public long getOxygenCapacity()
	{
		long capacity = 0L;

		for (int tank = 0; tank < this.fluidHandler.getTanks(); tank++)
		{
			capacity += this.fluidHandler.getTankCapacity(tank);
		}

		return capacity;
	}

}
