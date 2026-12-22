package model;

import res.FederalStatesResources;

/**
 * @author Justin Luca Schmidt
 */
public enum FederalStates
{
    BADEN_WUERTTEMBERG(FederalStatesResources.BADEN_WUERTTEMBERG),
    BAYERN(FederalStatesResources.BAYERN),
    BERLIN(FederalStatesResources.BERLIN),
    BRANDENBURG(FederalStatesResources.BRANDENBURG),
    BREMEN(FederalStatesResources.BREMEN),
    HAMBURG(FederalStatesResources.HAMBURG),
    HESSEN(FederalStatesResources.HESSEN),
    MECKLENBURG_VORPOMMERN(FederalStatesResources.MECKLENBURG_VORPOMMERN),
    NIEDERSACHSEN(FederalStatesResources.NIEDERSACHSEN),
    NORDRHEIN_WESTFALEN(FederalStatesResources.NORDRHEIN_WESTFALEN),
    RHEINLAND_PFALZ(FederalStatesResources.RHEINLAND_PFALZ),
    SAARLAND(FederalStatesResources.SAARLAND),
    SACHSEN(FederalStatesResources.SACHSEN),
    SACHSEN_ANHALT(FederalStatesResources.SACHSEN_ANHALT),
    SCHLESWIG_HOLSTEIN(FederalStatesResources.SCHLESWIG_HOLSTEIN),
    THUERINGEN(FederalStatesResources.THUERINGEN),
    UNKNOWN(FederalStatesResources.UNKNOWN);

    /** Exaktes CSV-Label dieser Konstante. Nach der Konstruktion nie null. */
    private final String label;

    /**
     * Erzeugt eine Konstante des CSV-Labels
     * <p>
     * @precondition Label darf nicht null sein.
     * @postcondition getLabel() liefert das uebergebene Label.
     * @param label das CSV-Label dieser Konstante
     */
    FederalStates(final String label)
    {
        this.label = label;
    }

    /**
     * Sucht die Konstante, deren CSV-Label uebergebenden Text entspricht.
     * <p>
     * @precondition Label darf nicht null sein.
     * @postcondition liefert die passende Konstante zurück, sonst UNKNOWN.
     * @param label der Rohtext aus der CSV-Datei
     * @return die passende Konstante oder UNKNOWN
     */
    public static FederalStates findByLabel(final String label)
    {
        final String trimmedLabel = label.trim();
        for ( final FederalStates candidate : FederalStates.values() )
        {
            if ( candidate.getLabel().equals(trimmedLabel) )
            {
                return candidate;
            }
        }
        return UNKNOWN;
    }

    /*----------- Getter -----------*/

    public String getLabel ( )
    {
        return this.label;
    }
}