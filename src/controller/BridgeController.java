package controller;

import model.bridge.Bridge;
import res.Constants;
import res.Strings;
import util.CsvFieldSplitter;
import util.CsvLineReader;
import view.BridgeConsoleView;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeController
 * @Description: Steuert das Einlesen der Bruecken-CSV-Datei und misst die Bearbeitungszeit.
 */
public class BridgeController
{
    private static final char QUOTE_CHARACTER = Constants.QUOTE.charAt(Constants.RECORD_INDEX);

    private final CsvLineReader csvLineReader;
    private final CsvFieldSplitter csvFieldSplitter;
    private final BridgeFactory bridgeFactory;
    private final BridgeConsoleView bridgeConsoleView;

    /**
     * Erstellt einen neuen BridgeController.
     * <p>
     * @precondition Alle Parameter duerfen nicht null sein.
     * @postcondition Ein neuer Controller ist betriebsbereit.
     * @param csvLineReader liest die Zeilen der Datei
     * @param csvFieldSplitter zerlegt die Zeilen in Felder
     * @param bridgeFactory erzeugt die Bruecken-Objekte
     * @param bridgeConsoleView gibt die Ergebnisse auf der Konsole aus
     */
    public BridgeController ( final CsvLineReader csvLineReader,
                              final CsvFieldSplitter csvFieldSplitter,
                              final BridgeFactory bridgeFactory,
                              final BridgeConsoleView bridgeConsoleView )
    {
        this.csvLineReader      = Objects.requireNonNull(csvLineReader, Strings.MESSAGE_READER_NULL);
        this.csvFieldSplitter   = Objects.requireNonNull(csvFieldSplitter, Strings.MESSAGE_SPLITTER_NULL);
        this.bridgeFactory      = Objects.requireNonNull(bridgeFactory, Strings.MESSAGE_FACTORY_NULL);
        this.bridgeConsoleView  = Objects.requireNonNull(bridgeConsoleView, Strings.MESSAGE_VIEW_NULL);
    }

    /**
     * Liest die Datei ein, gibt die Ergebnisse und die Einlesezeit aus. Fehler werden auf der Konsole gemeldet.
     * <p>
     * @precondition path darf nicht null sein.
     * @postcondition Die Ergebnisse stehen auf der Konsole. Bei einem Lesefehler wird nur die Fehlermeldung ausgegeben.
     * @param path Pfad zur CSV-Datei
     */
    public void loadAndReport ( final Path path )
    {
        Objects.requireNonNull(path, Strings.MESSAGE_PATH_NULL);

        final long startTimeNanos = System.nanoTime();
        try
        {
            final List<Bridge> bridges = this.loadBridges(path);
            final long durationNanos = System.nanoTime() - startTimeNanos;
            this.bridgeConsoleView.printLoadResult(bridges, durationNanos);
        }
        catch (final IOException caughtException)
        {
            this.bridgeConsoleView.printError(caughtException);
        }
    }

    /**
     * Liest alle Bruecken aus der Datei ein.
     * <p>
     * @precondition path darf nicht null sein und muss auf eine lesbare Datei zeigen.
     * @postcondition Liefert eine Liste mit einem Bridge-Objekt je nicht leerem Datensatz, in Datei-Reihenfolge.
     * @param path Pfad zur CSV-Datei
     * @return Liste der eingelesenen Bruecken
     * @throws IOException falls die Datei nicht gelesen werden kann
     */
    public List<Bridge> loadBridges ( final Path path ) throws IOException
    {
        Objects.requireNonNull(path, Strings.MESSAGE_PATH_NULL);

        final List<String> rawLines = this.csvLineReader.readLines(path, Charset.forName(Constants.CHARSET_NAME));
        final List<String> records = this.joinMultiLineRecords(rawLines);

        return records.stream()
                .skip(Constants.FIRST_DATA_LINE_INDEX)
                .filter(record -> !record.isBlank())
                .map(this.csvFieldSplitter::splitFields)
                .map(this.bridgeFactory::createBridge)
                .collect(Collectors.toList());
    }

    /**
     * Fuegt Zeilen zusammen, die zu einem Datensatz gehoeren. Ein Datensatz ist offen, solange er
     * eine ungerade Anzahl Anfuehrungszeichen hat.
     * <p>
     * @precondition lines darf nicht null sein.
     * @postcondition Liefert eine Liste vollstaendiger Datensaetze. Ein am Dateiende offen gebliebener
     *                Datensatz wird unveraendert angehaengt.
     * @param lines alle physischen Zeilen der Datei
     * @return Liste der zusammengefuegten Datensaetze
     */
    private List<String> joinMultiLineRecords ( final List<String> lines )
    {
        Objects.requireNonNull(lines, Strings.MESSAGE_LINES_NULL);

        final List<String> records = new ArrayList<>();
        final StringBuilder pendingRecord = new StringBuilder();
        for (final String line : lines)
        {
            if (pendingRecord.length() > Constants.EMPTY_LENGTH)
            {
                pendingRecord.append(Constants.LINE_BREAK_REPLACEMENT);
            }
            pendingRecord.append(line);
            if (this.countQuotes(pendingRecord) % Constants.QUOTE_PAIR_SIZE == Constants.EMPTY_LENGTH)
            {
                records.add(pendingRecord.toString());
                pendingRecord.setLength(Constants.EMPTY_LENGTH);
            }
        }
        if (pendingRecord.length() > Constants.EMPTY_LENGTH)
        {
            records.add(pendingRecord.toString());
        }
        return records;
    }

    /**
     * Zaehlt die Anfuehrungszeichen in einem Text per Stream.
     * <p>
     * @precondition text darf nicht null sein.
     * @postcondition Liefert die Anzahl der Anfuehrungszeichen.
     * @param text der zu pruefende Text
     * @return Anzahl der Anfuehrungszeichen
     */
    private int countQuotes ( final CharSequence text )
    {
        return (int) text.chars()
                .filter(character -> character == QUOTE_CHARACTER)
                .count();
    }
}