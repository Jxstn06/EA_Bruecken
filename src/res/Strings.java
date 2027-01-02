package res;

/**
 * @unfinished: Cleanup
 */
public interface Strings
{
    /*----------- Stringsformate fuer die Konsolenausgabe -----------*/
    String BRIDGEIDENTITY_TO_STRING = "%s | %s | %s";
    String BRIDGEMAINTENANCE_TO_STRING = "%.1f | %s | %s";
    String BRIDGECONSTRUCTION_TO_STRING = "%s | %s | %s | %s";
    String Dimension_TO_STRING = "%.3f | %.3f | %.3f";
    String UTMCOORDINATE_TO_STRING = "%.3f | %.3f";
    String GEOLOCATION_TO_STRING = "%s | %s | %s | %s";
    String BRIDGE_TO_STRING = "%s | %s | %s | %s | %s";

    /*----------- Messages fuer NullPointerExceptions -----------*/
    String MESSAGE_PATH_MUST_NOT_BE_NULL = "Path must not be null";
    String MESSAGE_CHARSET_MUST_NOT_BE_NULL = "Charset must not be null";
    String MESSAGE_REJECTEDLINE_MUST_NOT_BE_NULL = "Rejected Line must not be null";
    String CONSOLE_OUTPUT_REJECTEDLINE_FORMAT = "Zeile: %s (%s)";
    String MESSAGE_LINES_MUST_NOT_BE_NULL = "Lines must not be null";
    String MESSAGE_BRIDGES_MUST_NOT_BE_NULL = "Bridges must not be null";

    /*----------- Exceptions -----------*/
    String EXCEPTION_INVALID_NUMBER_OF_QUOTES = "Invalid number of quotes";
    String EXCEPTION_INSUFFICIENT_DATA_LENGTH = "Insufficient array length";

    /*----------- Reasons fuer Verwerfung -----------*/
    String REASON_INSUFFICIENT_DATASET_LENGTH = "Die Laenge des Datensaetzes ist unvalide";
    String REASON_INVALID_CONSTRUCTION_DATA = "Daten der Bruecken Konstruktion sind fehlerhaft";
    String REASON_KEY_DUPLICATE = "Diese Bruecke existiert bereits.";

    String REASON_MISSING_YEARSUPERSTRUCTURE = "Es fehlt \"Baujahr Ueberbau\"";
    String REASON_MISSING_YEARSUBSTRUCTURE = "Es fehlt \"Baujahr Unterbau\""; // OPTIONAL!
    String REASON_MISSING_MATERIALCLASS = "Es fehlt \"Baustoff Klasse\"";
    String REASON_MISSING_MATERIALSUPERSTRUCTURE = "Es fehlt \"Baustoff Ueberbau\"";
    String REASON_INVALID_YEARSUPERSTRUCTURE = "\"Baujahr Ueberbau ist unzulaessig\"";
    String REASON_INVALID_YEARSUBSTRUCTURE = "\"Baujahr Unterbau ist unzulaessig";
    String REASON_INVALID_MATERIALCLASS = "\"Baustoff Klasse\" ist unzulaessig";
    String REASON_INVALID_MATERIALSUPERSTRUCTURE = "\"Baustoff Ueberbau\" ist unzulaessig";
    String REASON_MISSING_NAME = "Es fehlt \"Bauwerksname\"";
    String REASON_MISSING_BRIDGENUMBER = "Es fehlt \"Bauwerks Nummer\"";
    String REASON_MISSING_SUBSTRUCTURETYPE = "Es fehlt \"Teilbauwerksart\"";
    String REASON_INVALID_BRIDGENUMBER = "\"Bauwerk Nummer\" ist unzulaessig";
    String REASON_INVALID_SUBSTRUCTURETYPE = "\"Teilbauwerksart\" ist unzulaessig";
    String REASON_MISSING_CONDITIONRATING = "Es fehlt die \"Zustandsnote\"";
    String REASON_MISSING_LOADINDEX = "Es fehlt der \"Traglastindex\"";
    String REASON_MISSING_MAINTENANCEDEPOT = "Es fehlt \"Meisterei\"";
    String REASON_INVALID_CONDITIONRATING = "\"Zustandsnote\" ist unzulaessig";
    String REASON_INVALID_LOADINDEX = "\"Traglastindex\" ist unzulaessig";
    String REASON_MISSING_LENGTH = "Es fehlt \"Laenge\"";
    String REASON_MISSING_WIDTH = "Es fehlt \"Breite\"";
    String REASON_MISSING_AREA = "Es fehlt \"Flaeche\"";
    String REASON_INVALID_LENGTH = "\"Laenge\" ist unzulaessig";
    String REASON_INVALID_WIDTH = "\"Breite\" ist unzulaessig";
    String REASON_INVALID_AREA = "\"Flaeche\" ist unzulaessig";
    String REASON_MISSING_CITYNAME = "Es fehlt \"Ort Name\"";
    String REASON_MISSING_DISTRICTNAME = "Es fehlt \"Kreis Name\"";
    String REASON_MISSING_FEDERALSTATE = "Es fehlt \"Bundesland\"";
    String REASON_MISSING_XCOORDINATE = "Es fehlt \"X-Koordinate\"";
    String REASON_MISSING_YCOORDINATE = "Es fehlt \"Y-Koordinate\"";
    String REASON_INVALID_CITYNAME = "\"Ort Name\" ist unzulaessig";
    String REASON_INVALID_DISTRICTNAME = "\"Kreis Name\" ist unzulaessig";
    String REASON_INVALID_FEDERALSTATE = "\"Bundesland\" ist unzulaessig";
    String REASON_INVALID_XCOORDINATE = "\"X-Koordinate\" ist unzulaessig";
    String REASON_INVALID_YCOORDINATE = "\"Y-Koordinate\" ist unzulaessig";

    /*----------- Messages fuer Exceptions -----------*/
    String MESSAGE_BRIDGE_NUMBER_EMPTY = "Bridge Number must not be empty";
}
