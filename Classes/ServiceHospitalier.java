package Classes;

import java.util.ArrayList;

// Agrégation (cycle de vie indépendant) : Créez une classe ServiceHospitalier (propriétés :
// nomService , liste de PersonnelMedical ). 
// Les membres du personnel sont créés à l'extérieur puis affectés au service via une méthode 
// affecterPersonnel(PersonnelMedical p) . 
// Si le service ferme et est détruit, les soignants continuent d'exister.

public class ServiceHospitalier {

	private String nomService;
	private ArrayList<PersonnelMedical> personnelMedical;

	public ServiceHospitalier(String nomService){
    	personnelMedical = new ArrayList<>();
        this.nomService = nomService;
	}

	public void affecterPersonnel(PersonnelMedical p){
	    personnelMedical.add(p);
	}
}