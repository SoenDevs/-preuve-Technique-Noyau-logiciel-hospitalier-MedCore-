import Classes.*;

public class Main {

    public static void main(String[] args) {
        DirectionClinique d1 = DirectionClinique.getInstance();
        DirectionClinique d2 = DirectionClinique.getInstance();
        System.out.println("Les deux instances de direction cliniques sont identique ? : "+d1.equals(d2));

        Medecin Nico = new Medecin("FreeNico", "Nicolas", 165, "Formateur d'excellence", 65, 0);
        Infirmier JeanClaude = new Infirmier("canibal", "Jean Claude", 12, 2, 0, 0);

        d1.recruter(Nico);
        d1.recruter(JeanClaude);

        // Ajouter a service hospitalier

        System.out.println(PersonnelMedical.getEffectifTotal());

        Nico.enregistrerGarde(230);
        JeanClaude.enregistrerGarde(40);

        System.out.println(Nico.emettreOrdonnance("NicoMalade", "CABAZITAXEL ACCORD 20 mg/mL, solution à diluer pour solution pour perfusion, W149, solution buvable en gouttes, JANUMET 50 mg/1000 mg, comprimé pelliculé"));

        System.out.println(d1.auditerCertifications());

        System.out.println(d1.calculerMasseSalariale());
        System.out.println(d1.calculerMasseSalariale(40));
    }
}