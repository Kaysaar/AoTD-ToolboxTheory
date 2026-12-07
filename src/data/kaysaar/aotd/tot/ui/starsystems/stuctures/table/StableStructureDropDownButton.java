package data.kaysaar.aotd.tot.ui.starsystems.stuctures.table;

import ashlib.data.plugins.ui.models.DropDownButton;
import ashlib.data.plugins.ui.plugins.UITableImpl;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.ui.CustomPanelAPI;
import data.kaysaar.aotd.tot.misc.AoTDToolboxMisc;
import com.fs.starfarer.api.util.Misc;
import data.kaysaar.aotd.tot.stablestructures.AoTDStableStructureSpec;
import data.kaysaar.aotd.tot.ui.warehouses.components.WarehouseCustomButton;

import java.util.ArrayList;

public class StableStructureDropDownButton extends DropDownButton {
    AoTDStableStructureSpec spec;
    StarSystemAPI systemAPI;
    private final float minHeight;
    private CustomPanelAPI cost;
    public StableStructureDropDownButton(UITableImpl tableOfReference, float width, float height, float maxWidth, float maxHeight, AoTDStableStructureSpec spec, StarSystemAPI systemAPI) {
        super(tableOfReference, width, height, maxWidth, maxHeight, false);
        this.minHeight = height;
        this.spec = spec;
        this.systemAPI = systemAPI;
    }

    @Override
    public void createUI() {
        var impl = spec.getImplClassInstance();
        cost = AoTDToolboxMisc.createCostSection(width - StableStructureTable.getStartingX("buildCost"), 0f,
                impl.getUpfrontBuildCostResources(), impl.getUpfrontBuildCostCredits());
        height = Math.max(minHeight, cost.getHeight() + 4f);
        mainPanel.getPosition().setSize(width, height);
        super.createUI();
    }

    @Override
    public void createUIContent() {
        if (buttons == null) {
            buttons = new ArrayList<>();

        }
        mainButton = new StableStructureButton(width,height,spec,0f, Misc.getBasePlayerColor(),Misc.getDarkPlayerColor(),Misc.getBrightPlayerColor(),systemAPI);
        ((StableStructureButton) mainButton).cost = cost;
        mainButton.createUI();
        tooltipOfImpl.addCustom(mainButton.getPanel(),5f).getPosition().inTL(0,0);
    }
}
