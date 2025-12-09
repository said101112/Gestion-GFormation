package org.example.gestionformetudiant.Model;

public class Student {
    private String id;
    private String name;
    private float moyenne;
    private String formationId;

    public Student(String id, String name, float moyenne, String formationId) {
        this.id = id;
        this.name = name;
        this.setMoyenne(moyenne);
        this.formationId = formationId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public float getMoyenne() { return moyenne; }
    public String getFormationId() { return formationId; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setFormationId(String formationId) { this.formationId = formationId; }

    public void setMoyenne(float moyenne) throws IllegalArgumentException {
        if (moyenne < 0 || moyenne > 20) {
            throw new IllegalArgumentException("La moyenne doit être comprise entre 0 et 20.");
        }
        this.moyenne = moyenne;
    }
}