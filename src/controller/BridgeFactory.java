package controller;

import model.Dimension;
import model.FederalStates;
import model.Geolocation;
import model.LoadIndex;
import model.SubStructureType;
import model.UTMCoordinate;
import model.bridge.*;
import res.Constants;
import res.Strings;

import java.time.Year;
import java.util.List;
import java.util.Objects;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeFactory
 * @Description: Erzeugt aus den Feldern einer CSV-Zeile ein vollstaendiges Bridge-Objekt.
 */
public class BridgeFactory
{
    /**
     * Erzeugt ein Bridge-Objekt aus den Feldern eines Datensatzes.
     * <p>
     * @precondition fields darf nicht null sein.
     * @postcondition Liefert ein Bridge-Objekt. Fehlende oder nicht lesbare Felder werden als
     *                leerer Text, null (Jahre) bzw. NaN (Zahlen) uebernommen.
     * @deliberate-omission Es wird nicht korrigiert und nicht auf Plausibilitaet geprueft. Das ist Teilaufgabe 2.
     * @param fields die Felder einer Zeile in CSV-Reihenfolge
     * @return das erzeugte Bridge-Objekt
     */
    public Bridge createBridge ( final List<String> fields )
    {
        Objects.requireNonNull(fields, Strings.MESSAGE_FIELDS_NULL);

        final BridgeIdentity bridgeIdentity = new BridgeIdentity(
                this.fieldAt(fields, Constants.NAME_INDEX),
                new BridgeNumber(this.fieldAt(fields, Constants.NUMBER_INDEX)),
                SubStructureType.findByLabel(this.fieldAt(fields, Constants.SUB_STRUCTURE_TYPE_INDEX)));

        final BridgeConstruction bridgeConstruction = new BridgeConstruction(
                this.parseYear(fields, Constants.YEAR_SUPERSTRUCTURE_INDEX),
                this.parseYear(fields, Constants.YEAR_SUBSTRUCTURE_INDEX),
                this.fieldAt(fields, Constants.MATERIAL_SUBSTRUCTURE_INDEX),
                this.fieldAt(fields, Constants.MATERIAL_SUPERSTRUCTURE_INDEX));

        final BridgeMaintenance bridgeMaintenance = new BridgeMaintenance(
                this.parseFloat(fields, Constants.CONDITION_RATING_INDEX),
                LoadIndex.findByLabel(this.fieldAt(fields, Constants.LOAD_INDEX_INDEX)),
                this.fieldAt(fields, Constants.MAINTENANCE_DEPOT_INDEX));

        final Dimension dimension = new Dimension(
                this.parseFloat(fields, Constants.LENGTH_INDEX),
                this.parseFloat(fields, Constants.WIDTH_INDEX),
                this.parseFloat(fields, Constants.AREA_INDEX));

        final Geolocation geolocation = new Geolocation(
                this.fieldAt(fields, Constants.CITY_NAME_INDEX),
                this.fieldAt(fields, Constants.DISTRICT_NAME_INDEX),
                FederalStates.findByLabel(this.fieldAt(fields, Constants.FEDERAL_STATE_INDEX)),
                new UTMCoordinate(
                        this.parseFloat(fields, Constants.Y_COORDINATE_INDEX),
                        this.parseFloat(fields, Constants.X_COORDINATE_INDEX)));

        return new Bridge(bridgeIdentity, bridgeMaintenance, bridgeConstruction, dimension, geolocation);
    }

    /**
     * Liefert das getrimmte Feld an der Position oder einen leeren Text.
     * <p>
     * @precondition fields darf nicht null sein.
     * @postcondition Liefert das Feld ohne umgebende Leerzeichen oder Constants.EMPTY, wenn der Index fehlt.
     * @param fields die Felder der Zeile
     * @param index die Position des Feldes
     * @return das bereinigte Feld
     */
    private String fieldAt ( final List<String> fields, final int index )
    {
        if (index >= fields.size())
        {
            return Constants.EMPTY;
        }
        return fields.get(index).trim();
    }

    /**
     * Liest ein Baujahr. Nicht lesbare Werte ergeben null.
     * <p>
     * @precondition fields darf nicht null sein.
     * @postcondition Liefert das Jahr oder null.
     * @param fields die Felder der Zeile
     * @param index die Position des Baujahrs
     * @return das Baujahr oder null
     */
    private Year parseYear ( final List<String> fields, final int index )
    {
        try
        {
            return Year.of(Integer.parseInt(this.fieldAt(fields, index)));
        }
        catch (final NumberFormatException caughtException)
        {
            return null;
        }
    }

    /**
     * Liest eine Dezimalzahl. Das deutsche Komma wird als Dezimaltrennzeichen behandelt.
     * <p>
     * @precondition fields darf nicht null sein.
     * @postcondition Liefert den Zahlenwert oder Float.NaN, wenn der Text keine Zahl ist.
     * @param fields die Felder der Zeile
     * @param index die Position der Zahl
     * @return der Zahlenwert oder NaN
     */
    private float parseFloat ( final List<String> fields, final int index )
    {
        final String normalizedText = this.fieldAt(fields, index)
                .replace(Constants.GERMAN_DECIMAL_SEPARATOR, Constants.POINT_DECIMAL_SEPARATOR);
        try
        {
            return Float.parseFloat(normalizedText);
        }
        catch (final NumberFormatException caughtException)
        {
            return Float.NaN;
        }
    }
}