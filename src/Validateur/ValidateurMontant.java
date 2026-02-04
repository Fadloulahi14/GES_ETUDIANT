package Validateur;


public class ValidateurMontant {

  
    public static boolean estValide(float montant) {
        return montant >= 0;
    }

   
    public static boolean estValide(double montant) {
        return montant >= 0;
    }

  
    public static String getMessageErreur() {
        return "Le montant ne peut pas être négatif.";
    }

 
    public static boolean estPositif(float montant) {
        return montant > 0;
    }
}
