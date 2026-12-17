package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.compat.CompatibleMod;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import earth.terrarium.botarium.common.item.ItemStackHolder;
import net.minecraft.resources.ResourceLocation;

public class SophisticatedBackpacksCompat extends CompatibleMod
{
	public static final String MOD_ID = "sophisticatedbackpacks";

	public static ResourceLocation rl(String path)
	{
		return new ResourceLocation(MOD_ID, path);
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
	public IOxygenStorage getOxygenStorage(ItemStackHolder item)
	{
		return BackpackOxygenStorage.getOxygenStorage(item);
	}

}
