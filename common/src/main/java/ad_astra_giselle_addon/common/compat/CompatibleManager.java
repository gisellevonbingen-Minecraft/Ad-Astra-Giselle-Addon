package ad_astra_giselle_addon.common.compat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.create.CreateCompat;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import ad_astra_giselle_addon.common.item.StorageSlotContext;

public class CompatibleManager
{
	private static final Delegate DELEGATE = new CompatibleManagerDelegate();

	public static final List<CompatibleMod> COMMON_MODS;
	public static final JeiCompat JEI;
	public static final ReiCompat REI;
	public static final CreateCompat Create;

	static
	{
		List<CompatibleMod> mods = new ArrayList<>();
		mods.add(JEI = new JeiCompat());
		mods.add(REI = new ReiCompat());
		mods.add(Create = new CreateCompat());

		COMMON_MODS = Collections.unmodifiableList(mods);
	}

	public final List<CompatibleMod> all_mods;
	public final List<CompatibleMod> loaded_mods;

	public CompatibleManager()
	{
		List<CompatibleMod> mods = new ArrayList<>();
		mods.addAll(COMMON_MODS);
		mods.addAll(DELEGATE.getMods());
		this.all_mods = Collections.unmodifiableList(mods);
		this.all_mods.forEach(CompatibleMod::tryLoad);
		this.loaded_mods = this.all_mods.stream().filter(CompatibleMod::isLoaded).toList();

	}

	@Nullable
	public static IOxygenStorage getOxygenStorage(StorageSlotContext slot)
	{
		return DELEGATE.getOxygenStorage(slot);
	}

	public static interface Delegate
	{
		List<CompatibleMod> getMods();

		@Nullable
		default IOxygenStorage getOxygenStorage(StorageSlotContext slot)
		{
			return null;
		}

	}

}
