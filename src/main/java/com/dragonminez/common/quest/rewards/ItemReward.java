package com.dragonminez.common.quest.rewards;

import com.dragonminez.common.quest.QuestReward;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.RLCompat;

@Getter
public class ItemReward extends QuestReward {
	private final String itemId;
	private final int count;

	public ItemReward(ItemStack itemStack) {
		super(RewardType.ITEM);
		this.itemId = BuiltInRegistries.ITEM.getKey(itemStack.getItem()).toString();
		this.count = itemStack.getCount();
	}

	@Override
	public void giveReward(ServerPlayer player) {
		giveReward(player, 1.0);
	}

	@Override
	public void giveReward(ServerPlayer player, double rewardMultiplier) {
		Item item = BuiltInRegistries.ITEM.get(RLCompat.create(itemId));
		if (item == null) return;
		int scaledCount = scaledCount(rewardMultiplier);
		if (scaledCount <= 0) return;
		ItemStack stack = new ItemStack(item, scaledCount);
		player.getInventory().add(stack);
		if (!stack.isEmpty()) {
			ItemEntity drop = player.drop(stack, false);
			if (drop != null) drop.setNoPickUpDelay();
		}
	}

	public int scaledCount(double rewardMultiplier) {
		if (count <= 0) return 0;
		return Math.max(1, (int) Math.round(count * rewardMultiplier));
	}

	@Override
	public Component getDescription() {
		return describe(count);
	}

	@Override
	public Component getDescription(double rewardMultiplier) {
		return describe(scaledCount(rewardMultiplier));
	}

	private Component describe(int shownCount) {
		return Component.translatable(
				"gui.dragonminez.quests.rewards.item",
				shownCount,
				itemName()
		);
	}

	public MutableComponent itemName() {
		ResourceLocation id = RLCompat.tryParse(itemId);
		if (id == null) return Component.literal(itemId);
		Item item = BuiltInRegistries.ITEM.get(id);
		if (item == null || item == Items.AIR) return Component.translatable("item." + id.toLanguageKey());
		return new ItemStack(item).getHoverName().copy();
	}
}
