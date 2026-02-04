package Services;

import Model.Etudiant;
import Message.MessagesAjout;
import Message.MessagesAffichage;
import Message.MessagesResultat;
import Validateur.ValidateurAge;
import Validateur.ValidateurTelephone;
import Validateur.ValidateurMontant;
import java.util.ArrayList;
import java.util.Scanner;

public class EtudiantService {

    private ArrayList<Etudiant> etudiants = new ArrayList<>();

    public void ajouterEtudiant(Scanner scanner) {
        System.out.println(MessagesAjout.TITRE.getMessage());

        System.out.print(MessagesAjout.INVITE_NOM.getMessage());
        String nom = scanner.nextLine();

        int age;
        do {
            System.out.print(MessagesAjout.INVITE_AGE.getMessage());
            age = Integer.parseInt(scanner.nextLine());
            if (!ValidateurAge.estValide(age)) {
                System.out.println(ValidateurAge.getMessageErreur());
            }
        } while (!ValidateurAge.estValide(age));

        String telephone;
        do {
            System.out.print(MessagesAjout.INVITE_TELEPHONE.getMessage());
            telephone = scanner.nextLine();
            if (!ValidateurTelephone.estValide(telephone)) {
                System.out.println(ValidateurTelephone.getMessageErreur());
            }
        } while (!ValidateurTelephone.estValide(telephone));

        System.out.print(MessagesAjout.INVITE_BOURSIER.getMessage());
        boolean boursier = scanner.nextLine().equalsIgnoreCase("oui");

        float bourse = 0;
        if (boursier) {
            do {
                System.out.print(MessagesAjout.INVITE_MONTANT_BOURSE.getMessage());
                bourse = Float.parseFloat(scanner.nextLine());
                if (!ValidateurMontant.estValide(bourse)) {
                    System.out.println(ValidateurMontant.getMessageErreur());
                }
            } while (!ValidateurMontant.estValide(bourse));
        }

        float aide;
        do {
            System.out.print(MessagesAjout.INVITE_MONTANT_AIDE.getMessage());
            aide = Float.parseFloat(scanner.nextLine());
            if (!ValidateurMontant.estValide(aide)) {
                System.out.println(ValidateurMontant.getMessageErreur());
            }
        } while (!ValidateurMontant.estValide(aide));

        Etudiant e = new Etudiant(nom, age, telephone, boursier, bourse, aide);
        etudiants.add(e);

        System.out.println(MessagesResultat.AJOUT_SUCCES.getMessage());
        System.out.println(MessagesResultat.LABEL_MATRICULE.getMessage() + e.getMatricule());
    }

    public void afficherTous() {
        if (etudiants.isEmpty()) {
            System.out.println(MessagesAffichage.LISTE_VIDE.getMessage());
            return;
        }
        etudiants.forEach(System.out::println);
    }

    public void afficherBoursiers() {
        etudiants.stream()
                .filter(Etudiant::isBoursier)
                .forEach(System.out::println);
    }

    public void afficherNonBoursiers() {
        etudiants.stream()
                .filter(e -> !e.isBoursier())
                .forEach(System.out::println);
    }

    public void rechercherMatricule(Scanner scanner) {
        System.out.print(MessagesAffichage.INVITE_MATRICULE.getMessage());
        String mat = scanner.nextLine();

        for (Etudiant e : etudiants) {
            if (e.getMatricule().equals(mat)) {
                System.out.println(e);
                return;
            }
        }
        System.out.println(MessagesAffichage.NON_TROUVE.getMessage());
    }

    public float sommeBourses() {
        float somme = 0;
        for (Etudiant e : etudiants) {
            if (e.isBoursier()) {
                somme += e.getMontantBourse();
            }
        }
        return somme;
    }

    public float sommeAides() {
        float somme = 0;
        for (Etudiant e : etudiants) {
            somme += e.getMontantAide();
        }
        return somme;
    }
}
