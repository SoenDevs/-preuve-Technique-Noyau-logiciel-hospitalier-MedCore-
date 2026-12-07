package Classes;

import java.util.ArrayList;

public class DirectionClinique {

    private static DirectionClinique instance = null;
    private ArrayList<PersonnelMedical> personnelMedical;

    private DirectionClinique() {
        personnelMedical = new ArrayList<>();
    }

    public static DirectionClinique getInstance() {
        if (instance == null) {
            instance = new DirectionClinique();
        }
        return instance;
    }

    public void recruter(PersonnelMedical p){
        personnelMedical.add(p);
    }

    public double calculerMasseSalariale(){
        int total1 = 0;
        for (PersonnelMedical p : personnelMedical){
            total1 += p.calculerSalaireMensuel();
        }
        return total1;
    }

    public double calculerMasseSalariale(int tauxChargesPatronales){
        double total2 = 0;
        for (PersonnelMedical p : personnelMedical){
            total2 += (p.calculerSalaireMensuel() * (1.0 + tauxChargesPatronales/100.0));
        }
        return total2;
    }

    public String auditerCertifications(){
        for (PersonnelMedical p : personnelMedical){
            if (p instanceof Certifiable){
                if (((Certifiable)p).verifierConformite()){
                    return ((Certifiable)p).renouvelerCertification();
                }
            }
        }
        return null;
    }
}
