package model.bridge;

import res.Strings;

import java.util.Objects;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeNumber
 * @Description: Value-Objekt fuer die Bauwerksnummer einer Bruecke. Kapselt die CSV-Spalte "Bauwerksnummer".
 */
public class BridgeNumber
{
    private final String value;

    /**
     * Erstellt eine neue Bauwerksnummer.
     * <p>
     * @precondition value darf nicht null sein und nicht nur aus Leerzeichen bestehen.
     * @postcondition Die Nummer ist ohne umgebende Leerzeichen gespeichert.
     * @deliberate-omission Es wird nicht geprueft, ob der Text nur aus Ziffern besteht. Das ist Teilaufgabe 2.
     * @param value die Bauwerksnummer aus der CSV-Datei
     * @throws IllegalArgumentException falls value leer ist
     */
    public BridgeNumber ( final String value )
    {
        Objects.requireNonNull(value, Strings.MESSAGE_BRIDGE_NUMBER_NULL);
        final String trimmedValue = value.trim();
        if (trimmedValue.isEmpty())
        {
            throw new IllegalArgumentException(Strings.MESSAGE_BRIDGE_NUMBER_EMPTY);
        }
        this.value = trimmedValue;
    }

    /**
     * Vergleicht zwei Bauwerksnummern anhand ihres Textes.
     * <p>
     * @precondition keine
     * @postcondition Liefert true genau dann, wenn otherObject eine BridgeNumber mit gleichem Text ist.
     * @param otherObject das Vergleichsobjekt
     * @return true bei gleicher Nummer, sonst false
     */
    @Override
    public boolean equals ( final Object otherObject )
    {
        if (this == otherObject)
        {
            return true;
        }
        if (!(otherObject instanceof BridgeNumber))
        {
            return false;
        }
        final BridgeNumber otherNumber = (BridgeNumber) otherObject;
        return this.value.equals(otherNumber.value);
    }

    /**
     * Gibt die Bauwerksnummer als Text zurueck.
     * <p>
     * @precondition keine
     * @postcondition Liefert den gespeicherten Text.
     * @return die Bauwerksnummer
     */
    @Override
    public String toString ( )
    {
        return this.value;
    }

    /*----------- Getter -----------*/

    public String getValue ( )
    {
        return this.value;
    }
}