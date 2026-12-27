package util;

import res.Constants;
import res.Strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Justin Luca Schmidt
 * @FileName: CsvFieldSplitter
 * @Description: Zerlegt eine CSV-Zeile in ihre Felder und beachtet Anfuehrungszeichen.
 */
public class CsvFieldSplitter
{
    private static final char QUOTE_CHARACTER = Constants.QUOTE.charAt(Constants.RECORD_INDEX);
    private static final char DELIMITER_CHARACTER = Constants.DELIMITER.charAt(Constants.RECORD_INDEX);

    /**
     * Zerlegt eine Zeile in ihre Felder.
     * <p>
     * @precondition line darf nicht null sein.
     * @postcondition Liefert eine veraenderbare Liste aller Felder. Ein Trennzeichen innerhalb von
     *                Anfuehrungszeichen trennt nicht. Ein doppeltes Anfuehrungszeichen innerhalb eines
     *                gequoteten Feldes wird als einzelnes Anfuehrungszeichen uebernommen.
     * @deliberate-omission Die Anzahl der Felder wird nicht geprueft. Leere und fehlende Felder
     *                      werden erst im BridgeFactory behandelt.
     * @param line eine vollstaendige CSV-Zeile (ggf. aus mehreren physischen Zeilen zusammengefuegt)
     * @return Liste der Felder in Datei-Reihenfolge
     */
    public List<String> splitFields ( final String line )
    {
        Objects.requireNonNull(line, Strings.MESSAGE_LINE_NULL);

        final List<String> fields = new ArrayList<>();
        final StringBuilder currentField = new StringBuilder();
        boolean insideQuotes = false;
        int characterIndex = Constants.RECORD_INDEX;

        while (characterIndex < line.length())
        {
            final char currentCharacter = line.charAt(characterIndex);
            if (insideQuotes && currentCharacter == QUOTE_CHARACTER && this.isQuoteAt(line, characterIndex + Constants.COUNT_INCREMENT))
            {
                currentField.append(QUOTE_CHARACTER);
                characterIndex += Constants.QUOTE_PAIR_SIZE;
            }
            else
            {
                if (currentCharacter == QUOTE_CHARACTER)
                {
                    insideQuotes = !insideQuotes;
                }
                else if (currentCharacter == DELIMITER_CHARACTER && !insideQuotes)
                {
                    fields.add(currentField.toString());
                    currentField.setLength(Constants.EMPTY_LENGTH);
                }
                else
                {
                    currentField.append(currentCharacter);
                }
                characterIndex += Constants.COUNT_INCREMENT;
            }
        }
        fields.add(currentField.toString());
        return fields;
    }

    /**
     * Prueft, ob an der Position ein Anfuehrungszeichen steht.
     * <p>
     * @precondition line darf nicht null sein.
     * @postcondition Liefert true, wenn position innerhalb der Zeile liegt und dort ein Anfuehrungszeichen steht.
     * @param line die Zeile
     * @param position die zu pruefende Position
     * @return true bei Anfuehrungszeichen an dieser Position, sonst false
     */
    private boolean isQuoteAt ( final String line, final int position )
    {
        return position < line.length() && line.charAt(position) == QUOTE_CHARACTER;
    }
}