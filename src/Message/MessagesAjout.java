package Message;


public enum MessagesAjout {
    TITRE("\n=== Ajout d'un étudiant ==="),
    INVITE_NOM("Nom : "),
    INVITE_AGE("Age: "),
    INVITE_TELEPHONE("Téléphone : "),
    INVITE_BOURSIER("Est vous Boursier  : "),
    INVITE_MONTANT_BOURSE("Montant bourse : "),
    INVITE_MONTANT_AIDE("Montant aide : ");

    private final String message;

    MessagesAjout(String message) {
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
