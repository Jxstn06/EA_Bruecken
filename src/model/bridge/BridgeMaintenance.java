package model.bridge;

import model.LoadIndex;
import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeMaintenance
 * @Description: Die Klasse BridgeMaintenance faesst alle Wartungsinformationen einer Bruecke zsm.
 */
public class BridgeMaintenance
{
    private final Float conditionRating;
    private final LoadIndex loadIndex;
    private final String maintenanceDepot;


    /**
     * Erstellt ein neues Objekt der Klasse {@link BridgeMaintenance}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt
     * @param conditionRating "Zustandsnote" aus der CSV-Datei.
     * @param loadIndex {@link LoadIndex} "Traglastindex" aus der CSV-Datei.
     * @param maintenanceDepot "Meisterei der Bruecke" aus der CSV-Datei.
     */
    public BridgeMaintenance(final Float conditionRating,
                             final LoadIndex loadIndex,
                             final String maintenanceDepot)
    {
        this.conditionRating  = conditionRating;
        this.loadIndex        = loadIndex;
        this.maintenanceDepot = maintenanceDepot;
    }

    /**
     * Gibt einen String mit den Wartungsdetails der Bruecke zurueck.
     * <p>
     * Das Format lautet: "Zustandsnote | Traglastindex | Meisterei der Bruecke"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der BridgeMaintenance
     */
    @Override
    public String toString()
    {
        return String.format(Strings.BRIDGEMAINTENANCE_TO_STRING,
                            this.conditionRating,
                            this.loadIndex.getLabel(),
                            this.maintenanceDepot);
    }

    /*----------- Getter -----------*/

    public Float getConditionRating()
    {
        return this.conditionRating;
    }

    public LoadIndex loadIndex()
    {
        return this.loadIndex;
    }

    public String getMaintenanceDepot()
    {
        return this.maintenanceDepot;
    }
}
