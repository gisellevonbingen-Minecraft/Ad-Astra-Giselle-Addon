package ad_astra_giselle_addon.common.content.oxygen;

import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Stream;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.CompatibleManager;
import ad_astra_giselle_addon.common.compat.create.BacktankOxygenStorage;
import ad_astra_giselle_addon.common.entity.LivingHelper;
import ad_astra_giselle_addon.common.item.CreativeOxygenCanItem;
import ad_astra_giselle_addon.common.item.ItemStackReference;
import ad_astra_giselle_addon.common.item.OxygenCanItem;
import ad_astra_giselle_addon.common.registry.AddonTags;
import earth.terrarium.adastra.api.systems.TemperatureApi;
import earth.terrarium.adastra.common.registry.ModFluids;
import earth.terrarium.botarium.common.fluid.base.FluidContainer;
import earth.terrarium.botarium.common.fluid.base.FluidHolder;
import earth.terrarium.botarium.common.item.ItemStackHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

public class OxygenStorageUtils
{
	/**
	 *
	 * @param living
	 * @return 0..1, Double.MAX_VALUE
	 */
	public static OptionalDouble getStoredRatio(LivingEntity living)
	{
		return getStoredRatio(stream(living));
	}

	/**
	 *
	 * @param living
	 * @return 0..1, Double.MAX_VALUE
	 */
	public static OptionalDouble getStoredRatio(Stream<ItemStackHolder> items)
	{
		ItemStackHolder[] array = items.toArray(ItemStackHolder[]::new);

		for (ItemStackHolder stack : array)
		{
			if (isInfinifySource(stack.getStack()))
			{
				return OptionalDouble.of(Double.POSITIVE_INFINITY);
			}

		}

		long stored = 0L;
		long capacity = 0L;

		for (ItemStackHolder item : array)
		{
			if (item.getStack().getItem() instanceof CreativeOxygenCanItem)
			{
				continue;
			}

			IOxygenStorage oxygenStorage = OxygenStorageUtils.get(item);

			if (oxygenStorage != null)
			{
				stored += oxygenStorage.getOxygenAmount();
				capacity += oxygenStorage.getOxygenCapacity();
			}

		}

		if (capacity == 0L)
		{
			return OptionalDouble.empty();
		}
		else
		{
			return OptionalDouble.of((double) stored / capacity);
		}

	}

	@Nullable
	public static IOxygenStorage firstExtractable(LivingEntity living, long extracting)
	{
		return streamExtractable(living, extracting).findFirst().orElse(null);
	}

	@Nullable
	public static Stream<ItemStackHolder> stream(LivingEntity living)
	{
		Level level = living.level();
		BlockPos pos = living.blockPosition();
		boolean isCold = TemperatureApi.API.isCold(level, pos);
		boolean isHot = TemperatureApi.API.isHot(level, pos);
		List<ItemStackReference> items = LivingHelper.getInventoryItems(living);

		return Stream.concat(items.stream().filter(item ->
		{
			return isInfinifySource(item.getStack());
		}), items.stream().filter(item ->
		{
			return !(item.getStack().getItem() instanceof CreativeOxygenCanItem);
		}).filter(item ->
		{
			var oxygenStorage = OxygenStorageUtils.get(item);
			return oxygenStorage != null && oxygenStorage.canUse(isCold, isHot);
		}));
	}

	@Nullable
	public static Stream<IOxygenStorage> streamExtractable(LivingEntity living, long extracting)
	{
		return stream(living).map(OxygenStorageUtils::get).filter(oxygenStorage ->
		{
			long extract = oxygenStorage.extractOxygen(living, extracting, true);
			return extract >= extracting;
		});
	}

	public static boolean isInfinifySource(ItemStack item)
	{
		return item.getItem() instanceof CreativeOxygenCanItem type && !type.getFluidContainer(item).isEmpty();
	}

	@Nullable
	public static IOxygenStorage get(ItemStackHolder item)
	{
		IOxygenCharger oxygenCharger = OxygenChargerUtils.get(item);

		if (oxygenCharger != null)
		{
			return oxygenCharger;
		}

		if (item.getStack().getItem() instanceof IOxygenStorageItem oxygenStorageItem)
		{
			return oxygenStorageItem.getOxygenStorage(item);
		}

		if (CompatibleManager.Create.isLoaded())
		{
			var storage = BacktankOxygenStorage.getOxygenStroage(item);

			if (storage != null)
			{
				return storage;
			}

		}

		if (item.getStack().is(AddonTags.Items.OXYGEN_STORAGES))
		{
			FluidContainer fluidContainer = FluidContainer.of(item);

			if (fluidContainer != null)
			{
				ItemStack stack = item.getStack();
				boolean canUseOnCold = stack.is(AddonTags.Items.OXYGEN_STORAGES_COLD);
				boolean canUseOnHot = stack.is(AddonTags.Items.OXYGEN_STORAGES_HOT);
				return new FluidContainerOxygenStorage(fluidContainer, canUseOnCold, canUseOnHot);
			}

		}

		return CompatibleManager.getOxygenStorage(item);
	}

	public static long insert(LivingEntity living, long amount)
	{
		for (ItemStackReference item : LivingHelper.getSlotItems(living))
		{
			if (amount <= 0)
			{
				break;
			}
			else if (item.getStack().getItem() instanceof OxygenCanItem)
			{
				FluidContainer tank = FluidContainer.of(item);
				FluidHolder containedStack = tank.getFirstFluid();
				Fluid insertingFluid = ModFluids.OXYGEN.get();

				if (!containedStack.isEmpty())
				{
					insertingFluid = containedStack.getFluid();
				}

				FluidHolder inserting = FluidHolder.of(insertingFluid, amount, null);
				long inserted = tank.insertFluid(inserting, false);
				amount -= inserted;
			}

		}

		return amount;
	}

	private OxygenStorageUtils()
	{

	}

}
