package model;

import res.MaterialClassResources;

/**
 * @author Justin Luca Schmidt / Claude
 */
public enum MaterialClass
{
    BETON_STAHLBETON(MaterialClassResources.BETON_STAHLBETON),
    SPANNBETON(MaterialClassResources.SPANNBETON),
    STAHL_LEICHTMETALL(MaterialClassResources.STAHL_LEICHTMETALL),
    STAHLVERBUND(MaterialClassResources.STAHLVERBUND),
    STEIN(MaterialClassResources.STEIN),
    HOLZ(MaterialClassResources.HOLZ),
    SONSTIGER_BAUSTOFF(MaterialClassResources.SONSTIGER_BAUSTOFF),
    UNKNOWN(MaterialClassResources.UNKNOWN);

    private final String label;

    MaterialClass(final String label)
    {
        this.label = label;
    }

    /**
     * Sucht die Baustoff-Klasse zu einem Text aus der CSV-Datei.
     * <p>
     * @precondition label ist nicht null.
     * @postcondition Liefert die passende Klasse oder UNKNOWN, wenn kein Label passt.
     * @deliberate-omission Gross- und Kleinschreibung werden nicht angeglichen, da die Daten einheitlich sind.
     * @param label der Text aus der CSV-Datei
     * @return die gefundene Klasse oder UNKNOWN
     */
    public static MaterialClass findByLabel(final String label)
    {
        final String trimmedLabel = label.trim();
        for (final MaterialClass candidate : MaterialClass.values())
        {
            if (candidate.getLabel().equals(trimmedLabel))
            {
                return candidate;
            }
        }
        return UNKNOWN;
    }

    /*----------- Getter -----------*/

    public String getLabel()
    {
        return this.label;
    }
}
