package entities;

public class Contact {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String numtel;
    private String address;

    public Contact(String nom, String prenom, String email, String numtel, String address) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.numtel = numtel;
        this.address = address;
    }

    public Contact(int id, String nom, String prenom, String email, String numtel, String address) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.numtel = numtel;
        this.address = address;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getNumtel() { return numtel; }
    public String getAddress() { return address; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setNumtel(String numtel) { this.numtel = numtel; }
    public void setAddress(String address) { this.address = address; }
}
