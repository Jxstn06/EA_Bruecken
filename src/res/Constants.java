package res;

import java.time.Year;

/**
 * @author Justin Luca Schmidt
 * @FileName: Constants.java
 * @Description: Ein Interface dessen Zweck es ist Literare zu sammeln und einheitlich zu ordnen.
 */
public interface Constants
{
    /*----------- Basics -----------*/
    String CSV_PATH = ".\\src\\res\\Bruecken.csv";
    String CHARSET_NAME = "windows-1252";
    int DATASET_LENGTH = 18;
    int COUNT_INCREMENT = 1;
    boolean FALSE = false;
    boolean TRUE = true;

    String DELIMITER = ";";
    String RECORD_END = ";;;;;";
    int FIRST_DATA_LINE_INDEX = 1;
    int RECORD_INDEX = 0;

    /*----------- BridgeNumber -----------*/
    String BRIDGE_NUMBER_PATTERN = "[0-9]{7}";
    int MIN_BRIDGE_NUMBER = 1000000;
    int MAX_BRIDGE_NUMBER = 9999999;
    String BRIDGE_NUMBER_FORMAT = "%07d";

    /*----------- CsvLineParser -----------*/
    char QUOTE_CHAR = '"';
    char DELIMITER_CHAR = ';';
    char SPACE_CHAR = ' ';

    /*----------- BridgeValidator -----------*/
    int MIN_YEAR = 1800;
    int MAX_YEAR = Year.now().getValue();
    char KEY_SEPARATOR = '|';
    char GERMAN_DECIMAL_SEPARATOR = ',';
    char POINT_DECIMAL_SEPARATOR = '.';
    float MIN_CONDITION_RATING = 1.0f;
    float MAX_CONDITION_RATING = 4.0f;
    float CONDITION_RATING_SCALE_FACTOR = 10.0f;
    float MIN_DIMENSION_METERS = 0.0f;
    float MAX_DIMENSION_METERS = 5000.0f;
    float MIN_AREA_TOLERANCE = 0.5f;
    float RELATIV_AREA_TOLERANCE = 0.05f;
    String NUMERIC_TEXT_PATTERN = "[0-9.,\\s]+";


    float MAX_LENGTH_METERS = 5000.0f;
    float MAX_WIDTH_METERS = 100.0f;
    double MIN_X_COORDINATE = 280000.0;
    double MAX_X_COORDINATE = 920000.0;
    double MIN_Y_COORDINATE = 5200000.0;
    double MAX_Y_COORDINATE = 6100000.0;

    /*----------- Tokens -----------*/
    int NAME_INDEX = 0;
    int NUMBER_INDEX = 1;
    int SUB_STRUCTURE_TYPE_INDEX = 2;
    int YEAR_SUPERSTRUCTURE_INDEX = 3;
    int YEAR_SUBSTRUCTURE_INDEX = 4;
    int MATERIAL_CLASS = 5;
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
    String LINE_BREAK_REPLACEMENT = " ";
    double NANOS_PER_MILLISECOND = 1_000_000.0;
    int PREVIEW_COUNT = 5;


}
