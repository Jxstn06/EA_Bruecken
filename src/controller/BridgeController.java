package controller;

import model.RejectedLine;
import model.bridge.Bridge;
import res.Constants;
import res.Strings;
import util.CsvLineParser;
import util.CsvLineReader;
import view.BridgeConsoleView;
import view.ExceptionReporter;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeController
 * @Description: Steuert den Ablauf: Einlesen, Zerlegen, Pruefen, Erzeugen der Bruecken.
 */
public class BridgeController
{
    private final CsvLineReader csvLineReader;
    private final CsvLineParser csvLineParser;
    private final ExceptionReporter exceptionReporter;
    private final BridgeFactory bridgeFactory;

    public BridgeController ( final CsvLineReader csvLineReader,
                              final CsvLineParser csvLineParser,
                              final ExceptionReporter exceptionReporter,
                              final BridgeFactory bridgeFactory)
    {
        this.csvLineReader     = csvLineReader;
        this.csvLineParser     = csvLineParser;
        this.exceptionReporter = exceptionReporter;
        this.bridgeFactory     = bridgeFactory;
    }

    public List<Bridge> loadBridges ( final Path path, final Charset charset ) throws IOException
    {
        // Ueberprueft, ob der Pfad, sowie das Charset nicht null sind.
        Objects.requireNonNull(path, Strings.MESSAGE_PATH_NULL);
        Objects.requireNonNull(charset, Strings.MESSAGE_CHARSET_NULL);

        // Die Zeilen einer uebergebenden Datei.
        final List<String> lines = this.csvLineReader.readLines(path, charset);

        // Eine Liste die alle verworfenen Zeilen die waehrend dem Prozess der Einlesung und Validierung der Bruecken auftreten.
        final List<RejectedLine> rejectedLines = new ArrayList<>();

        // Eine Liste der tokenisierten Zeilen einer Datei.
        final List<String[]> tokenizedLines = this.csvLineParser.splitLines(lines, rejectedLines);

        for (final RejectedLine rejectedline : rejectedLines)
        {
            this.exceptionReporter.report(rejectedline);
        }
    }
}