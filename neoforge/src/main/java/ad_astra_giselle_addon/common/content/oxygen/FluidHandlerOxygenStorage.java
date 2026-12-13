package ad_astra_giselle_addon.common.content.oxygen;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.fluid.FluidPredicates;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;

public abstract class FluidHandlerOxygenStorage implements IOxygenStorage
{
	private final IFluidHandler[] fluidHandlers;

	protected FluidHandlerOxygenStorage(IFluidHandler... fluidHandlers)
	{
		this.fluidHandlers = fluidHandlers;
	}

	@Override
	public long extractOxygen(@Nullable LivingEntity entity, long amount, boolean simulate)
	{
		if (amount <= 0)
		{
			return 0L;
		}

		FluidAction action = simulate ? FluidAction.SIMULATE : FluidAction.EXECUTE;
		long extracted = 0L;

		for (IFluidHandler handler : this.fluidHandlers)
		{
			int requested = (int) Math.min(amount - extracted, Integer.MAX_VALUE);
			extracted += this.drainOxygen(handler, requested, action);

			if (extracted >= amount)
			{
				break;
			}

		}

		return extracted;
	}

	private int drainOxygen(IFluidHandler handler, int requested, FluidAction action)
	{
		for (int tank = 0; tank < handler.getTanks(); tank++)
		{
			FluidStack fluid = handler.getFluidInTank(tank);

			if (FluidPredicates.isOxygen(fluid.getFluid()))
			{
				FluidStack drained = handler.drain(fluid.copyWithAmount(requested), action);

				if (!drained.isEmpty())
				{
					return drained.getAmount();
				}

			}

		}

		return 0;
	}

	@Override
	public long getOxygenAmount()
	{
		long amount = 0L;

		for (IFluidHandler handler : this.fluidHandlers)
		{
			for (int tank = 0; tank < handler.getTanks(); tank++)
			{
				FluidStack fluid = handler.getFluidInTank(tank);

				if (FluidPredicates.isOxygen(fluid.getFluid()))
				{
					amount += fluid.getAmount();
				}

			}

		}

		return amount;
	}

	@Override
	public long getOxygenCapacity()
	{
		long capacity = 0L;

		for (IFluidHandler handler : this.fluidHandlers)
		{
			for (int tank = 0; tank < handler.getTanks(); tank++)
			{
				capacity += handler.getTankCapacity(tank);
			}

		}

		return capacity;
	}

}
