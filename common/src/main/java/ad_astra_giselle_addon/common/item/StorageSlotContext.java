package ad_astra_giselle_addon.common.item;

import java.util.function.Consumer;
import java.util.function.Supplier;

import earth.terrarium.common_storage_lib.context.ItemContext;
import earth.terrarium.common_storage_lib.context.impl.IsolatedSlotContext;
import earth.terrarium.common_storage_lib.item.impl.noops.NoOpsItemContainer;
import earth.terrarium.common_storage_lib.resources.ResourceStack;
import earth.terrarium.common_storage_lib.resources.item.ItemResource;
import earth.terrarium.common_storage_lib.storage.base.CommonStorage;
import earth.terrarium.common_storage_lib.storage.base.StorageSlot;
import earth.terrarium.common_storage_lib.storage.util.ModifiableItemSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class StorageSlotContext implements ItemContext
{
	private final CommonStorage<ItemResource> outerContainer;
	private final StorageSlot<ItemResource> mainSlot;
	private final Supplier<ItemStack> liveGetter;
	private final Consumer<ItemStack> liveSetter;

	public static StorageSlotContext ofIsolated(ItemStack stack)
	{
		return ofContext(new IsolatedSlotContext(stack), () -> stack, $ ->
		{
		});
	}

	public static StorageSlotContext ofContext(ItemContext context, Supplier<ItemStack> liveGetter, Consumer<ItemStack> liveSetter)
	{
		return ofSlot(context.outerContainer(), context.mainSlot(), liveGetter, liveSetter);
	}

	public static StorageSlotContext ofSlot(StorageSlot<ItemResource> mainSlot, Supplier<ItemStack> liveGetter, Consumer<ItemStack> liveSetter)
	{
		return ofSlot(NoOpsItemContainer.NO_OPS, mainSlot, liveGetter, liveSetter);
	}

	public static StorageSlotContext ofSlot(CommonStorage<ItemResource> outerContainer, StorageSlot<ItemResource> mainSlot, Supplier<ItemStack> liveGetter, Consumer<ItemStack> liveSetter)
	{
		return new StorageSlotContext(outerContainer, mainSlot, liveGetter, liveSetter);
	}

	private StorageSlotContext(CommonStorage<ItemResource> outerContainer, StorageSlot<ItemResource> mainSlot, Supplier<ItemStack> liveGetter, Consumer<ItemStack> liveSetter)
	{
		this.outerContainer = outerContainer;
		this.mainSlot = mainSlot;
		this.liveGetter = liveGetter;
		this.liveSetter = liveSetter;
	}

	public ItemStack getLiveOrSlotStack()
	{
		return this.liveGetter == null ? this.getSlotStack() : this.liveGetter.get();
	}

	public Item getSlotItem()
	{
		return this.getResource().getItem();
	}

	public ItemStack getSlotStack()
	{
		return ResourceStack.toItemStack(this.mainSlot.getContents());
	}

	public ItemStack getLiveStack()
	{
		return this.liveGetter == null ? ItemStack.EMPTY : this.liveGetter.get();
	}

	public boolean setLiveOrSlotStack(ItemStack stack)
	{
		if (this.liveSetter != null)
		{
			this.liveSetter.accept(stack);
			return true;
		}
		else
		{
			return this.setSlotStack(stack);
		}

	}

	public boolean setSlotStack(ItemStack stack)
	{
		if (this.mainSlot instanceof ModifiableItemSlot modifiable)
		{
			modifiable.set(stack);
			return true;
		}

		return false;
	}

	@Override
	public CommonStorage<ItemResource> outerContainer()
	{
		return this.outerContainer;
	}

	@Override
	public StorageSlot<ItemResource> mainSlot()
	{
		return this.mainSlot;
	}

}
