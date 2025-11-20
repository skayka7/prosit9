import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {
    ArrayList<Employe> list = new ArrayList<>();
    public void ajouterEmploye(Employe employe) {
        if(!rechercherEmploye(employe.getNom())) {
            list.add(employe);
        }
    }
    public boolean rechercherEmploye(String nom) {
        for (Employe employe : list) {
            if (employe != null && employe.getNom().equals(nom)) {
                return true;
            }
        }
        return false;
    }
    public boolean rechercherEmploye(Employe employe) {
        for (Employe e : list) {
            if (e != null && e.equals(employe)) {
                return true;
            }
        }
        return false;
    }
    public void supprimerEmploye(Employe employe){
        if(rechercherEmploye(employe.getNom())) {
            list.remove(employe);
        }else {
            System.out.println("L'employe n'existe pas");
        }

    }

    public void displayEmploye(){
        for (Employe employe : list) {
            System.out.println(employe.toString());
        }
    }
    public void trierEmployeParId(){
        Collections.sort(list);
    }
    public void trierEmployeParNomDépartementEtGrade(){
        list.sort(Comparator.comparing(Employe::getNom).thenComparing(Employe::getDepartement).thenComparingInt(Employe::getGrade));
    }
}