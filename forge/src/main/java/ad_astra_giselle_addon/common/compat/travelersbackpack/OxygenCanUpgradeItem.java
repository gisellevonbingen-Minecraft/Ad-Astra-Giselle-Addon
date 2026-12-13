package ad_astra_giselle_addon.common.compat.travelersbackpack;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.function.TriFunction;

import com.tiviacz.travelersbackpack.inventory.UpgradeManager;
import com.tiviacz.travelersbackpack.inventory.upgrades.UpgradeBase;
import com.tiviacz.travelersbackpack.items.upgrades.UpgradeItem;

import ad_astra_giselle_addon.common.util.TranslationUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class OxygenCanUpgradeItem extends UpgradeItem
{
	public OxygenCanUpgradeItem(Item.Properties properties)
	{
		super(properties.stacksTo(1), null);
	}

	@Override
	public Class<? extends UpgradeBase<?>> getUpgradeClass()
	{
		return OxygenCanUpgrade.class;
	}

	@Override
	public TriFunction<UpgradeManager, Integer, ItemStack, Optional<? extends UpgradeBase<?>>> getUpgrade()
	{
		return (manager, slot, stack) -> Optional.of(new OxygenCanUpgrade(manager, slot, this.canUseOnCold(), this.canUseOnHot()));
	}

	@Override
	public boolean requiresEquippedBackpack()
	{
		return false;
	}

	@Override
	public boolean hasBlockFunctionality()
	{
		return false;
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
	public void appendHoverText(ItemStack item, Level level, List<Component> tooltip, TooltipFlag flag)
	{
		super.appendHoverText(item, level, tooltip, flag);

		tooltip.add(Component.translatable(this.getDescriptionId() + ".tooltip"));
		tooltip.addAll(TranslationUtils.descriptionCanUse(this.canUseOnCold(), this.canUseOnHot()));
	}

}
