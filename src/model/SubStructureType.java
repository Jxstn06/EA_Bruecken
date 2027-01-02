package model;
    
import res.SubStructureTypeResources;

/**
 * @author Justin Luca Schmidt / Claude
 */
public enum SubStructureType
{
    PLATTENBRUECKE(SubStructureTypeResources.PLATTENBRUECKE),
    PLATTENBALKENBRUECKE_TRAEGERROSTBRUECKE(SubStructureTypeResources.PLATTENBALKENBRUECKE_TRAEGERROSTBRUECKE),
    BRUECKE_ALS_GESCHLOSSENER_RAHMEN(SubStructureTypeResources.BRUECKE_ALS_GESCHLOSSENER_RAHMEN),
    BRUECKE_ALS_OFFENER_RAHMEN(SubStructureTypeResources.BRUECKE_ALS_OFFENER_RAHMEN),
    HOHLKASTENBRUECKE(SubStructureTypeResources.HOHLKASTENBRUECKE),
    BALKENBRUECKE_MITTELTRAEGER_TRAPEZPLATTE(SubStructureTypeResources.BALKENBRUECKE_MITTELTRAEGER_TRAPEZPLATTE),
    ROHRBRUECKE_OHNE_UMMANTELUNG(SubStructureTypeResources.ROHRBRUECKE_OHNE_UMMANTELUNG),
    ROHRBRUECKE_MIT_UMMANTELUNG(SubStructureTypeResources.ROHRBRUECKE_MIT_UMMANTELUNG),
    GEWOELBE_BOGENBRUECKE_OHNE_AUFBETON(SubStructureTypeResources.GEWOELBE_BOGENBRUECKE_OHNE_AUFBETON),
    GEWOELBE_BZW_BOGENBRUECKE(SubStructureTypeResources.GEWOELBE_BZW_BOGENBRUECKE),
    GEWOELBE_BOGENBRUECKE_MIT_LASTVERTEILUNGSPLATTE(SubStructureTypeResources.GEWOELBE_BOGENBRUECKE_MIT_LASTVERTEILUNGSPLATTE),
    GEWOELBE_BOGENBRUECKE_MIT_AUFBETON_OHNE_VERBUND(SubStructureTypeResources.GEWOELBE_BOGENBRUECKE_MIT_AUFBETON_OHNE_VERBUND),
    GEWOELBE_BOGENBRUECKE_MIT_AUFBETON_IM_VERBUND(SubStructureTypeResources.GEWOELBE_BOGENBRUECKE_MIT_AUFBETON_IM_VERBUND),
    BALKEN_PLATTEN_MISCHSYSTEM(SubStructureTypeResources.BALKEN_PLATTEN_MISCHSYSTEM),
    BALKENARTIGES_PLATTENARTIGES_TRAGWERK(SubStructureTypeResources.BALKENARTIGES_PLATTENARTIGES_TRAGWERK),
    RAHMENBRUECKE_SCHRAEGSTIELRAHMEN(SubStructureTypeResources.RAHMENBRUECKE_SCHRAEGSTIELRAHMEN),
    RAHMEN_MISCHSYSTEM(SubStructureTypeResources.RAHMEN_MISCHSYSTEM),
    RAHMENBRUECKE_TROG_HAUBE(SubStructureTypeResources.RAHMENBRUECKE_TROG_HAUBE),
    RAHMENBRUECKE(SubStructureTypeResources.RAHMENBRUECKE),
    TROGBRUECKE(SubStructureTypeResources.TROGBRUECKE),
    BOGENBRUECKE_MIT_AUFGESTAENDERTER_FAHRBAHN(SubStructureTypeResources.BOGENBRUECKE_MIT_AUFGESTAENDERTER_FAHRBAHN),
    BOGENBRUECKE_MIT_ABGEHAENGTER_FAHRBAHN(SubStructureTypeResources.BOGENBRUECKE_MIT_ABGEHAENGTER_FAHRBAHN),
    BOGENBRUECKE_ALS_MISCHSYSTEM(SubStructureTypeResources.BOGENBRUECKE_ALS_MISCHSYSTEM),
    BOGENBRUECKE_MIT_BOGENSCHEIBEN(SubStructureTypeResources.BOGENBRUECKE_MIT_BOGENSCHEIBEN),
    BOGENARTIGE_BRUECKE_GEWOELBEBRUECKE(SubStructureTypeResources.BOGENARTIGE_BRUECKE_GEWOELBEBRUECKE),
    SCHRAEGSEILBRUECKE(SubStructureTypeResources.SCHRAEGSEILBRUECKE),
    SCHRAEGSEILBRUECKE_HARFENSYSTEM(SubStructureTypeResources.SCHRAEGSEILBRUECKE_HARFENSYSTEM),
    SCHRAEGSEILBRUECKE_FAECHERSYSTEM(SubStructureTypeResources.SCHRAEGSEILBRUECKE_FAECHERSYSTEM),
    SCHRAEGSEILBRUECKE_BUESCHELSYSTEM(SubStructureTypeResources.SCHRAEGSEILBRUECKE_BUESCHELSYSTEM),
    KLAPPBRUECKE(SubStructureTypeResources.KLAPPBRUECKE),
    DREHBRUECKE(SubStructureTypeResources.DREHBRUECKE),
    HAENGEBRUECKE(SubStructureTypeResources.HAENGEBRUECKE),
    HAENGEGURTBRUECKE(SubStructureTypeResources.HAENGEGURTBRUECKE),
    ZUEGELGURTBRUECKE(SubStructureTypeResources.ZUEGELGURTBRUECKE),
    SPANNBANDBRUECKE(SubStructureTypeResources.SPANNBANDBRUECKE),
    FESTBRUECKENGERAET_D_BRUECKE(SubStructureTypeResources.FESTBRUECKENGERAET_D_BRUECKE),
    FESTBRUECKENGERAET_SS_80(SubStructureTypeResources.FESTBRUECKENGERAET_SS_80),
    FESTBRUECKENGERAET_BAILEY_BRUECKE(SubStructureTypeResources.FESTBRUECKENGERAET_BAILEY_BRUECKE),
    BEHELFSBRUECKE_SONSTIGES_SYSTEM(SubStructureTypeResources.BEHELFSBRUECKE_SONSTIGES_SYSTEM),
    BEHELFSBRUECKE_ALS_WALZTRAEGERBRUECKE(SubStructureTypeResources.BEHELFSBRUECKE_ALS_WALZTRAEGERBRUECKE),
    TRANSPORTBRUECKE_FUER_ROHRLEITUNGEN(SubStructureTypeResources.TRANSPORTBRUECKE_FUER_ROHRLEITUNGEN),
    BRUECKE(SubStructureTypeResources.BRUECKE),
    BRUECKE_MIT_EINER_SPEZIELLEN_RAHMENKONSTRUKTIONEN(SubStructureTypeResources.BRUECKE_MIT_EINER_SPEZIELLEN_RAHMENKONSTRUKTIONEN),
    UNKNOWN(SubStructureTypeResources.UNKNOWN);

    /** Exaktes CSV-Label dieser Konstante. Nach der Konstruktion nie null. */
    private final String label;

    /**
     * Erzeugt eine Konstante des CSV-Labels
     * <p>
     * @precondition Label darf nicht null sein.
     * @postcondition getLabel() liefert das uebergebene Label.
     * @param label das CSV-Label dieser Konstante
     */
    SubStructureType ( final String label )
    {
        this.label = label;
    }

    /**
     * Sucht die Konstante, deren CSV-Label uebergebenden Text entspricht.
     * <p>
     * @precondition Label darf nicht null sein.
     * @postcondition liefert die passende Konstante zurück, sonst UNKNOWN.
     * @param label der Rohtext aus der CSV-Datei
     * @return die passende Konstante oder UNKNOWN
     */
    public static SubStructureType findByLabel (final String label)
    {
        final String trimmedLabel = label.trim();
        for ( final SubStructureType candidate : SubStructureType.values() )
        {
            if ( candidate.getLabel().equals(trimmedLabel) )
            {
                return candidate;
            }
        }
        return UNKNOWN;
    }

    /*----------- Getter -----------*/

    public String getLabel ( )
    {
        return this.label;
    }


}


