package Message;


public enum MessagesAffichage {
    LISTE_VIDE("Aucun étudiant."),
    INVITE_MATRICULE("Entrer le matricule : "),
    TROUVE(""),
    NON_TROUVE("Aucun étudiant trouvé."),
    SOMME_BOURSES("Somme des bourses : "),
    SOMME_AIDES("Somme des aides : ");

    private final String message;

    MessagesAffichage(String message) {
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
