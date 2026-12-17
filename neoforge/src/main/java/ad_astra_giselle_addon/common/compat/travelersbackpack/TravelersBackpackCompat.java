package ad_astra_giselle_addon.common.compat.travelersbackpack;

import org.jetbrains.annotations.Nullable;

import com.tiviacz.travelersbackpack.init.ModDataComponents;
import com.tiviacz.travelersbackpack.inventory.BackpackWrapper;
import com.tiviacz.travelersbackpack.inventory.UpgradeManager;
import com.tiviacz.travelersbackpack.inventory.menu.AbstractBackpackMenu;
import com.tiviacz.travelersbackpack.inventory.upgrades.tanks.TanksUpgrade;
import com.tiviacz.travelersbackpack.items.TravelersBackpackItem;

import ad_astra_giselle_addon.common.compat.CompatibleMod;
import ad_astra_giselle_addon.common.content.oxygen.FluidHandlerOxygenStorage;
import ad_astra_giselle_addon.common.content.oxygen.IOxygenStorage;
import ad_astra_giselle_addon.common.item.StorageSlotContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class TravelersBackpackCompat extends CompatibleMod
{
	public static final String MOD_ID = "travelersbackpack";

	public static ResourceLocation rl(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public String getModId()
	{
		return MOD_ID;
	}

	@Override
	protected void onLoad()
	{
		AddonTravelersBackpackItems.ITEMS.register();
	}

	@Nullable
	public IOxygenStorage getOxygenStorage(StorageSlotContext slot)
	{
		ItemStack backpack = slot.getLiveOrSlotStack();

		if (backpack.getItem() instanceof TravelersBackpackItem)
		{
			BackpackWrapper wrapper = BackpackWrapper.fromStack(backpack);
			UpgradeManager manager = wrapper.getUpgradeManager();
			TanksUpgrade tanks = manager.getUpgrade(TanksUpgrade.class).orElse(null);

			if (tanks == null)
			{
				return null;
			}

			OxygenCanUpgrade upgrade = manager.getUpgrade(OxygenCanUpgrade.class).orElse(null);

			if (upgrade != null && upgrade.isEnabled(upgrade))
			{
				return new BackpackOxygenStorage(tanks, upgrade);
			}

		}

		return null;
	}

	private static class BackpackOxygenStorage extends FluidHandlerOxygenStorage
	{
		private final OxygenCanUpgrade upgrade;

		private BackpackOxygenStorage(TanksUpgrade tanks, OxygenCanUpgrade upgrade)
		{
			super(tanks.getLeftTank(), tanks.getRightTank());
			this.upgrade = upgrade;
		}

		@Override
		public long extractOxygen(@Nullable LivingEntity entity, long amount, boolean simulate)
		{
			long extracted = super.extractOxygen(entity, amount, simulate);

			if (!simulate && extracted > 0 && entity instanceof ServerPlayer player && player.containerMenu instanceof AbstractBackpackMenu menu)
			{
				ItemStack backpack = this.upgrade.getWrapper().getBackpackStack();
				BackpackWrapper openBackpack = menu.getWrapper();

				if (openBackpack.getBackpackStack() == backpack)
				{
					openBackpack.sendDataToClients(ModDataComponents.UPGRADES.get());
				}

			}

			return extracted;
		}

		@Override
		public boolean canUseOnCold()
		{
			return this.upgrade.canUseOnCold();
		}

		@Override
		public boolean canUseOnHot()
		{
			return this.upgrade.canUseOnHot();
		}

	}

}
