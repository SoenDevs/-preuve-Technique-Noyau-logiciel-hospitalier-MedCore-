package Classes;

public class Infirmier extends PersonnelMedical implements Certifiable {

	private int indiceGrade;
	private int heureNuit = 0;

	public Infirmier(
        String matricule,
        String nom,
        int heuresTravaillées,
        int indiceGrade,
        int heureNuit,
		int badge
	){
	    super(matricule, nom, heuresTravaillées, badge);
		this.indiceGrade = indiceGrade;
		this.heureNuit = heureNuit;
	}

	@Override
	public void enregistrerGarde(int heures) {
        super.enregistrerGarde(heures);
        heureNuit += 2*heures;
	}

	@Override
	public double calculerSalaireMensuel() {
        return getHeuresTravaillées() * 22 *indiceGrade + (heureNuit * 15);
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
        return true;
	}
}