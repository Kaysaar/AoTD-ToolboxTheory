package data.kaysaar.aotd.tot.ui.starsystems.stuctures.widget;

import ashlib.data.plugins.ui.models.BasePopUpDialog;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import data.kaysaar.aotd.tot.stablestructures.AoTDStableStructureConstruction;

public class ClaimStructureInfoPopUp extends BasePopUpDialog {
    private final SectorEntityToken token;

    public ClaimStructureInfoPopUp(SectorEntityToken token) {
        super("Claim Structure");
        this.token = token;
        confirmButtonText = "Claim";
    }

    @Override
    public void createContentForDialog(TooltipMakerAPI tooltip, float width) {
        tooltip.setParaInsigniaLarge();
        tooltip.addPara("Claim %s for your faction?", 5f, Misc.getHighlightColor(), token.getName());
        tooltip.addPara("Your faction owns this system, so claiming the structure will not affect relations with other factions.", 10f);
    }

    @Override
    public void applyConfirmScript() {
        AoTDStableStructureConstruction.claimStructure(token);
    }
}
