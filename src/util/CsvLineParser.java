package util;

import model.RejectedLine;
import res.Constants;
import res.Strings;
import view.ExceptionReporter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CsvLineParser
{
    public List<String[]> splitLines(final List<String> lines, final List<RejectedLine> rejectedLines)
    {
        // Ueberprueft, ob das uebergebende Objekt null ist.
        Objects.requireNonNull(lines, Strings.MESSAGE_LINES_MUST_NOT_BE_NULL);

        final List<String[]> tokenizedLines = new ArrayList<>();

        for (String line : lines)
        {
            try
            {
                tokenizedLines.add(tokenizeLine(line));
            }
            catch (IllegalArgumentException caughtException)
            {
                rejectedLines.add(new RejectedLine(line, caughtException.getMessage()));
            }
        }

        return tokenizedLines;
    }

    private String[] tokenizeLine(final String line)
    {
        // Neuer Array dessen Elemente aus dem gesplitteten line bestehen.
        final List<String> newLine = new ArrayList<>();

        /*
         * Ein StringBuilder Objekt, dass es ermoeglicht die Zeichen zu speicher und nach
         * jedem gueltigem Trennzeichen in die neue Zeile als Substring zu uebergeben.
         */
        StringBuilder token = new StringBuilder();

        // Wahrheitswärt, ob man sich momentan innerhalb Anführungszeichen befindet.
        boolean insideQuotes = Constants.FALSE;

        // Hier wird das RECORD_END innerhalb der Zeile entfernt und mit einem leeren String ersetzt.
        String lineWithoutEnd = line.replace(Constants.RECORD_END, Constants.EMPTY);

        for (char currentChar : lineWithoutEnd.toCharArray())
        {
            switch (currentChar)
            {
                // Hier wird jedes Anfuehrungszeichen aus dem String ueberspruengen.
                case Constants.QUOTE_CHAR -> insideQuotes = !insideQuotes;
                // Hier werden alle Trennzeichen betrachtet, ob sie innerhalb oder außerhalb Anfuehrungszeichen sind.
                case Constants.DELIMITER_CHAR ->
                {
                    if (!insideQuotes)
                    {
                        newLine.add(token.toString());
                        token.setLength(0);
                    }
                }
                // Standard Case, hier wird jeder "normale" Charakter dem Token hinzugefeugt.
                default -> token.append(currentChar);
            }
        }
        // Hier wird eine Exception geworfen, falls die Zeile eine unregelmaeßige Anzahl an Anfuehrungszeichen besitzt.
        if (insideQuotes)
        {
            throw new IllegalArgumentException(Strings.EXCEPTION_INVALID_NUMBER_OF_QUOTES);
        }

        // Hier wird der letzte Token uebergeben, dessen Trennzeichen am Ende fehlt.
        newLine.add(token.toString());
        return newLine.toArray(new String[0]);
    }
}
