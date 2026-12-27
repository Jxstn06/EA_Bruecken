package view;

import model.bridge.Bridge;
import res.Constants;
import res.Strings;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeConsoleView
 * @Description: Gibt Ergebnisse und Zeitmessungen auf der Konsole aus. Enthaelt keine Fachlogik.
 */
public class BridgeConsoleView
{
    /**
     * Gibt die Anzahl, die Einlesezeit und eine Vorschau der Bruecken aus.
     * <p>
     * @precondition bridges und ihre Eintraege duerfen nicht null sein; durationNanos ist nicht negativ.
     * @postcondition Die Ausgabe erscheint auf der Standardausgabe.
     * @param bridges die eingelesenen Bruecken
     * @param durationNanos die Einlesezeit in Nanosekunden
     */
    public void printLoadResult ( final List<Bridge> bridges, final long durationNanos )
    {
        Objects.requireNonNull(bridges, Strings.MESSAGE_BRIDGES_NULL);

        System.out.println(String.format(Strings.CONSOLE_LOAD_COUNT, bridges.size()));
        System.out.println(String.format(Strings.CONSOLE_LOAD_DURATION, durationNanos / Constants.NANOS_PER_MILLISECOND));
        bridges.stream()
                .limit(Constants.PREVIEW_COUNT)
                .forEach(System.out::println);
    }

    /**
     * Gibt eine Fehlermeldung aus.
     * <p>
     * @precondition caughtException darf nicht null sein.
     * @postcondition Die Meldung erscheint auf der Fehlerausgabe.
     * @param caughtException die aufgetretene Ausnahme
     */
    public void printError ( final IOException caughtException )
    {
        Objects.requireNonNull(caughtException, Strings.MESSAGE_EXCEPTION_NULL);
        System.err.println(String.format(Strings.CONSOLE_ERROR, caughtException.getMessage()));
    }
}