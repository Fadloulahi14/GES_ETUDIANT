package Validateur;


public class ValidateurAge {

    private static final int AGE_MINIMUM = 18;

  
    public static boolean estValide(int age) {
        return age >= AGE_MINIMUM;
    }

   
    public static int getAgeMinimum() {
        return AGE_MINIMUM;
    }

  
    public static String getMessageErreur() {
        return "L'âge doit être supérieur ou égal à " + AGE_MINIMUM + " ans.";
    }
}
