import model.*;
import model.bridge.Bridge;
import model.bridge.BridgeConstruction;
import model.bridge.BridgeIdentity;
import model.bridge.BridgeMaintenance;

import java.time.Year;

public class Main
{
    public static void main(String[] args)
    {
        /*----------- Testig area -----------*/
        UTMCoordinate utmCoordinate = new UTMCoordinate(15, 30);
        Geolocation geolocation = new Geolocation("Bremen", "Bremen", FederalStates.BREMEN, utmCoordinate);
        BridgeIdentity bridgeIdentity = new BridgeIdentity("KalsBruecke", "10119", SubStructureType.PLATTENBRUECKE);
        BridgeMaintenance bridgeMaintenance = new BridgeMaintenance(2.0f, LoadIndex.LOAD_INDEX_I, "Meisterei der Teufel");
        BridgeConstruction bridgeConstruction = new BridgeConstruction(Year.of(2026), Year.of(2026), "Stahl", "UNKNOWN");
        Dimension dimension = new Dimension(15.4f, 4.4f, 67.76f);

        Bridge bridge = new Bridge(bridgeIdentity, bridgeMaintenance, bridgeConstruction, dimension, geolocation);
        System.out.println(bridge);

        /* HAllo */
    }
}
