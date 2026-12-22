import model.FederalStates;
import model.Geolocation;
import model.UTMCoordinate;

public class Main
{
    public static void main(String[] args)
    {
        /*----------- Testig area -----------*/
        UTMCoordinate utmCoordinate = new UTMCoordinate(15, 30);
        Geolocation geolocation = new Geolocation("Bremen", "Bremen", FederalStates.BREMEN, utmCoordinate);
        System.out.println(geolocation);
    }
}
