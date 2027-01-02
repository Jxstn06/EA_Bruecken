package model;

import res.Strings;

/**
 * @author Justin Luca Schmidt
 * @FileName: Geolocation
 * @Description: Die Klasse Geolocation faesst alle geografischen Details eines Objekts zusammen,
 *               um seine genaue Position zu bestimmen.
 */
public class Geolocation
{
    private final String cityName;
    private final String districtName;
    private final FederalStates federalState;
    private final UTMCoordinate utmCoordinate;

    /**
     * Erstellt ein neues Objekt der Klasse {@link Geolocation}
     * <p>
     * @precondition ---
     * @postcondition Es wird ein neues Objekt erstellt.
     * @param cityName "Ort Name" aus der CSV-Datei.
     * @param districtName "Kreis Name" aus der CSV-Datei.
     * @param federalState {@link FederalStates} "Bundesland" aus der CSV-Datei.
     * @param utmCoordinate {@link UTMCoordinate} aus der UTMCoordinate-Klasse.
     */
    public Geolocation(final String cityName,
                       final String districtName,
                       final FederalStates federalState,
                       final UTMCoordinate utmCoordinate)
    {
        this.cityName       = cityName;
        this.districtName   = districtName;
        this.federalState   = federalState;
        this.utmCoordinate  = utmCoordinate;
    }

    /**
     * Gibt einen String mit den Geografischen Details der Bruecke zurueck.
     * <p>
     * Das Format lautet: "Ort Name | Kreis Name | Bundesland | X-Koordinate | Y-Koordinate"
     * @precondition keine
     * @postcondition Ein String Objekt wird erzeugt
     * @return String-Darstellung der Geolocation
     */
    @Override
    public String toString()
    {
        return String.format(Strings.GEOLOCATION_TO_STRING,
                            this.cityName,
                            this.districtName,
                            this.federalState.getLabel(),
                            this.utmCoordinate);
    }

    /*----------- Getter -----------*/

    public String getCityName()
    {
        return this.cityName;
    }

    public String getDistrictName()
    {
        return this.districtName;
    }

    public FederalStates getFederalState()
    {
        return this.federalState;
    }

    public UTMCoordinate getUtmCoordinate()
    {
        return this.utmCoordinate;
    }
}
