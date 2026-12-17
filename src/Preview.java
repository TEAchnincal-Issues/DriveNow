import ui.App;
import ui.screens.BrowseVehiclesPanel;

public class Preview {

    public static void main(String[] args) {
        App.open(new BrowseVehiclesPanel(null, "U001"));
    }
}
