package Message;


public enum MessagesMenu {
    TITRE("===== MENU ====="),
    OPTION_AJOUTER("1. Ajouter étudiant"),
    OPTION_AFFICHER_TOUS("2. Afficher tous"),
    OPTION_AFFICHER_BOURSIERS("3. Afficher boursiers"),
    OPTION_AFFICHER_NON_BOURSIERS("4. Afficher non boursiers"),
    OPTION_RECHERCHER("5. Rechercher par matricule"),
    OPTION_SOMME_BOURSES("6. Somme des bourses"),
    OPTION_SOMME_AIDES("7. Somme des aides"),
    OPTION_QUITTER("0. Quitter"),
    INVITE_CHOIX("Choix : ");

    private final String message;

    MessagesMenu(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}
