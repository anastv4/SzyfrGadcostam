public class szyfryGwaderopoluki {
    public static String szyfruj(String gaderypoluki, String tekst) {
        String wynik = "";
        gaderypoluki = gaderypoluki.toUpperCase();
        tekst = tekst.toUpperCase();

        if (gaderypoluki.length() % 2 != 0) { gaderypoluki = gaderypoluki.substring(0, gaderypoluki.length() - 1); }

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);
            int pozycja = gaderypoluki.indexOf(znak);
            if (pozycja != -1) {
                if (pozycja % 2 == 0) {
                    znak = gaderypoluki.charAt(pozycja + 1);
                } else {
                    znak = gaderypoluki.charAt(pozycja - 1);
                }
            }
            wynik += znak;
        }
        return wynik;
    }

}
