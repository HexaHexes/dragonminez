package com.dragonminez.common.init.fluid;

import com.dragonminez.common.init.MainFluids;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;
import java.util.function.Supplier;

/**
 * The neoforge node's {@link FluidWiring}: builds each source/flowing pair as
 * vanilla {@link FlowingFluid} subclasses (1.20.1 vanilla has no
 * {@code Properties} bundle - that's Forge's {@code ForgeFlowingFluid} addition),
 * parameterized by the {@link MainFluids} holder pairs (issue
 * HexaHexes/dragonminez#111).
 *
 * <p><strong>Interim gaps</strong>, each waiting on an excluded subsystem: the
 * fluid <em>blocks</em> ({@code createLegacyBlock} maps to air - the real
 * blocks arrive with {@code MainBlocks}, until then the fluids register so
 * registry sync and the water tags resolve, and nothing places them so they
 * never spread), and the <em>buckets</em> ({@code getBucket} maps to air,
 * same reason). The spread/tick/explosion constants mirror the forge pin.
 */
public class NeoForgeFluidWiring implements FluidWiring {

	@Override
	public Supplier<FlowingFluid> healingSource() {
		return Healing.Source::new;
	}

	@Override
	public Supplier<FlowingFluid> healingFlowing() {
		return Healing.Flowing::new;
	}

	@Override
	public Supplier<FlowingFluid> namekSource() {
		return NamekWater.Source::new;
	}

	@Override
	public Supplier<FlowingFluid> namekFlowing() {
		return NamekWater.Flowing::new;
	}

	/** The shared behavior of the mod's fluids: water-like movement, mod-controlled conversion. */
	abstract static class Base extends FlowingFluid {

		/** The flowing variant's holder, for {@link #getFlowing()}. */
		protected abstract Supplier<Fluid> flowing();

		/** The source variant's holder, for {@link #getSource()}. */
		protected abstract Supplier<Fluid> source();

		@Override
		public Fluid getFlowing() {
			return flowing().get();
		}

		@Override
		public Fluid getSource() {
			return source().get();
		}

		@Override
		public boolean isSame(Fluid fluid) {
			return fluid == source().get() || fluid == flowing().get();
		}

		@Override
		public Item getBucket() {
			// Interim: the buckets register with MainItems (SCC-gated).
			return Items.AIR;
		}

		@Override
		protected BlockState createLegacyBlock(FluidState state) {
			// Interim: the fluid blocks register with MainBlocks (SCC-gated).
			// Nothing places these fluids until then, so the mapping is never hit.
			return Blocks.AIR.defaultBlockState();
		}

		@Override
		protected boolean canConvertToSource(net.minecraft.world.level.Level level) {
			// The mod's fluids are finite by design (no infinite-source exploit).
			return false;
		}

		@Override
		protected void beforeDestroyingBlock(LevelAccessor level, BlockPos pos, BlockState state) {
			// Water's semantics: the displaced block drops its loot.
			var be = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
			net.minecraft.world.level.block.Block.dropResources(state, level, pos, be);
		}

		@Override
		public int getTickDelay(LevelReader level) {
			return 5;
		}

		@Override
		protected float getExplosionResistance() {
			return 100.0F;
		}

		@Override
		protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
			return direction == Direction.DOWN && !fluid.isSame(this);
		}

		@Override
		public Optional<net.minecraft.sounds.SoundEvent> getPickupSound() {
			return Optional.of(SoundEvents.BUCKET_FILL);
		}

	}

	/** The healing fluid pair. */
	abstract static class Healing extends Base {

		@Override
		protected Supplier<Fluid> flowing() {
			return () -> MainFluids.FLOWING_HEALING.get();
		}

		@Override
		protected Supplier<Fluid> source() {
			return () -> MainFluids.SOURCE_HEALING.get();
		}

		@Override
		protected int getSlopeFindDistance(LevelReader level) {
			return 4;
		}

		@Override
		protected int getDropOff(LevelReader level) {
			return 1;
		}

		static class Source extends Healing {
			@Override
			public boolean isSource(FluidState state) {
				return true;
			}

			@Override
			public int getAmount(FluidState state) {
				return 8;
			}
		}

		static class Flowing extends Healing {
			@Override
			public boolean isSource(FluidState state) {
				return false;
			}

			@Override
			public int getAmount(FluidState state) {
				return state.getValue(LEVEL);
			}
		}
	}

	/** The namek-water fluid pair. */
	abstract static class NamekWater extends Base {

		@Override
		protected Supplier<Fluid> flowing() {
			return () -> MainFluids.FLOWING_NAMEK.get();
		}

		@Override
		protected Supplier<Fluid> source() {
			return () -> MainFluids.SOURCE_NAMEK.get();
		}

		@Override
		protected int getSlopeFindDistance(LevelReader level) {
			return 4;
		}

		@Override
		protected int getDropOff(LevelReader level) {
			return 1;
		}

		static class Source extends NamekWater {
			@Override
			public boolean isSource(FluidState state) {
				return true;
			}

			@Override
			public int getAmount(FluidState state) {
				return 8;
			}
		}

		static class Flowing extends NamekWater {
			@Override
			public boolean isSource(FluidState state) {
				return false;
			}

			@Override
			public int getAmount(FluidState state) {
				return state.getValue(LEVEL);
			}
		}
	}
}
