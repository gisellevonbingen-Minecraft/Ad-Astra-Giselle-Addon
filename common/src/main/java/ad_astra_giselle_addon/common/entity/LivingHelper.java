package ad_astra_giselle_addon.common.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import ad_astra_giselle_addon.common.item.StorageSlotContext;
import earth.terrarium.common_storage_lib.context.impl.PlayerContext;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;

public class LivingHelper
{
	private static final LivingHelper.Delegate DELEGATE = new LivingHelperDelegate();

	public static boolean isPlayingMode(LivingEntity living)
	{
		if (living instanceof Player player)
		{
			return !player.isCreative() && !player.isSpectator();
		}
		else
		{
			return true;
		}

	}

	// TODO: Support LivingEntity
	public static List<StorageSlotContext> getSlots(Player living)
	{
		List<StorageSlotContext> list = new ArrayList<>();
		list.addAll(getEquipmentSlots(living));
		list.addAll(DELEGATE.getExtraEquipmentSlots(living));
		return list;
	}

	// TODO: Support LivingEntity
	public static List<StorageSlotContext> getEquipmentSlots(Player living)
	{
		List<StorageSlotContext> list = new ArrayList<>();

		// TODO : Fix
		for (EquipmentSlot equipmentSlot : EquipmentSlot.values())
		{
			StorageSlotContext itemSlot = getEquipmentSlot(living, equipmentSlot);

			if (itemSlot != null)
			{
				list.add(itemSlot);
			}

		}

		return list;
	}

	public static StorageSlotContext getInteractionHand(Player living, InteractionHand hand)
	{
		return StorageSlotContext.ofContext(PlayerContext.ofHand(living, hand), () -> living.getItemInHand(hand), stack -> living.setItemInHand(hand, stack));
	}

	@Nullable
	public static StorageSlotContext getEquipmentSlot(Player living, EquipmentSlot slot)
	{
		if (slot.getType() == EquipmentSlot.Type.HAND)
		{
			if (slot == EquipmentSlot.MAINHAND)
			{
				return getInteractionHand(living, InteractionHand.MAIN_HAND);
			}
			else if (slot == EquipmentSlot.OFFHAND)
			{
				return getInteractionHand(living, InteractionHand.OFF_HAND);
			}

		}
		else if (slot.getType() == Type.HUMANOID_ARMOR)
		{
			if (slot == EquipmentSlot.FEET || slot == EquipmentSlot.LEGS || slot == EquipmentSlot.CHEST || slot == EquipmentSlot.HEAD)
			{
				PlayerContext context = PlayerContext.ofSlot(living, Inventory.INVENTORY_SIZE + slot.getIndex());
				return StorageSlotContext.ofContext(context, () -> living.getItemBySlot(slot), stack -> living.setItemSlot(slot, stack));
			}

		}

		return null;
	}

	// TODO : Support LivingEntity
	public static List<StorageSlotContext> getInventorySlots(Player living)
	{
		List<StorageSlotContext> list = new ArrayList<>();

		for (int i = 0; i < living.getInventory().getContainerSize(); i++)
		{
			list.add(getInventorySlot(living, i));
		}

		list.addAll(DELEGATE.getExtraEquipmentSlots(living));
		return list;
	}

	public static StorageSlotContext getInventorySlot(Player living, int slot)
	{
		return StorageSlotContext.ofContext(PlayerContext.ofSlot(living, slot), () -> living.getInventory().getItem(slot), stack -> living.getInventory().setItem(slot, stack));
	}

	public static interface Delegate
	{
		default List<StorageSlotContext> getExtraEquipmentSlots(LivingEntity living)
		{
			return Collections.emptyList();
		}

	}

}
