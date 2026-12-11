package com.dragonminez.server.world.structure.helper;

import com.dragonminez.server.world.structure.TallJigsawStructure;
import com.dragonminez.server.world.structure.DemonVillageStructure;
import com.dragonminez.server.world.structure.BossStructures.SaiyanCraterStructure;
import com.dragonminez.server.world.structure.BossStructures.GeteStarStructure;
import com.dragonminez.server.world.structure.BossStructures.GomahCampStructure;
import com.dragonminez.server.world.structure.BossStructures.GomahCradleStructure;
import com.dragonminez.server.world.structure.BossStructures.NamekRuinsStructure;
import com.dragonminez.server.world.structure.BossStructures.TreeOfMightPiece;
import com.dragonminez.server.world.structure.BossStructures.TreeOfMightStructure;
import com.dragonminez.server.world.structure.fitted.FittedTemplatePiece;
import com.dragonminez.server.world.structure.fitted.FittedTemplateStructure;
import com.dragonminez.server.world.structure.fitted.IncrementalFittedTemplateStructure;
import com.dragonminez.server.world.structure.fitted.TerrainFitPiece;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

import java.util.function.Supplier;

public class MainStructureTypes {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();

	public static final ModHolder<StructureType<TallJigsawStructure>> TALL_JIGSAW =
			structureType("tall_jigsaw", () -> () -> TallJigsawStructure.CODEC);
	public static final ModHolder<StructureType<FittedTemplateStructure>> FITTED_TEMPLATE =
			structureType("fitted_template", () -> () -> FittedTemplateStructure.CODEC);
	public static final ModHolder<StructureType<IncrementalFittedTemplateStructure>> INCREMENTAL_FITTED_TEMPLATE =
			structureType("incremental_fitted_template", () -> () -> IncrementalFittedTemplateStructure.CODEC);
	public static final ModHolder<StructureType<TreeOfMightStructure>> TREE_OF_MIGHT =
			structureType("tree_of_might", () -> () -> TreeOfMightStructure.CODEC);

	public static final ModHolder<StructureType<SaiyanCraterStructure>> SAIYAN_CRATER =
			structureType("saiyan_crater", () -> () -> SaiyanCraterStructure.CODEC);
	public static final ModHolder<StructureType<NamekRuinsStructure>> NAMEK_RUINS =
			structureType("namek_ruins", () -> () -> NamekRuinsStructure.CODEC);
	public static final ModHolder<StructureType<GeteStarStructure>> GETE_STAR =
			structureType("gete_star", () -> () -> GeteStarStructure.CODEC);
	public static final ModHolder<StructureType<DemonVillageStructure>> DEMON_VILLAGE =
			structureType("demon_village", () -> () -> DemonVillageStructure.CODEC);
	public static final ModHolder<StructureType<GomahCampStructure>> GOMAH_CAMP =
			structureType("gomah_camp", () -> () -> GomahCampStructure.CODEC);
	public static final ModHolder<StructureType<GomahCradleStructure>> GOMAH_CRADLE =
			structureType("gomah_cradle", () -> () -> GomahCradleStructure.CODEC);

	public static final ModHolder<StructurePieceType> FITTED_TEMPLATE_PIECE =
			structurePiece("fitted_template", () -> (StructurePieceType.StructureTemplateType) FittedTemplatePiece::new);
	public static final ModHolder<StructurePieceType> TERRAIN_FIT_PIECE =
			structurePiece("terrain_fit", () -> (StructurePieceType.ContextlessType) TerrainFitPiece::new);
	public static final ModHolder<StructurePieceType> TREE_OF_MIGHT_PIECE =
			structurePiece("tree_of_might", () -> (StructurePieceType.ContextlessType) TreeOfMightPiece::new);
	public static final ModHolder<StructurePieceType> SAIYAN_CRATER_PIECE =
			structurePiece("saiyan_crater", () -> (StructurePieceType.ContextlessType) SaiyanCraterStructure.Piece::new);
	public static final ModHolder<StructurePieceType> NAMEK_RUINS_PLAZA =
			structurePiece("namek_ruins_plaza", () -> (StructurePieceType.ContextlessType) NamekRuinsStructure.PlazaPiece::new);
	public static final ModHolder<StructurePieceType> NAMEK_RUINS_HOUSE =
			structurePiece("namek_ruins_house", () -> (StructurePieceType.StructureTemplateType) NamekRuinsStructure.HousePiece::new);
	public static final ModHolder<StructurePieceType> GETE_STAR_PIECE =
			structurePiece("gete_star", () -> (StructurePieceType.ContextlessType) GeteStarStructure.Piece::new);
	public static final ModHolder<StructurePieceType> DEMON_VILLAGE_BUILDING =
			structurePiece("demon_village_building", () -> (StructurePieceType.StructureTemplateType) DemonVillageStructure.BuildingPiece::new);
	public static final ModHolder<StructurePieceType> DEMON_VILLAGE_GROUND =
			structurePiece("demon_village_ground", () -> (StructurePieceType.ContextlessType) DemonVillageStructure.GroundPiece::new);
	public static final ModHolder<StructurePieceType> GOMAH_CAMP_PIECE =
			structurePiece("gomah_camp", () -> (StructurePieceType.ContextlessType) GomahCampStructure.CampPiece::new);
	public static final ModHolder<StructurePieceType> GOMAH_CRADLE_PIECE =
			structurePiece("gomah_cradle", () -> (StructurePieceType.ContextlessType) GomahCradleStructure.Piece::new);

	private static <T> ModHolder<T> structureType(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.STRUCTURE_TYPE.location(), name, factory);
	}

	private static <T> ModHolder<T> structurePiece(String name, Supplier<T> factory) {
		return REGISTRAR.register(Registries.STRUCTURE_PIECE.location(), name, factory);
	}
	/** Class-init touch: entries must be present before the registry events fire. */
	public static void register() {
	}
}
