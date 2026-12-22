package model;

import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: UTMCoordinate
 * @Description: Die Klasse UTMCoordinate faesst x- und yKoordinaten zu einem UTMKoordinatensystem passendem Objekt um.
 */
public class UTMCoordinate
{
    private final double northing;
    private final double easting;

    /**
     * Erstellt ein neues Objekt der Klasse {@link UTMCoordinate}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt.
     * @param northing "X Koordinate" aus der CSV-Datei.
     * @param easting "Y Koordinate" aus der CSV-Datei.
     */
    public UTMCoordinate(final double northing,
                         final double easting)
    {
        this.northing = northing;
        this.easting  = easting;
    }

    /**
     * Gibt einen String mit den UTMKoordinaten Details der Bruecke zurueck.
     * <p>
     * Das Format lautet: "X Koordinate | Y Koordinate"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der UTMCoordinate
     */
    @Override
    public String toString()
    {
        return String.format(Strings.UTMCOORDINATE_TO_STRING,
                            this.northing,
                            this.easting);
    }

    /*----------- Getter -----------*/

    public double getNorthing()
    {
        return this.northing;
    }

    public double getEasting()
    {
        return this.easting;
    }
}
