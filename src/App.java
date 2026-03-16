import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import hashmap.*;

void main() {

    double vinst = 0;

    Vara v1 = new Vara("Kaffe", 25.0, 5);
    Vara v2 = new Vara("Bulle", 20, 5);
    Vara v3 = new Vara("Läsk", 15, 3);
    Vara v4 = new Vara("Glass", 10, 3);
    Vara v5 = new Vara("Godispåsar", 10, 3);

    HashMap<String, Vara> kioskregister = new HashMap<>();
    kioskregister.put(v1.getNamn().toLowerCase(), v1);
    kioskregister.put(v2.getNamn().toLowerCase(), v2);
    kioskregister.put(v3.getNamn().toLowerCase(), v3);
    kioskregister.put(v4.getNamn().toLowerCase(), v4);
    kioskregister.put(v5.getNamn().toLowerCase(), v5);

    Boolean on = true;

    while (on) {
        // "Meny"
        IO.println("Kioskregister:  \n" + kioskregister);

        // Frågar om vara
        String varaString = IO.readln("ANGE SÅLD VARA (tom för avsluta): ").trim().toLowerCase();

        // om strängen är tom stäng programmet
        if (varaString == null || varaString.isBlank())
            on = false;

        try {
            
            //hämtar varan från hashmap 
            Vara vara = kioskregister.get(varaString.toLowerCase());
            // Ser till att den inte är tomm 
            if(vara == null) throw new IllegalArgumentException("Varan är inte tillgänglig");

            // om varan är slut 
            if (vara.getAntal() == 0) {

                String svar = IO.readln("Varan är slut. Köp in nya? (ja/nej): ").trim();
                
                if (svar.equalsIgnoreCase("ja")) {
                    svar = IO.readln("antal? (1-5)").trim();
                    try {
                        int antal = Integer.parseInt(svar);
                        if (antal > 5 || antal < 1)
                            throw new IllegalArgumentException("Ogiltigt antal");
                        vara.köp_in(antal);
                        vinst -= vara.getPris() / 2;
                        IO.println("Vinst: " + vinst);

                    } catch (Exception e) {
                        IO.println("FEL: " + e.getMessage());
                    }
                }
            } else {
                vara.sälj();
                vinst += vara.getPris();
                IO.println("Vinst: " + vinst);
            }

        } catch (Exception e) {
            IO.println("FEL: " + e.getMessage());
        }

    }
}
