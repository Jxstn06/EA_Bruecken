package res;

/**
 * @author Justin Luca Schmidt
 * @FileName: Constants.java
 * @Description: Ein Interface dessen Zweck es ist Literare zu sammeln und einheitlich zu ordnen.
 */
public interface Constants
{
    String CSV_PATH = ".\\src\\res\\Bruecken.csv";
    String CHARSET_NAME = "windows-1252";
    int DATASET_LENGTH = 18;

    String DELIMITER = ";";
    String RECORD_END = ";;;;;";
    int FIRST_DATA_LINE_INDEX = 1;
    int RECORD_END_LIMIT = 2;
    int RECORD_INDEX = 0;
    int KEEP_EMPTY_FIELDS = -1;
    int COUNT_INCREMENT = 1;

    /*----------- CSVFIELDSPLITTER -----------*/
    String QUOTE = "\"";

    /*----------- Tokens -----------*/
    int NAME_INDEX = 0;
    int NUMBER_INDEX = 1;
    int SUB_STRUCTURE_TYPE_INDEX = 2;
    int YEAR_SUPERSTRUCTURE_INDEX = 3;
    int YEAR_SUBSTRUCTURE_INDEX = 4;
    int MATERIAL_SUBSTRUCTURE_INDEX = 5;
    int MATERIAL_SUPERSTRUCTURE_INDEX = 6;
    int LENGTH_INDEX = 7;
    int WIDTH_INDEX = 8;
    int AREA_INDEX = 9;
    int LOAD_INDEX_INDEX = 10;
    int CONDITION_RATING_INDEX = 11;
    int MAINTENANCE_DEPOT_INDEX = 12;
    int CITY_NAME_INDEX = 13;
    int DISTRICT_NAME_INDEX = 14;
    int FEDERAL_STATE_INDEX = 15;
    int X_COORDINATE_INDEX = 16;
    int Y_COORDINATE_INDEX = 17;

    /*----------- BridgeFactory -----------*/
    String EMPTY = "";
    int EMPTY_LENGTH = 0;
    int QUOTE_PAIR_SIZE = 2;
    String GERMAN_DECIMAL_SEPARATOR = ",";
    String POINT_DECIMAL_SEPARATOR = ".";
    String LINE_BREAK_REPLACEMENT = " ";
    double NANOS_PER_MILLISECOND = 1_000_000.0;
    int PREVIEW_COUNT = 5;


}
