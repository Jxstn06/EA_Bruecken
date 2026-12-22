package controller;

import res.Constants;
import util.FileReader;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeLoader
 * @Description:
 * @unfinished: KOMMENTARE!!!
 */
public class BridgeLoader
{
    private final FileReader fileReader;

    /**
     * Erstellt ein neues Objekt der Klasse {@link BridgeLoader}
     * @precondition File darf nicht null sein
     * @postcondition Der Loader ist einsatzbereit
     * @param fileReader liest die Zeilen der Datei
     */
    public BridgeLoader(final FileReader fileReader)
    {
        this.fileReader = fileReader;
    }

    public List<String[]> loadBridges(final Path filePath, final Charset charset) throws IOException
    {
        final List<String> lines = this.fileReader.readLines(filePath, charset);
        final List<String[]> valueRows = new ArrayList<>();

        for ( int lineIndex = Constants.HEADER_LINE_COUNT; lineIndex < lines.size(); lineIndex = lineIndex + 1 )
        {
            final String record = lines.get(lineIndex).split(Constants.RECORD_END, Constants.RECORD_END_LIMIT)[Constants.RECORD_INDEX];
            final String[] values = record.split(Constants.DELIMITER, Constants.KEEP_EMPTY_FIELDS);

            if ( values.length == Constants.DATASET_LENGTH )
            {
                valueRows.add(values);
            }
        }

        return valueRows;
    }
}
