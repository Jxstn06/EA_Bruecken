package controller;

import model.*;
import res.Constants;
import res.Strings;

import java.util.*;

public class BridgeValidator
{
    public List<String[]> validateBridges(final List<String[]> rawBridges,
                                          final List<RejectedLine> rejectedLines)
    {
        Objects.requireNonNull(rawBridges, Strings.MESSAGE_BRIDGES_MUST_NOT_BE_NULL);
        Objects.requireNonNull(rejectedLines, Strings.MESSAGE_REJECTEDLINE_MUST_NOT_BE_NULL);

        final List<String[]> validBridges = new ArrayList<>();
        final Set<String> uniqueKeys = new HashSet<>();

        int correctedConditionCount = Constants.EMPTY_LENGTH;
        int correctedAreaCount = Constants.EMPTY_LENGTH;

        for (final String[] rawBridge : rawBridges)
        {
            if (rawBridge.length != Constants.DATASET_LENGTH)
            {
                this.addRejection(rejectedLines, rawBridge, Strings.REASON_INSUFFICIENT_DATASET_LENGTH);
                continue;
            }

            final String uniqueKey = this.createUniqueKey(rawBridge[Constants.NUMBER_INDEX],
                    rawBridge[Constants.X_COORDINATE_INDEX],
                    rawBridge[Constants.Y_COORDINATE_INDEX]);
            if (uniqueKeys.contains(uniqueKey))
            {
                this.addRejection(rejectedLines, rawBridge, Strings.REASON_KEY_DUPLICATE);
                continue;
            }

            final String identityError = this.checkBridgeIdentity(rawBridge[Constants.NAME_INDEX],
                    rawBridge[Constants.NUMBER_INDEX],
                    rawBridge[Constants.SUB_STRUCTURE_TYPE_INDEX]);
            if (identityError != null)
            {
                this.addRejection(rejectedLines, rawBridge, identityError);
                continue;
            }

            final String constructionError = this.checkBridgeConstruction(rawBridge[Constants.YEAR_SUPERSTRUCTURE_INDEX],
                    rawBridge[Constants.YEAR_SUBSTRUCTURE_INDEX],
                    rawBridge[Constants.MATERIAL_CLASS],
                    rawBridge[Constants.MATERIAL_SUPERSTRUCTURE_INDEX]);
            if (constructionError != null)
            {
                this.addRejection(rejectedLines, rawBridge, constructionError);
                continue;
            }

            final String maintenanceError = this.checkBridgeMaintenance(rawBridge[Constants.CONDITION_RATING_INDEX],
                    rawBridge[Constants.LOAD_INDEX_INDEX],
                    rawBridge[Constants.MAINTENANCE_DEPOT_INDEX]);
            if (maintenanceError != null)
            {
                this.addRejection(rejectedLines, rawBridge, maintenanceError);
                continue;
            }

            final String dimensionError = this.checkDimension(rawBridge[Constants.LENGTH_INDEX],
                    rawBridge[Constants.WIDTH_INDEX],
                    rawBridge[Constants.AREA_INDEX]);
            if (dimensionError != null)
            {
                this.addRejection(rejectedLines, rawBridge, dimensionError);
                continue;
            }

            final String geolocationError = this.checkGeolocation(rawBridge[Constants.CITY_NAME_INDEX],
                    rawBridge[Constants.DISTRICT_NAME_INDEX],
                    rawBridge[Constants.FEDERAL_STATE_INDEX],
                    rawBridge[Constants.X_COORDINATE_INDEX],
                    rawBridge[Constants.Y_COORDINATE_INDEX]);
            if (geolocationError != null)
            {
                this.addRejection(rejectedLines, rawBridge, geolocationError);
                continue;
            }

            // Korrekturen veraendern die Zeile und laufen deshalb erst nach allen Pruefungen.
            if (this.correctConditionRating(rawBridge))
            {
                correctedConditionCount++;
            }

            if (this.correctArea(rawBridge))
            {
                correctedAreaCount++;
            }

            uniqueKeys.add(uniqueKey);
            validBridges.add(rawBridge);
        }

        return validBridges;
    }

    /*----------- Pruefungen je Attributgruppe -----------*/

    private String checkBridgeIdentity(final String name,
                                       final String bridgeNumber,
                                       final String subStructureType)
    {
        if (this.isEmptyToken(name))
        {
            return Strings.REASON_MISSING_NAME;
        }
        else if (this.isEmptyToken(bridgeNumber))
        {
            return Strings.REASON_MISSING_BRIDGENUMBER;
        }
        else if (this.isEmptyToken(subStructureType))
        {
            return Strings.REASON_MISSING_SUBSTRUCTURETYPE;
        }

        if (this.isInvalidBridgeNumber(bridgeNumber))
        {
            return Strings.REASON_INVALID_BRIDGENUMBER;
        }
        else if (this.isInvalidSubStructureType(subStructureType))
        {
            return Strings.REASON_INVALID_SUBSTRUCTURETYPE;
        }

        return null;
    }

    private String checkBridgeConstruction(final String yearSuperstructure,
                                           final String yearSubstructure,
                                           final String materialClass,
                                           final String materialSuperstructure)
    {
        // Das Baujahr des Unterbaus darf leer sein, deshalb fehlt es hier absichtlich.
        if (this.isEmptyToken(yearSuperstructure))
        {
            return Strings.REASON_MISSING_YEARSUPERSTRUCTURE;
        }
        else if (this.isEmptyToken(materialClass))
        {
            return Strings.REASON_MISSING_MATERIALCLASS;
        }
        else if (this.isEmptyToken(materialSuperstructure))
        {
            return Strings.REASON_MISSING_MATERIALSUPERSTRUCTURE;
        }

        if (this.isInvalidYear(yearSuperstructure))
        {
            return Strings.REASON_INVALID_YEARSUPERSTRUCTURE;
        }
        else if (this.isInvalidOptionalYear(yearSubstructure))
        {
            return Strings.REASON_INVALID_YEARSUBSTRUCTURE;
        }

        if (this.isInvalidMaterialClass(materialClass))
        {
            return Strings.REASON_INVALID_MATERIALCLASS;
        }
        else if (this.isInvalidMaterialSuperstructure(materialSuperstructure))
        {
            return Strings.REASON_INVALID_MATERIALSUPERSTRUCTURE;
        }

        return null;
    }

    private String checkBridgeMaintenance(final String conditionRating,
                                          final String loadIndex,
                                          final String maintenanceDepot)
    {
        if (this.isEmptyToken(conditionRating))
        {
            return Strings.REASON_MISSING_CONDITIONRATING;
        }
        else if (this.isEmptyToken(loadIndex))
        {
            return Strings.REASON_MISSING_LOADINDEX;
        }
        else if (this.isEmptyToken(maintenanceDepot))
        {
            return Strings.REASON_MISSING_MAINTENANCEDEPOT;
        }

        if (this.isInvalidConditionRating(conditionRating))
        {
            return Strings.REASON_INVALID_CONDITIONRATING;
        }
        else if (this.isInvalidLoadIndex(loadIndex))
        {
            return Strings.REASON_INVALID_LOADINDEX;
        }

        return null;
    }

    private String checkDimension(final String length,
                                  final String width,
                                  final String area)
    {
        if (this.isEmptyToken(length))
        {
            return Strings.REASON_MISSING_LENGTH;
        }
        else if (this.isEmptyToken(width))
        {
            return Strings.REASON_MISSING_WIDTH;
        }
        else if (this.isEmptyToken(area))
        {
            return Strings.REASON_MISSING_AREA;
        }

        if (this.isInvalidDimension(length))
        {
            return Strings.REASON_INVALID_LENGTH;
        }
        else if (this.isInvalidDimension(width))
        {
            return Strings.REASON_INVALID_WIDTH;
        }
        else if (this.isInvalidArea(area))
        {
            return Strings.REASON_INVALID_AREA;
        }

        return null;
    }

    private String checkGeolocation(final String cityName,
                                    final String districtName,
                                    final String federalState,
                                    final String xCoordinate,
                                    final String yCoordinate)
    {
        if (this.isEmptyToken(cityName))
        {
            return Strings.REASON_MISSING_CITYNAME;
        }
        else if (this.isEmptyToken(districtName))
        {
            return Strings.REASON_MISSING_DISTRICTNAME;
        }
        else if (this.isEmptyToken(federalState))
        {
            return Strings.REASON_MISSING_FEDERALSTATE;
        }
        else if (this.isEmptyToken(xCoordinate))
        {
            return Strings.REASON_MISSING_XCOORDINATE;
        }
        else if (this.isEmptyToken(yCoordinate))
        {
            return Strings.REASON_MISSING_YCOORDINATE;
        }

        if (this.isInvalidName(cityName))
        {
            return Strings.REASON_INVALID_CITYNAME;
        }
        else if (this.isInvalidName(districtName))
        {
            return Strings.REASON_INVALID_DISTRICTNAME;
        }

        // TODO: X- und Y-Koordinaten pruefen

        return null;
    }

    /*----------- Korrekturen -----------*/

    private boolean correctConditionRating(final String[] tokens)
    {
        final float rating = this.parseFloat(tokens[Constants.CONDITION_RATING_INDEX]);
        if (rating <= Constants.MAX_CONDITION_RATING)
        {
            return Constants.FALSE;
        }

        tokens[Constants.CONDITION_RATING_INDEX] = String.valueOf(rating / Constants.CONDITION_RATING_SCALE_FACTOR);
        return Constants.TRUE;
    }

    private boolean correctArea(final String[] tokens)
    {
        final float width = this.parseFloat(tokens[Constants.WIDTH_INDEX]);
        if (width > Constants.MAX_WIDTH_METERS)
        {
            return Constants.FALSE;
        }

        final float expectedArea = this.parseFloat(tokens[Constants.LENGTH_INDEX]) * width;
        final float area = this.parseFloat(tokens[Constants.AREA_INDEX]);
        final float tolerance = Math.max(Constants.MIN_AREA_TOLERANCE,
                                expectedArea * Constants.RELATIV_AREA_TOLERANCE);

        if (Math.abs(expectedArea - area) <= tolerance)
        {
            return Constants.FALSE;
        }

        tokens[Constants.AREA_INDEX] = String.valueOf(expectedArea);
        return Constants.TRUE;
    }

    /*----------- Ungueltig-Pruefungen: true bedeutet ungueltig -----------*/

    private boolean isEmptyToken(final String token)
    {
        return token.trim().isEmpty();
    }

    private boolean isInvalidYear(final String year)
    {
        try
        {
            final int yearValue = Integer.parseInt(year.trim());
            return yearValue < Constants.MIN_YEAR || yearValue > Constants.MAX_YEAR;
        }
        catch (NumberFormatException caughtException)
        {
            return Constants.TRUE;
        }
    }

    private boolean isInvalidOptionalYear(final String year)
    {
        return !this.isEmptyToken(year) && this.isInvalidYear(year);
    }

    private boolean isInvalidMaterialClass(final String materialClass)
    {
        return MaterialClass.findByLabel(materialClass) == MaterialClass.UNKNOWN;
    }

    private boolean isInvalidMaterialSuperstructure(final String materialSuperstructure)
    {
        return MaterialSuperstructure.findByLabel(materialSuperstructure) == MaterialSuperstructure.UNKNOWN;
    }

    private boolean isInvalidBridgeNumber(final String bridgeNumber)
    {
        return !bridgeNumber.trim().matches(Constants.BRIDGE_NUMBER_PATTERN);
    }

    private boolean isInvalidSubStructureType(final String subStructureType)
    {
        return SubStructureType.findByLabel(subStructureType) == SubStructureType.UNKNOWN;
    }

    private boolean isInvalidName(final String name)
    {
        return this.isEmptyToken(name) || name.trim().matches(Constants.NUMERIC_TEXT_PATTERN);
    }

    private boolean isInvalidFloat(final String token)
    {
        try
        {
            return !Float.isFinite(this.parseFloat(token));
        }
        catch (NumberFormatException caughtException)
        {
            return Constants.TRUE;
        }
    }

    private boolean isInvalidDouble(final String token)
    {
        try
        {
            return !Double.isFinite(this.parseDouble(token));
        }
        catch (NumberFormatException caughtException)
        {
            return Constants.TRUE;
        }
    }

    private boolean isInvalidConditionRating(final String conditionRating)
    {
        if (this.isInvalidFloat(conditionRating))
        {
            return Constants.TRUE;
        }

        final float rating = this.scaleConditionRating(this.parseFloat(conditionRating));
        return rating < Constants.MIN_CONDITION_RATING || rating > Constants.MAX_CONDITION_RATING;
    }

    private boolean isInvalidLoadIndex(final String loadIndex)
    {
        return LoadIndex.findByLabel(loadIndex) == LoadIndex.UNKNOWN;
    }

    private boolean isInvalidDimension(final String token)
    {
        if (this.isInvalidFloat(token))
        {
            return Constants.TRUE;
        }

        final float dimension = this.parseFloat(token);
        return dimension <= Constants.MIN_DIMENSION_METERS || dimension > Constants.MAX_LENGTH_METERS;
    }

    private boolean isInvalidArea(final String token)
    {
        if (this.isInvalidFloat(token))
        {
            return Constants.TRUE;
        }

        return this.parseFloat(token) <= Constants.MIN_DIMENSION_METERS;
    }

    /*----------- Umwandlung und Hilfsmethoden -----------*/

    private float parseFloat(final String token)
    {
        return Float.parseFloat(token.trim().replace(Constants.GERMAN_DECIMAL_SEPARATOR,
                                                     Constants.POINT_DECIMAL_SEPARATOR));
    }

    private double parseDouble(final String token)
    {
        return Double.parseDouble(token.trim().replace(Constants.GERMAN_DECIMAL_SEPARATOR,
                                                       Constants.POINT_DECIMAL_SEPARATOR));
    }

    /**
     * Teilt eine Zustandsnote ueber der Skala einmal durch den Faktor, damit 23 zu 2,3 wird.
     * Werte, die danach noch ueber der Skala liegen, sind ungueltig.
     */
    private float scaleConditionRating(final float rating)
    {
        if (rating > Constants.MAX_CONDITION_RATING)
        {
            return rating / Constants.CONDITION_RATING_SCALE_FACTOR;
        }

        return rating;
    }

    private String createUniqueKey(final String bridgeNumber,
                                   final String xCoordinate,
                                   final String yCoordinate)
    {
        return bridgeNumber.trim() +
               Constants.KEY_SEPARATOR +
               xCoordinate.trim().replace(Constants.GERMAN_DECIMAL_SEPARATOR, Constants.POINT_DECIMAL_SEPARATOR) +
               Constants.KEY_SEPARATOR +
               yCoordinate.trim().replace(Constants.GERMAN_DECIMAL_SEPARATOR, Constants.POINT_DECIMAL_SEPARATOR);
    }

    private void addRejection(final List<RejectedLine> rejectedLines,
                              final String[] rawBridge,
                              final String reason)
    {
        rejectedLines.add(new RejectedLine(String.join(Constants.DELIMITER, rawBridge), reason));
    }
}