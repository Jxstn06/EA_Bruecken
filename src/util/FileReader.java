package util;


import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Justin Luca Schmidt
 * @FileName: TextFileReader
 * @Description: Liest eine Textdatei zeilenweise ein.
 */
public class FileReader
{

    /**
     * @Description: Liest alle Zeilen einer Textdatei.
     * @precondition Path und Charset duerfen nicht null sein!
     * @postcondition liefert alle Zeilen in Dateireihenfolge, ohne Zeilenende
     * @param path {@link res.Constants}
     * @param charset {@link res.Constants}
     * @return alle Zeilen der Datei
     * @throws IOException wenn die Datei nicht gelesen werden kann
     */
    public List<String> readLines(final Path path, final Charset charset) throws IOException
    {
        final List<String> lines = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path, charset))
        {
                String line = reader.readLine();

                while ( line != null )
                {
                    lines.add(line);
                    line = reader.readLine();
                }

            return lines;
        }
    }
}