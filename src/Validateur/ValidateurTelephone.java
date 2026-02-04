package Validateur;


public class ValidateurTelephone {

  
    private static final String REGEX_TELEPHONE = "^(77|76|70)[0-9]{7}$";

  
    public static boolean estValide(String telephone) {
        if (telephone == null) {
            return false;
        }
        return telephone.matches(REGEX_TELEPHONE);
    }

    public static String getRegex() {
        return REGEX_TELEPHONE;
    }

  
    public static String getMessageErreur() {
        return "Le numéro de téléphone doit commencer par 77, 76 ou 70 suivi de 7 chiffres.";
    }

  
    public static String[] getPrefixesAcceptes() {
        return new String[]{"77", "76", "70"};
    }
}
