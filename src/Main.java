import controller.BridgeController;
import controller.BridgeFactory;
import res.Constants;
import util.CsvFieldSplitter;
import util.CsvLineReader;
import view.BridgeConsoleView;

import java.nio.file.Paths;

/**
 * @author Justin Luca Schmidt
 * @FileName: Main
 * @Description: Einstiegspunkt. Main delegiert nur, ohne Logik, Schleifen oder Verzweigungen.
 */
public class Main
{
    /**
     * Startet das Einlesen der Bruecken-Datei.
     * <p>
     * @precondition keine
     * @postcondition Die Bruecken wurden eingelesen und auf der Konsole ausgegeben.
     * @param arguments Kommandozeilenargumente (werden nicht benoetigt)
     */
    public static void main ( final String[] arguments )
    {
        final BridgeController bridgeController = new BridgeController(
                new CsvLineReader(),
                new CsvFieldSplitter(),
                new BridgeFactory(),
                new BridgeConsoleView());
        bridgeController.loadAndReport(Paths.get(Constants.CSV_PATH));
    }
}