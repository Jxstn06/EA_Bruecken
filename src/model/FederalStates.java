package model;

/**
 * Bildet die sechzehn Bundesländer Deutschlands ab. Jedes Bundesland wird über sein zweistelliges Kürzel identifiziert, wie es in der CSV-Datei verwendet wird.
 * @precondition keine.
 * @postcondition jede Konstante besitzt ein nicht leeres, eindeutiges Kürzel.
 */
public enum FederalStates
{
    BADEN_WUERTTEMBERG ( "BW" ),
    BAYERN ( "BY" ),
    BERLIN ( "BE" ),
    BRANDENBURG ( "BB" ),
    BREMEN ( "HB" ),
    HAMBURG ( "HH" ),
    HESSEN ( "HE" ),
    MECKLENBURG_VORPOMMERN ( "MV" ),
    NIEDERSACHSEN ( "NI" ),
    NORDRHEIN_WESTFALEN ( "NW" ),
    RHEINLAND_PFALZ ( "RP" ),
    SAARLAND ( "SL" ),
    SACHSEN ( "SN" ),
    SACHSEN_ANHALT ( "ST" ),
    SCHLESWIG_HOLSTEIN ( "SH" ),
    THUERINGEN ( "TH" );

    /**
     * Zweistelliges Kürzel des Bundeslandes, wie es in der CSV-Datei steht.
     */
    private final String code;

    /**
     * @precondition code darf nicht null sein.
     * @postcondition das Kürzel ist gespeichert.
     *
     * @param code zweistelliges Kürzel des Bundeslandes
     */
    FederalStates ( final String code )
    {
        this.code = code;
    }

    public String getCode ( )
    {
        return this.code;
    }

    /**
     * @precondition code darf null oder leer sein.
     * @postcondition liefert das Bundesland mit dem passenden Kürzel oder null, wenn kein Bundesland passt.
     * Bewusst nicht geprüft: Das Kürzel wird weder gekürzt noch in Großbuchstaben umgewandelt. Das übernimmt der Controller.
     *
     * @param code das zu suchende zweistellige Kürzel
     * @return das passende Bundesland oder null
     */
    public static FederalStates findByCode ( final String code )
    {
        for (final FederalStates federalState : FederalStates.values())
        {
            if (federalState.getCode().equals(code))
            {
                return federalState;
            }
        }
        return null;
    }
}