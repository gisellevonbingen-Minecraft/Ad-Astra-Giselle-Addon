package ad_astra_giselle_addon.common.content.oxygen;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.fluid.FluidPredicates;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;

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

			if (FluidPredicates.isOxygen(fluid.getFluid()))
			{
				FluidStack drained = this.fluidHandler.drain(new FluidStack(fluid, requested), action);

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

			if (FluidPredicates.isOxygen(fluid.getFluid()))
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
