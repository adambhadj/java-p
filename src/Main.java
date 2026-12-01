public class Main {
    public static void main(String[] args) {
        AffectationHashMap gestion = new AffectationHashMap();

        Employe e1 = new Employe(3, "Ali", "Ben Ali", "IT", "Junior");
        Employe e2 = new Employe(1, "Sara", "Trabelsi", "RH", "Senior");
        Employe e3 = new Employe(2, "Youssef", "Gharbi", "Finance", "Junior");

        Departement d1 = new Departement(10, "Informatique");
        Departement d2 = new Departement(20, "Ressources Humaines");
        Departement d3 = new Departement(30, "Finance");

        // Affectations
        gestion.ajouterEmployeDepartement(e1, d1);
        gestion.ajouterEmployeDepartement(e2, d2);
        gestion.ajouterEmployeDepartement(e3, d3);

        // Test: essayer d'affecter e1 a un autre departement
        gestion.ajouterEmployeDepartement(e1, d2);

        System.out.println("\n--- Employes et departements ---");
        gestion.afficherEmployesEtDepartements();

        System.out.println("\nRecherche employe e2: " + gestion.rechercherEmploye(e2));
        System.out.println("Recherche departement d1: " + gestion.rechercherDepartement(d1));

        System.out.println("\n--- Employes ---");
        gestion.afficherEmployes();

        System.out.println("\n--- Departements ---");
        gestion.afficherDepartements();

        System.out.println("\n--- Map triee par ID employe ---");
        gestion.trierMap().forEach((employe, departement) ->
                System.out.println(employe.getId() + " : " + employe + " --> " + departement)
        );

        // Test des suppressions
        gestion.supprimerEmployeEtDepartement(e3, d3);
        gestion.supprimerEmploye(e2);

        System.out.println("\n--- Apres suppressions ---");
        gestion.afficherEmployesEtDepartements();
    }
}
