package model.bridge;

import res.Constants;

/**
 * @author Justin Luca Schmidt
 * @FileName: BridgeNumber
 * @Description: Bauwerksnummer einer Bruecke. Eine gueltige Nummer hat genau sieben Stellen.
 */
public class BridgeNumber
{
    private final int bridgeNumber;

    /**
     * Erstellt eine Bauwerksnummer.
     * <p>
     * @precondition bridgeNumber liegt zwischen MIN_BRIDGE_NUMBER und MAX_BRIDGE_NUMBER.
     * @postcondition Die Nummer ist gespeichert und kann nicht veraendert werden.
     * @param bridgeNumber die siebenstellige Bauwerksnummer
     * @throws IllegalArgumentException falls bridgeNumber nicht sieben Stellen hat
     */
    public BridgeNumber ( final int bridgeNumber )
    {
        if (bridgeNumber < Constants.MIN_BRIDGE_NUMBER || bridgeNumber > Constants.MAX_BRIDGE_NUMBER)
        {
            throw new IllegalArgumentException(String.valueOf(bridgeNumber));
        }

        this.bridgeNumber = bridgeNumber;
    }

    @Override
    public String toString ( )
    {
        return String.format(Constants.BRIDGE_NUMBER_FORMAT, this.bridgeNumber);
    }

    /*----------- Getter -----------*/

    public int getBridgeNumber ( )
    {
        return this.bridgeNumber;
    }
}