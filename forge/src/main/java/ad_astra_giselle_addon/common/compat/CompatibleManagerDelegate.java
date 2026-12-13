package ad_astra_giselle_addon.common.compat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.atm.AllthemodiumCompat;
import ad_astra_giselle_addon.common.compat.curios.CuriosCompat;
import ad_astra_giselle_addon.common.compat.mekanism.MekanismCompat;
import ad_astra_giselle_addon.common.compat.pneumaticcraft.PneumaticCraftCompat;
import ad_astra_giselle_addon.common.compat.redstonearsenal.RedstoneArsenalCompat;
import ad_astra_giselle_addon.common.compat.sophisticatedbackpacks.SophisticatedBackpacksCompat;
import ad_astra_giselle_addon.common.compat.tconstruct.TConstructCompat;
import ad_astra_giselle_addon.common.compat.travelersbackpack.TravelersBackpackCompat;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import earth.terrarium.botarium.common.item.ItemStackHolder;

public class CompatibleManagerDelegate implements CompatibleManager.Delegate
{
	public static final List<CompatibleMod> MODS;
	public static final CuriosCompat CURIOS;
	public static final MekanismCompat MEKANISM;
	public static final PneumaticCraftCompat PNEUMATICCRAFT;
	public static final RedstoneArsenalCompat REDSTONE_ARSENAL;
	public static final TConstructCompat TCONSTRUCT;
	public static final AllthemodiumCompat ALL_THE_MODIUM;
	public static final SophisticatedBackpacksCompat SOPHISTICATED_BACKPACKS;
	public static final TravelersBackpackCompat TRAVELERS_BACKPACK;

	static
	{
		List<CompatibleMod> mods = new ArrayList<>();
		mods.add(CURIOS = new CuriosCompat());
		mods.add(MEKANISM = new MekanismCompat());
		mods.add(PNEUMATICCRAFT = new PneumaticCraftCompat());
		mods.add(REDSTONE_ARSENAL = new RedstoneArsenalCompat());
		mods.add(TCONSTRUCT = new TConstructCompat());
		mods.add(ALL_THE_MODIUM = new AllthemodiumCompat());
		mods.add(SOPHISTICATED_BACKPACKS = new SophisticatedBackpacksCompat());
		mods.add(TRAVELERS_BACKPACK = new TravelersBackpackCompat());

		MODS = Collections.unmodifiableList(mods);
	}

	@Override
	public List<CompatibleMod> getMods()
	{
		return MODS;
	}

	@Override
	@Nullable
	public IOxygenStorage getOxygenStorage(ItemStackHolder item)
	{
		if (TRAVELERS_BACKPACK.isLoaded())
		{
			IOxygenStorage storage = TRAVELERS_BACKPACK.getOxygenStorage(item);
			if (storage != null)
			{
				return storage;
			}

		}

		if (SOPHISTICATED_BACKPACKS.isLoaded())
		{
			IOxygenStorage storage = SOPHISTICATED_BACKPACKS.getOxygenStorage(item);

			if (storage != null)
			{
				return storage;
			}

		}

		return null;
	}

}
