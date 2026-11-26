package gym.metier;

public class Adherent {
    private int id;
    private String nom;
    private String prenom;
    private String telephone;

    // Constructeur vide
    public Adherent() {}

    // Constructeur avec paramètres (sans l'ID car SQLite le gère tout seul)
    public Adherent(String nom, String prenom, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    // --- Getters et Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
}