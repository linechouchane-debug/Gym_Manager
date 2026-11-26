package gym.metier;

public class Abonnement {
    private int idAbo;
    private String type; // ex: Mensuel, Annuel
    private String dateDebut;
    private String dateFin;
    private int idAdherent; // L'ID du client qui a payé cet abonnement

    public Abonnement() {}

    public Abonnement(String type, String dateDebut, String dateFin, int idAdherent) {
        this.type = type;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.idAdherent = idAdherent;
    }

    // --- Getters et Setters ---
    public int getIdAbo() { return idAbo; }
    public void setIdAbo(int idAbo) { this.idAbo = idAbo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDateDebut() { return dateDebut; }
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }

    public String getDateFin() { return dateFin; }
    public void setDateFin(String dateFin) { this.dateFin = dateFin; }

    public int getIdAdherent() { return idAdherent; }
    public void setIdAdherent(int idAdherent) { this.idAdherent = idAdherent; }
}