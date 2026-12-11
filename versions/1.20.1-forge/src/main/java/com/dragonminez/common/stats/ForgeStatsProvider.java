package com.dragonminez.common.stats;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * The forge node's capability provider for {@link StatsData} (issue
 * HexaHexes/dragonminez#111). Extracted from the pre-migration {@code StatsProvider},
 * which became the loader-neutral accessor; this class keeps the exact attachment,
 * serialization, and invalidation behavior the forge line has always had.
 */
public class ForgeStatsProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {

	private final StatsData data;
	private final LazyOptional<StatsData> optional;

	public ForgeStatsProvider(Player player) {
		this.data = new StatsData(player);
		this.optional = LazyOptional.of(() -> data);
	}

	@NotNull
	@Override
	public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
		if (cap == StatsCapability.INSTANCE) {
			return this.optional.cast();
		}
		return LazyOptional.empty();
	}

	void invalidate() {
		this.optional.invalidate();
	}

	@Override
	public CompoundTag serializeNBT() {
		return data.save();
	}

	@Override
	public void deserializeNBT(CompoundTag nbt) {
		try {
			data.load(nbt);
		} catch (ClassNotFoundException e) {
			// Contain it at the boundary: the load already applied what it could and the missing
			// section keeps its defaults, so rethrowing as a RuntimeException only widened one
			// bad field into a total player-record failure.
			LogUtil.error(Env.COMMON, "Player data contained unloadable quest sections: {}", e.getMessage());
		}
	}
}
