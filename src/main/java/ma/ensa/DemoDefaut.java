package ma.ensa;

public class DemoDefaut {
    public void tester(String texte) {
        try {
            Integer.parseInt(texte);
        } catch (NumberFormatException e) {
        }
    }
}