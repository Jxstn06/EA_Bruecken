package model.bridge;

import res.Strings;

import java.time.Year;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeConstruction
 * @Description: Die Klasse BridgeConstruction faesst alle Konstruktions wichtigen Informationen einer Bruecke zsm.
 * @unfinished: Material Class Enums!
 */
public class BridgeConstruction
{
    private final Year yearSuperstructure;
    private final Year yearSubstructure;
    private final String materialClass;
    private final String materialSuperstructure;


    /**
     * Erstellt ein neues Objekt der Klasse {@link BridgeConstruction}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt.
     * @param yearSuperstructure "Baujahr Ueberbau" aus der CSV-Datei.
     * @param yearSubstructure "Baujahr Unterbau" aus der CSV-Datei.
     * @param materialClass "Baustoff Klasse" aus der CSV-Datei.
     * @param materialSuperstructure "Baustoff Ueberbau" aus der CSV-Datei.
     */
    public BridgeConstruction(final Year yearSuperstructure,
                              final Year yearSubstructure,
                              final String materialClass,
                              final String materialSuperstructure)
    {
        this.yearSuperstructure     = yearSuperstructure;
        this.yearSubstructure       = yearSubstructure;
        this.materialClass          = materialClass;
        this.materialSuperstructure = materialSuperstructure;
    }

    /**
     * Gibt einen String mit den Konstruktionsdetails der Bruecke zurueck.
     * <p>
     * Das Format lautet: "Baujahr Ueberbau | Baujahr Unterbau | Baustoff Klasse | Baustoff Ueberbau"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der BridgeConstruction
     */
    @Override
    public String toString()
    {
        return String.format(Strings.BRIDGECONSTRUCTION_TO_STRING,
                            this.yearSuperstructure,
                            this.yearSubstructure,
                            this.materialClass,
                            this.materialSuperstructure);
    }

    /*----------- Getter -----------*/

    public Year getYearSuperstructure()
    {
        return this.yearSuperstructure;
    }

    public Year getYearSubstructure()
    {
        return this.yearSubstructure;
    }

    public String getMaterialClass()
    {
        return this.materialClass;
    }

    public String getMaterialSuperstructure()
    {
        return this.materialSuperstructure;
    }
}
