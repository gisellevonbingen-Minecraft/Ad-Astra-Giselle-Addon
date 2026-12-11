package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import java.util.List;
import java.util.function.Consumer;

import org.apache.commons.lang3.Range;

import ad_astra_giselle_addon.common.registry.AddonTabs;
import ad_astra_giselle_addon.common.util.TranslationUtils;
import earth.terrarium.ad_astra.common.item.armor.SpaceSuit;
import earth.terrarium.ad_astra.common.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.p3pp3rf1y.sophisticatedbackpacks.Config;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeGroup;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeItemBase;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeType;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeWrapperBase;

public class OxygenCanUpgradeItem extends UpgradeItemBase<OxygenCanUpgradeItem.Wrapper>
{
	public static final UpgradeType<Wrapper> UPGRADE_TYPE = new UpgradeType<>(Wrapper::new);
	public static final UpgradeGroup UPGRADE_GROUP = new UpgradeGroup("spbackbacks_oxygen_can_upgrade", "item.ad_astra_giselle_addon.spbackbacks_oxygen_can_upgrade");

	public OxygenCanUpgradeItem()
	{
		super(AddonTabs.tab_main, Config.SERVER.maxUpgradesPerStorage);
	}

	public Range<Integer> getTemperatureThreshold()
	{
		return ((SpaceSuit) ModItems.SPACE_SUIT.get()).getTemperatureThreshold();
	}

	@Override
	public UpgradeType<Wrapper> getType()
	{
		return UPGRADE_TYPE;
	}

	@Override
	public UpgradeGroup getUpgradeGroup()
	{
		return UPGRADE_GROUP;
	}

	@Override
	public int getUpgradesPerStorage(String storageType)
	{
		return Math.min(1, super.getUpgradesPerStorage(storageType));
	}

	@Override
	public int getUpgradesInGroupPerStorage(String storageType)
	{
		return Math.min(1, super.getUpgradesInGroupPerStorage(storageType));
	}

	@Override
	public void appendHoverText(ItemStack item, Level level, List<Component> tooltip, TooltipFlag flag)
	{
		Range<Integer> temperatureThreshold = this.getTemperatureThreshold();

		if (temperatureThreshold != null)
		{
			tooltip.add(TranslationUtils.descriptionTemperatureRange(temperatureThreshold));
		}

		super.appendHoverText(item, level, tooltip, flag);
	}

	public static class Wrapper extends UpgradeWrapperBase<Wrapper, OxygenCanUpgradeItem>
	{
		private Wrapper(IStorageWrapper storageWrapper, ItemStack upgrade, Consumer<ItemStack> upgradeSaveHandler)
		{
			super(storageWrapper, upgrade, upgradeSaveHandler);
		}

		public Range<Integer> getTemperatureThreshold()
		{
			return this.upgradeItem.getTemperatureThreshold();
		}

		@Override
		public boolean hideSettingsTab()
		{
			return true;
		}

	}

}
