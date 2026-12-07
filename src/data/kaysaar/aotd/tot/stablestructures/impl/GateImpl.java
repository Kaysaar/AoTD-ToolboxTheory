package data.kaysaar.aotd.tot.stablestructures.impl;

import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import data.kaysaar.aotd.tot.ids.AoTDTags;
import data.kaysaar.aotd.tot.misc.AoTDToolboxMisc;
import data.kaysaar.aotd.tot.stablestructures.AoTDStableStructureImpl;
import data.kaysaar.aotd.tot.ui.starsystems.stuctures.map.ChooseOrbitForBuildingMap;
import data.kaysaar.aotd.tot.ui.starsystems.stuctures.map.StructureLocationPicker;

public class GateImpl extends AoTDStableStructureImpl {
    @Override
    public String getName() {
        return currentlyAssignedToken == null ? super.getName() : currentlyAssignedToken.getName();
    }

    @Override
    public String getImageName() {
        if (currentlyAssignedToken != null && currentlyAssignedToken.getCustomInteractionDialogImageVisual() != null) {
            return currentlyAssignedToken.getCustomInteractionDialogImageVisual().getSpriteName();
        }
        return super.getImageName();
    }

    @Override
    public StructureLocationPicker createLocationPicker(float width, float height, StarSystemAPI system) {
        ChooseOrbitForBuildingMap picker = new ChooseOrbitForBuildingMap(width, height, system, id);
        picker.getOrbitComponent().setClampPlanetOrbitRadius(false);
        return picker;
    }

    @Override
    public boolean isAvailableToBuild(StarSystemAPI system, FactionAPI faction) {
        return system != null && system.hasTag(AoTDTags.AOTD_HOD_SYSTEM_PREVIEW)
                && system.getEntitiesWithTag(Tags.GATE).isEmpty();
    }

    @Override
    public boolean showWhenUnavailable(StarSystemAPI system, FactionAPI faction) {
        return false;
    }

    @Override
    public boolean canBeShutDown() {
        return false;
    }

    @Override
    public int getSystemStructureCapacityBonus() {
        return AoTDToolboxMisc.shouldIgnoreSystemStructure(currentlyAssignedToken) ? 0 : 1;
    }

    @Override
    public String getSystemStructureCapacityModifierName() {
        return getName();
    }
}
