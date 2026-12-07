package Classes;

public abstract class PersonnelMedical{
    private String matricule;
    private String nom;
    private int heuresTravaillées;

    private BadgeAcces badge;
    
    private static int effectifTotal = 0;

    public PersonnelMedical(
        String matricule,
        String nom,
        int heuresTravaillées,
        int badge
    ){
        this.matricule = matricule;
        this.nom = nom;
        this.heuresTravaillées = heuresTravaillées;
        this.badge = new BadgeAcces("AAAAAAAAA", 1);
        effectifTotal++;
    }
    
    public PersonnelMedical(
        String matricule,
        String nom
    ){
        this.matricule = matricule;
        this.nom = nom;
        this.heuresTravaillées = 0;
        effectifTotal++;
    }

    public void enregistrerGarde(int heures){
        if (heures < 0){
            throw new IllegalArgumentException("L'heure ne peut être égale ou infèrieur à 0.");
        }
        this.heuresTravaillées += heures;
    }

    public abstract double calculerSalaireMensuel();

    public static int getEffectifTotal() {
        return effectifTotal;
    }

    public int getHeuresTravaillées() {
        return heuresTravaillées;
    }
}