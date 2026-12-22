package model;

import res.LoadIndexResources;

/**
 * @author Justin Luca Schmidt
 */
public enum LoadIndex
{
    LOAD_INDEX_I(LoadIndexResources.LOAD_INDEX_I),
    LOAD_INDEX_II(LoadIndexResources.LOAD_INDEX_II),
    LOAD_INDEX_III(LoadIndexResources.LOAD_INDEX_III),
    LOAD_INDEX_IV(LoadIndexResources.LOAD_INDEX_IV),
    LOAD_INDEX_V(LoadIndexResources.LOAD_INDEX_V),
    UNKNOWN(LoadIndexResources.LOAD_INDEX_UNKNOWN);

    /** Exaktes CSV-Label dieser Konstante. Nach der Konstruktion nie null. */
    private final String label;

    /**
     * Erzeugt eine Konstante des CSV-Labels
     * <p>
     * @precondition Label darf nicht null sein.
     * @postcondition getLabel() liefert das uebergebene Label.
     * @param label das CSV-Label dieser Konstante
     */
    LoadIndex(final String label)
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
    public static LoadIndex findByLabel(final String label)
    {
        final String trimmedLabel = label.trim();
        for ( final LoadIndex candidate : LoadIndex.values() )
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
