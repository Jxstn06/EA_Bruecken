package util;

import res.Strings;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author Justin Luca Schmidt
 * @FileName: CsvLineReader
 * @Description: Liest alle Zeilen einer Textdatei ueber die Java-Stream-API ein.
 */
public class CsvLineReader
{
    /**
     * Liest alle Zeilen einer Datei mit dem angegebenen Zeichensatz.
     * Precondition: path und charset duerfen nicht null sein; path muss auf eine lesbare Datei zeigen.
     * Postcondition: liefert eine veraenderbare Liste aller Zeilen in Datei-Reihenfolge.
     * @param path Pfad zur Datei
     * @param charset Zeichensatz der Datei
     * @return Liste der gelesenen Zeilen
     * @throws IOException falls die Datei nicht gelesen werden kann
     */
    public List<String> readLines(final Path path, final Charset charset) throws IOException
    {
        Objects.requireNonNull(path, Strings.MESSAGE_PATH_MUST_NOT_BE_NULL);
        Objects.requireNonNull(charset, Strings.MESSAGE_CHARSET_MUST_NOT_BE_NULL);

        try (Stream<String> lines = Files.lines(path, charset))
        {
            return lines.collect(Collectors.toList());
        }
    }
}