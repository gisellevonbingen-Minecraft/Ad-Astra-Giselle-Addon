package ad_astra_giselle_addon.common.compat.sophisticatedbackpacks;

import java.util.List;
import java.util.function.Consumer;

import ad_astra_giselle_addon.common.util.TranslationUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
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
		super(Config.SERVER.maxUpgradesPerStorage);
	}

	public boolean canUseOnCold()
	{
		return true;
	}

	public boolean canUseOnHot()
	{
		return false;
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
	public List<UpgradeConflictDefinition> getUpgradeConflicts()
	{
		return List.of();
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
	public void appendHoverText(ItemStack item, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag)
	{
		tooltip.addAll(TranslationUtils.descriptionCanUse(this.canUseOnCold(), this.canUseOnHot()));
		super.appendHoverText(item, context, tooltip, flag);
	}

	public static class Wrapper extends UpgradeWrapperBase<Wrapper, OxygenCanUpgradeItem>
	{
		private Wrapper(IStorageWrapper storageWrapper, ItemStack upgrade, Consumer<ItemStack> upgradeSaveHandler)
		{
			super(storageWrapper, upgrade, upgradeSaveHandler);
		}

		public boolean canUseOnCold()
		{
			return this.upgradeItem.canUseOnCold();
		}

		public boolean canUseOnHot()
		{
			return this.upgradeItem.canUseOnHot();
		}

		@Override
		public boolean hideSettingsTab()
		{
			return true;
		}

	}

}
