package res;


public interface Strings
{
    String BRIDGEIDENTITY_TO_STRING = "%s | %s | %s";
    String BRIDGEMAINTENANCE_TO_STRING = "%.1f | %s | %s";
    String BRIDGECONSTRUCTION_TO_STRING = "%s | %s | %s | %s";
    String Dimension_TO_STRING = "%.3f | %.3f | %.3f";
    String UTMCOORDINATE_TO_STRING = "%.3f | %.3f";
    String GEOLOCATION_TO_STRING = "%s | %s | %s | %s";
    String BRIDGE_TO_STRING = "%s | %s | %s | %s | %s";

    /*----------- Messages fuer NullPointerExceptions -----------*/
    String MESSAGE_BRIDGE_NUMBER_NULL = "Bridge Number must not be null";
    String MESSAGE_PATH_NULL = "Path must not be null";
    String MESSAGE_CHARSET_NULL = "Charset must not be null";
    String MESSAGE_LINE_NULL = "Line must not be null";
    String MESSAGE_FIELDS_NULL = "Fields must not be null";
    String MESSAGE_LINES_NULL = "Lines must not be null";
    String MESSAGE_READER_NULL = "CsvLineReader must not be null";
    String MESSAGE_SPLITTER_NULL = "CsvFieldSplitter must not be null";
    String MESSAGE_FACTORY_NULL = "BridgeFactory must not be null";
    String MESSAGE_VIEW_NULL = "BridgeConsoleView must not be null";
    String MESSAGE_BRIDGES_NULL = "Bridges must not be null";
    String MESSAGE_EXCEPTION_NULL = "Exception must not be null";
    String CONSOLE_LOAD_COUNT = "Eingelesene Bruecken: %d";
    String CONSOLE_LOAD_DURATION = "Einlesezeit: %.3f ms";
    String CONSOLE_ERROR = "Fehler beim Einlesen: %s";

    /*----------- Messages fuer Exceptions -----------*/
    String MESSAGE_BRIDGE_NUMBER_EMPTY = "Bridge Number must not be empty";
}
