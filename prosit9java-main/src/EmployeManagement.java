public class EmployeManagement {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Création des employés
        Employe emp1 = new Employe(1, "Ben Ali", "Mohamed", "Informatique", 3);
        Employe emp2 = new Employe(2, "Trabelsi", "Sami", "Finance", 4);
        Employe emp3 = new Employe(3, "Ben Ali", "Aymen", "RH", 2);
        Employe emp4 = new Employe(4, "Zouari", "Rania", "Informatique", 5);
        Employe emp5 = new Employe(5, "Fersi", "Nour", "RH", 1);

        societe.ajouterEmploye(emp1);
        societe.ajouterEmploye(emp2);
        societe.ajouterEmploye(emp3);
        societe.ajouterEmploye(emp4);
        societe.ajouterEmploye(emp5);

        System.out.println("📋 Liste des employés :");
        societe.displayEmploye();

        System.out.println("\n🔎 Recherche par nom : 'Ben Ali'");
        System.out.println(societe.rechercherEmploye("Ben Ali") ? "Employé trouvé" : "Employé non trouvé");

        System.out.println("\n🔎 Recherche par objet : emp3");
        System.out.println(societe.rechercherEmploye(emp3) ? "Employé trouvé" : "Employé non trouvé");

        System.out.println("\n🔀 Tri par ID :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n🔀 Tri par Département + Grade :");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n❌ Suppression de emp2...");
        societe.supprimerEmploye(emp2);
        societe.displayEmploye();
    }
}