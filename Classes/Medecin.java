package Classes;

public class Medecin extends PersonnelMedical implements Prescripteur, Certifiable{

	private String specialite;
	private int tauxHoraire;

	public Medecin(
        String matricule,
        String nom,
        int heuresTravaillées,
        String specialite,
        int tauxHoraire, 
		int badge
	){
	    super(matricule, nom, heuresTravaillées, badge);
		this.specialite = specialite;
		this.tauxHoraire = tauxHoraire;
	}

	@Override
	public double calculerSalaireMensuel() {
    	if (getHeuresTravaillées() > 160) {
    		return getHeuresTravaillées() * tauxHoraire + 500;
    	}
        return getHeuresTravaillées() * tauxHoraire;
	}

	@Override
	public String renouvelerCertification() {
        if (verifierConformite()) {
             return "habilitation mise a jour !";
        	}
        return "Vous n'êtes pas conforme.";
	}

	@Override
	public boolean verifierConformite() {
		if (getHeuresTravaillées() <= 220){
    		return true;
		}
		return false;
	}

	@Override
	public String emettreOrdonnance(String nomPatient, String medicament) {
        return "Patient: "+nomPatient+" a besoin des médicaments: "+medicament;
	}
}