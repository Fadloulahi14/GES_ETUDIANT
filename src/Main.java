import Services.EtudiantService;
import Message.MessagesMenu;
import Message.MessagesAffichage;
import Message.MessagesResultat;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EtudiantService gestion = new EtudiantService();
        int choix;

        do {
            choix = menu();

            switch (choix) {
                case 1 -> gestion.ajouterEtudiant(scanner);
                case 2 -> gestion.afficherTous();
                case 3 -> gestion.afficherBoursiers();
                case 4 -> gestion.afficherNonBoursiers();
                case 5 -> gestion.rechercherMatricule(scanner);
                case 6 -> System.out.println(MessagesAffichage.SOMME_BOURSES.getMessage() + gestion.sommeBourses());
                case 7 -> System.out.println(MessagesAffichage.SOMME_AIDES.getMessage() + gestion.sommeAides());
                case 0 -> System.out.println(MessagesResultat.FIN_PROGRAMME.getMessage());
            }

        } while (choix != 0);
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println(MessagesMenu.TITRE.getMessage());
            System.out.println(MessagesMenu.OPTION_AJOUTER.getMessage());
            System.out.println(MessagesMenu.OPTION_AFFICHER_TOUS.getMessage());
            System.out.println(MessagesMenu.OPTION_AFFICHER_BOURSIERS.getMessage());
            System.out.println(MessagesMenu.OPTION_AFFICHER_NON_BOURSIERS.getMessage());
            System.out.println(MessagesMenu.OPTION_RECHERCHER.getMessage());
            System.out.println(MessagesMenu.OPTION_SOMME_BOURSES.getMessage());
            System.out.println(MessagesMenu.OPTION_SOMME_AIDES.getMessage());
            System.out.println(MessagesMenu.OPTION_QUITTER.getMessage());
            System.out.print(MessagesMenu.INVITE_CHOIX.getMessage());
            choix = sc.nextInt();
        } while (choix < 0 || choix > 7);

        return choix;
    }
}
