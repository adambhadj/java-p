import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {
    private HashMap<Employe, Departement> affectations = new HashMap<>();

    // Affecter un employe a un departement sans double affectation
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            System.out.println("Cet employe est deja affecte !");
        } else {
            affectations.put(e, d);
        }
    }

    // Afficher les employes et leurs departements
    public void afficherEmployesEtDepartements() {
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
    }

    // Supprimer un employe (et son affectation)
    public void supprimerEmploye(Employe e) {
        affectations.remove(e);
    }

    // Supprimer uniquement le couple employe-departement si correspondant
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        affectations.remove(e, d);
    }

    // Afficher tous les employes (les cles)
    public void afficherEmployes() {
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // Afficher les departements (les valeurs)
    public void afficherDepartements() {
        for (Departement d : affectations.values()) {
            System.out.println(d);
        }
    }

    // Rechercher un employe dans les cles
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // Rechercher un departement dans les valeurs
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // Trier les employes selon leur identifiant
    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> mapTriee = new TreeMap<>();
        mapTriee.putAll(affectations);
        return mapTriee;
    }
}
