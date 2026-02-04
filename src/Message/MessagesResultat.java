package Message;


public enum MessagesResultat {
    AJOUT_SUCCES("Étudiant ajouté avec succès !"),
    FIN_PROGRAMME("Fin du programme "),
    LABEL_MATRICULE("Matricule : ");

    private final String message;

    MessagesResultat(String message) {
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
