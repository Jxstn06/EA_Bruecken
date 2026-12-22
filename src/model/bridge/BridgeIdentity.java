package model.bridge;

import model.SubStructureType;
import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeIdentity
 * @Description: Die Klasse Bridgeidentity faesst alle Identifikationsinformationen einer Bruecke zsm.
 * @unfinished: BridgeNumber als eigene Klasse, primitive Obsession!
 */
public class BridgeIdentity
{
    private final String name;
    private final String bridgeNumber;
    private final SubStructureType subStructureType;


    /**
     * Erstellt ein neues Objekt der Klasse {@link BridgeIdentity}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt.
     * @param name "Bauwerks Name" aus der CSV Datei.
     * @param bridgeNumber "Bauwerksnummer" aus der CSV Datei.
     * @param subStructureType {@link SubStructureType} "Teilbauwerksart" aus der CSV Datei
     */
    public BridgeIdentity(final String name,
                   final String bridgeNumber,
                   final SubStructureType subStructureType)
    {
        this.name             = name;
        this.bridgeNumber     = bridgeNumber;
        this.subStructureType = subStructureType;
    }

    /**
     * Gibt einen String mit den Erkennungsinformationen der Bruecke zurueck.
     * <p>
     * Das Format lautet: "Bauwerk Name | Bauwerksnummer | Teilbauwerksart"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der BridgeIdentity
     */
    @Override
    public String toString()
    {
        return String.format(Strings.BRIDGEIDENTITY_TO_STRING,
                            this.name,
                            this.bridgeNumber,
                            this.subStructureType.getLabel());
    }

    /*----------- Getter -----------*/

    public String getName()
    {
        return this.name;
    }

    public String getBridgeNumber()
    {
        return this.bridgeNumber;
    }

    public SubStructureType getSubStructureType()
    {
        return this.subStructureType;
    }
}
