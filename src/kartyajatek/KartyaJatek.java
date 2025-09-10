package kartyajatek;


public class KartyaJatek {

    static String[] pakli = new String[22];
    public static void main(String[] args) {
        //feladat: tömb feltöltés és kiírás
        //bek
   
        indito();
        beker();
    }

    private static void indito() {
         
        osszeallit();
        kirak();
    }

    public static String[] osszeallit() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};
        int db = 1;
       
        for (int i = 0; i < szinek.length-1; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                pakli[db++] = szinek[i] + "_" + ertekek[j];
            }
        }
        for (int i = 0; i < 3; i++) {
            pakli[db++] = szinek[3] + "_" + ertekek[i];
        }
       
        return pakli;
    }

    private static void kirak() {
        for (int i = 0; i < pakli.length; i++) {
            System.out.println("%-7s".formatted(pakli[i]));
            if(i%3==0){
                System.out.println("\n");
            }
        }
    }

    private static void beker() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
   
   
}