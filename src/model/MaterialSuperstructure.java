package model;

import res.MaterialSuperstructureResources;

/**
 * @author Justin Luca Schmidt / Claude
 */
public enum MaterialSuperstructure
{
    ALUMINIUM(MaterialSuperstructureResources.ALUMINIUM),
    BETON(MaterialSuperstructureResources.BETON),
    GESCHWEISSTES_HOHLPROFIL(MaterialSuperstructureResources.GESCHWEISSTES_HOHLPROFIL),
    GESCHWEISSTES_VOLLPROFIL(MaterialSuperstructureResources.GESCHWEISSTES_VOLLPROFIL),
    HEIMISCHES_HOLZ(MaterialSuperstructureResources.HEIMISCHES_HOLZ),
    HEIMISCHES_LEIMHOLZ(MaterialSuperstructureResources.HEIMISCHES_LEIMHOLZ),
    HEIMISCHES_VOLLHOLZ(MaterialSuperstructureResources.HEIMISCHES_VOLLHOLZ),
    HOLZ(MaterialSuperstructureResources.HOLZ),
    KUNSTSTOFFE_TRANSPARENTE_MATERIALIEN(MaterialSuperstructureResources.KUNSTSTOFFE_TRANSPARENTE_MATERIALIEN),
    KUENSTLICHER_STEIN(MaterialSuperstructureResources.KUENSTLICHER_STEIN),
    METALL(MaterialSuperstructureResources.METALL),
    NATURSTEIN(MaterialSuperstructureResources.NATURSTEIN),
    POLYKARBONAT(MaterialSuperstructureResources.POLYKARBONAT),
    SCHWEISSPROFIL(MaterialSuperstructureResources.SCHWEISSPROFIL),
    SONSTIGE_KUNSTSTOFFE(MaterialSuperstructureResources.SONSTIGE_KUNSTSTOFFE),
    SPANNBETON(MaterialSuperstructureResources.SPANNBETON),
    SPANNBETONFERTIGTEILE_MIT_ORTBETON(MaterialSuperstructureResources.SPANNBETONFERTIGTEILE_MIT_ORTBETON),
    SPANNBETONFERTIGTEILE_MIT_ORTBETON_IM_VERBUND(MaterialSuperstructureResources.SPANNBETONFERTIGTEILE_MIT_ORTBETON_IM_VERBUND),
    SPANNBETONFERTIGTEILE_MIT_ORTBETON_OHNE_VERBUND(MaterialSuperstructureResources.SPANNBETONFERTIGTEILE_MIT_ORTBETON_OHNE_VERBUND),
    SPANNLEICHTBETON(MaterialSuperstructureResources.SPANNLEICHTBETON),
    SPRITZBETON(MaterialSuperstructureResources.SPRITZBETON),
    SPUNDWAND(MaterialSuperstructureResources.SPUNDWAND),
    STAHL(MaterialSuperstructureResources.STAHL),
    STAHL_BETON(MaterialSuperstructureResources.STAHL_BETON),
    STAHL_HOLZ(MaterialSuperstructureResources.STAHL_HOLZ),
    STAHLBETON(MaterialSuperstructureResources.STAHLBETON),
    STAHLBETONFERTIGTEILE_MIT_ORTBETON(MaterialSuperstructureResources.STAHLBETONFERTIGTEILE_MIT_ORTBETON),
    STAHLBETONFERTIGTEILE_MIT_ORTBETON_IM_VERBUND(MaterialSuperstructureResources.STAHLBETONFERTIGTEILE_MIT_ORTBETON_IM_VERBUND),
    STAHLBETONFERTIGTEILE_MIT_ORTBETON_OHNE_VERBUND(MaterialSuperstructureResources.STAHLBETONFERTIGTEILE_MIT_ORTBETON_OHNE_VERBUND),
    STAHLLEICHTBETON(MaterialSuperstructureResources.STAHLLEICHTBETON),
    STAHLTRAGWERK_MIT_BETONFERTIGTEILEN_IM_VERBUND(MaterialSuperstructureResources.STAHLTRAGWERK_MIT_BETONFERTIGTEILEN_IM_VERBUND),
    STAHLTRAGWERK_MIT_BETONFERTIGTEILEN_OHNE_VERBUND(MaterialSuperstructureResources.STAHLTRAGWERK_MIT_BETONFERTIGTEILEN_OHNE_VERBUND),
    STAHLTRAGWERK_MIT_BETONPLATTE_IM_VERBUND(MaterialSuperstructureResources.STAHLTRAGWERK_MIT_BETONPLATTE_IM_VERBUND),
    STAHLTRAGWERK_MIT_BETONPLATTE_OHNE_VERBUND(MaterialSuperstructureResources.STAHLTRAGWERK_MIT_BETONPLATTE_OHNE_VERBUND),
    STAHLTRAEGER_MIT_HOLZBELAG(MaterialSuperstructureResources.STAHLTRAEGER_MIT_HOLZBELAG),
    STEIN(MaterialSuperstructureResources.STEIN),
    TROPISCHES_HOLZ(MaterialSuperstructureResources.TROPISCHES_HOLZ),
    TROPISCHES_LEIMHOLZ(MaterialSuperstructureResources.TROPISCHES_LEIMHOLZ),
    TROPISCHES_VOLLHOLZ(MaterialSuperstructureResources.TROPISCHES_VOLLHOLZ),
    UNBEWEHRTER_BETON(MaterialSuperstructureResources.UNBEWEHRTER_BETON),
    WALZPROFIL(MaterialSuperstructureResources.WALZPROFIL),
    WALZTRAEGER_IN_BETON(MaterialSuperstructureResources.WALZTRAEGER_IN_BETON),
    WELLPROFIL(MaterialSuperstructureResources.WELLPROFIL),
    WETTERFESTER_STAHL(MaterialSuperstructureResources.WETTERFESTER_STAHL),
    UNKNOWN(MaterialSuperstructureResources.UNKNOWN);

    private final String label;

    MaterialSuperstructure (final String label)
    {
        this.label = label;
    }

    /**
     * Sucht das Ueberbau-Material zu einem Text aus der CSV-Datei.
     * <p>
     * @precondition label ist nicht null.
     * @postcondition Liefert das passende Material oder UNKNOWN, wenn kein Label passt.
     * @deliberate-omission Gross- und Kleinschreibung werden nicht angeglichen, da die Daten einheitlich sind.
     * @param label der Text aus der CSV-Datei
     * @return das gefundene Material oder UNKNOWN
     */
    public static MaterialSuperstructure findByLabel(final String label)
    {
        final String trimmedLabel = label.trim();
        for (final MaterialSuperstructure candidate : MaterialSuperstructure.values())
        {
            if (candidate.getLabel().equals(trimmedLabel))
            {
                return candidate;
            }
        }
        return UNKNOWN;
    }

    /*----------- Getter -----------*/

    public String getLabel()
    {
        return this.label;
    }
}
