package epsilon.world.blocks.lore;

import arc.Core;
import arc.scene.ui.layout.Table;
import mindustry.Vars;
import mindustry.core.GameState;
import mindustry.gen.Building;
import mindustry.gen.Icon;
import mindustry.ui.Styles;
import mindustry.world.Block;
import mindustry.world.meta.BuildVisibility;
import mindustry.ui.dialogs.BaseDialog;

// test
public class DialogBlock extends Block{
    public String imageName;
    public String dialogName;

    public DialogBlock(String name){
        super(name);
        update = true;
        breakable = false;
        configurable = true;
        replaceable = false;
        targetable = false;
        destructible = false;
        drawTeamOverlay = false;
        buildVisibility = BuildVisibility.editorOnly;
    }

    public class DialogBlockBuild extends Building{
        @Override
        public void buildConfiguration(Table table){
            table.button(Icon.eye, Styles.cleari, () -> {
                BaseDialog dialog = new BaseDialog(dialogName != null ? Core.bundle.get(dialogName) : "");
                dialog.cont.center();
                dialog.cont.image(Core.atlas.find(imageName)).center();
                dialog.addCloseButton();
                dialog.hidden(() -> {
                        Vars.state.set(GameState.State.playing);
                });
                Vars.state.set(GameState.State.paused);
                dialog.show();
            }).size(50f);
        } 
    } 
}
