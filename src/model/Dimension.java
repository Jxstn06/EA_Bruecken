package model;

import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: Dimension
 * @Description: Die Klasse Dimensions faesst alle Dimensionsdetail eines Objekts zsm.
 */
public class Dimension
{
    private final float length;
    private final float width;
    private final float area;

    /**
     * Erstellt ein neues Objekt der Klasse {@link Dimension}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erzeugt
     * @param length "Laenge (m)" aus der CSV-Datei.
     * @param width "Breite (m)" aus der CSV-Datei.
     * @param area "Flaeche (qm)" aus der CSV-Dateo.
     */
    public Dimension(final float length,
                     final float width,
                     final float area)
    {
        this.length = length;
        this.width  = width;
        this.area   = area;
    }

    /**
     * Gibt einen String mit den Dimensionsdetails der Bruecke zurueck.
     * <p>
     * Das Format lautet: "Laenge (m) | Breite (m) | Flaeche (qm)"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der Dimension
     */
    @Override
    public String toString()
    {
        return String.format(Strings.Dimension_TO_STRING,
                            this.length,
                            this.width,
                            this.area);
    }

    /*----------- Getter -----------*/

    public Float getLength()
    {
        return this.length;
    }

    public Float getWidth()
    {
        return this.width;
    }

    public Float getArea()
    {
        return this.area;
    }
}
