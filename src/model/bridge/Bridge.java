package model.bridge;

import model.Dimension;
import model.Geolocation;
import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: Bridge
 * @Description: Die vollstaendige Bruecken Klasse, um ein Objekt der Klasse: {@link Bridge} zu instanziieren.
 */
public class Bridge
{
    private final BridgeIdentity bridgeidentity;
    private final BridgeMaintenance bridgeMaintenance;
    private final BridgeConstruction bridgeConstruction;
    private final Dimension dimension;
    private final Geolocation geolocation;

    /**
     * Erstellt ein neues Objekt der Klasse {@link Bridge}
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt.
     * @param bridgeIdentity {@link BridgeIdentity}
     * @param bridgeMaintenance {@link BridgeMaintenance}
     * @param bridgeConstruction {@link BridgeConstruction}
     * @param dimension {@link Dimension}
     * @param geolocation {@link Geolocation}
     */
    public Bridge(final BridgeIdentity bridgeIdentity,
                  final BridgeMaintenance bridgeMaintenance,
                  final BridgeConstruction bridgeConstruction,
                  final Dimension dimension,
                  final Geolocation geolocation)
    {
        this.bridgeidentity     = bridgeIdentity;
        this.bridgeMaintenance  = bridgeMaintenance;
        this.bridgeConstruction = bridgeConstruction;
        this.dimension          = dimension;
        this.geolocation        = geolocation;
    }

    /**
     * Gibt die eine Objekt {@link Bridge} als String formatiert zurueck.
     * <p>
     * Das Format lautet: <p></p>
     * "{@link BridgeIdentity} |
     * {@link BridgeMaintenance} |
     * {@link BridgeConstruction} |
     * {@link Dimension} |
     * {@link Geolocation}"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der Geolocation
     */
    @Override
    public String toString()
    {
        return String.format(Strings.BRIDGE_TO_STRING,
                            this.bridgeidentity,
                            this.bridgeMaintenance,
                            this.bridgeConstruction,
                            this.dimension,
                            this.geolocation);
    }

    /*----------- Getter -----------*/

    public BridgeIdentity getBridgeidentity()
    {
        return this.bridgeidentity;
    }

    public BridgeMaintenance getBridgeMaintenance()
    {
        return this.bridgeMaintenance;
    }

    public BridgeConstruction getBridgeConstruction()
    {
        return this.bridgeConstruction;
    }

    public Dimension getDimension()
    {
        return this.dimension;
    }

    public Geolocation getGeolocation()
    {
        return this.geolocation;
    }
}