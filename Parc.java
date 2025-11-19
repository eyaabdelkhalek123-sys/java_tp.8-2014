class Personne {
    private int age;
    private int taille;
    private String nom;

    public Personne (int age , int taille , String nom)
    {
        this.age=age;
        this.taille=taille;
        this.nom=nom;
    }

    public int getAge() { return age; }
}

interface ConditionAcces {
    public boolean accesPossible(Personne p);
}

class ConditionAge implements ConditionAcces {
    private int agemin;

    public ConditionAge (int age) { agemin=age; }

    @Override
    public boolean accesPossible(Personne p) { return p.getAge()>=agemin; }
}

class Attraction {
    private String nom;
    private float cout;
    private ConditionAge condage;
    private int nbp=0;
    private float recette=0;

    public Attraction (String n , float c , ConditionAge cond)
    {
        nom=n;
        cout=c;
        condage=cond;
    }

    public float getRecette() { return recette; }

    public void utilise(Personne p)
    {
        if (condage.accesPossible(p))
        {
            recette+=cout;
            nbp++;
        }
        else 
            System.out.println("nope - recette");
    }

    public void affiche() { System.out.println(nom+": "+cout+" Dt"); }
}

class ParcAttraction {
    private String nom;
    private int taille;
    private Attraction[] attract ;
    private int nbatt;
    
    public ParcAttraction (String nom , int taille)
    {
        this.nom=nom;
        this.taille=taille;
        attract = new Attraction[taille];
        nbatt=0;
    }

    public void ajouteAttraction (Attraction a) 
    {
        if (nbatt<taille) {
            attract[nbatt++]=a;
        }
        else{
            System.out.println("nope - ajout"); }
    }

    public float getRecette()
    {
        float total=0;
        for(int i=0 ; i<nbatt ; i++)
            total+=attract[i].getRecette();
        return total;
    }

    public void affiche()
    {
        System.out.println(nom+":");
        for (int i=0 ; i<nbatt ; i++)
            attract[i].affiche();
    }
}

public class Parc
{
    public static void main (String [] args )
    {
        ParcAttraction dl=new ParcAttraction("Disney Land", 10);

        ConditionAge c=new ConditionAge(18);

        Attraction rc=new Attraction("RC RACER",10,c);
        Attraction cc=new Attraction("Crush's Coaster",20,c);
        Attraction o=new Attraction("Orbitron",30,c);

        Personne yass=new Personne(1, 5, "yass");
        Personne yomna=new Personne(569, 2, "yomna");
        Personne nadia=new Personne(16, 200, "nabela");
        Personne rimeh=new Personne(110, 64, "riri");

        rc.utilise(yass);
        cc.utilise(yomna);
        o.utilise(nadia);
        o.utilise(rimeh);

        System.out.println("------------------------------------");

        dl.ajouteAttraction(rc);
        dl.ajouteAttraction(cc);
        dl.ajouteAttraction(o);

        dl.affiche();

        System.out.println("------------------------------------");

        System.out.println("la recette totale: "+dl.getRecette());

    }
} 
