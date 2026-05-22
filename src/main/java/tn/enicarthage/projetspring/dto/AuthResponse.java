package tn.enicarthage.projetspring.dto;

public class AuthResponse {
    private String token;
    private String role;
    private String nom;
    private Long id;
    private String email;

    public AuthResponse(String token, String role, String nom, Long id, String email) {
        this.token = token;
        this.role = role;
        this.nom = nom;
        this.id = id;
        this.email = email; // ✅ ajouter
    }

    public String getToken() { return token; }
    public String getRole() { return role; }
    public String getNom() { return nom; }
    public Long getId() { return id; }
    public String getEmail() { return email; }
}