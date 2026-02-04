package Validateur;


public class ValidateurNom {

   
    private static final String REGEX_NOM = "^[a-zA-ZÀ-ÿ\\s\\-]+$";

    
    private static final int LONGUEUR_MINIMALE = 2;

   
    private static final int LONGUEUR_MAXIMALE = 100;

 
    public static boolean estValide(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return false;
        }
        String nomTrimme = nom.trim();
        return nomTrimme.length() >= LONGUEUR_MINIMALE 
            && nomTrimme.length() <= LONGUEUR_MAXIMALE
            && nomTrimme.matches(REGEX_NOM);
    }

 
    public static int getLongueurMinimale() {
        return LONGUEUR_MINIMALE;
    }

  
    public static int getLongueurMaximale() {
        return LONGUEUR_MAXIMALE;
    }

   
    public static String getMessageErreur() {
        return "Le nom doit contenir entre " + LONGUEUR_MINIMALE + " et " 
               + LONGUEUR_MAXIMALE + " caractères et ne doit contenir que des lettres.";
    }
}
