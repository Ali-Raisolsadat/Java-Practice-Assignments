import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Telescope> telescopes = new ArrayList<Telescope>();

        telescopes.add(new Achromatic(350,70,"Meade","ETX-70AT", "20050714F",'B'));
        telescopes.add(new Apochromatic(420,72,"Sky-Watcher","Evostar 72 APO", "201908A27F4",'I'));

        Telescope t3 = new Newtonian(1200,200,"Sky-Watcher","Classic Dobsonian 200P", "2014G03N8A55", 'B');
        t3.addNote("This unit includes a Dobsonian base, as well as two eyepieces and a finderscope.");
        telescopes.add(t3);

        Telescope t5 = new BirdJones(508,127,"Celestron","PowerSeeker 127", "2001F4H8YG32U", 'B');
        t5.addNote("MANAGER: this should be marked 'used, as-is, no returns'");
        telescopes.add(t5);

        telescopes.add(new MaksutovCassegrain(1500,127,"Sky-Watcher","127mm BK MAK", "2016V0NDA", 'I'));
        Telescope t6 = new SchmidtCassegrain(2032,203,"Celestron","EdgeHD-800", "2019K31TH", 'A');
        t6.addNote("This is an advanced SCT, capable of deep sky imaging and planetary imaging.");
        telescopes.add(t6);
        telescopes.add(new RitcheyChretien(1624,200,"iOptron","RC8", "RC4HG8184QZ", 'A'));
        telescopes.add(new RoweAckermannSchmidtAstrograph(400,203,"Celestron","RASA 8", "XR4TI107", 'I'));

        telescopes.add(new Newtonian(1000,100,"DeNada","VapourTube 100", "000H000N00", 'B'));

        for (Telescope t : telescopes)
        {
            System.out.println(t);
        }

        System.out.println("\n\nTest other methods...\n\n");
        // demonstrate the equals and compareTo methods.
        Telescope first = telescopes.get(5);
        Telescope second = telescopes.get(8);
        System.out.print("The " + first.getBrandAndModel() + " and " +
                second.getBrandAndModel() + " are ");
        if (first.equals(second)) // compare them
        {
            System.out.println("the same focal ratio.");
        }
        else
        {
            System.out.println("NOT the same focal ratio.");
        }

        first = telescopes.get(0);
        second = telescopes.get(1);
        System.out.print("The " + first.getBrandAndModel() + " is ");
        if (first.compareTo(second) < 0)
        {
            System.out.print("faster");
        }
        else if (first.compareTo(second) > 0)
        {
            System.out.print("slower");
        }
        else
        {
            System.out.print("the same speed as");
        }
        System.out.println(" the " + second.getBrandAndModel() + ".");

        System.out.println();

        Telescope target = telescopes.get(5);
        System.out.println("Using a 9mm eyepiece, the " + target.getBrandAndModel() +
                " would give " + target.getMagnification(9) + "x magnification.");
    }
}