import java.util.Scanner;

public class MaDate 
{
    private int jours;
    private int mois;
    private int annee;

    public MaDate(int jour , int mois , int annee)
    {
        jours=jour;
        this.mois=mois;
        this.annee=annee;
    }

    public MaDate(int annee)
    {
        jours=17;
        mois=10;
        this.annee=annee;
    }

    @Override
    public String toString()
    {
        return (jours+"/"+mois+"/"+annee);
    }

    public int getj()
    {
        return jours;
    }

    public int getm()
    {
        return mois;
    }

    public int geta()
    {
        return annee;
    }

    public void setj(int j)
    {
        jours=j;
    }

    public void setm(int m)
    {
        mois=m;
    }

    public void seta(int a)
    {
        annee=a;
    }

    public void ajouterUnJour()
    {
        jours++;
        int x;
        switch (mois) 
        {
            case 1:case 3: case 5:case 7: case 8:case 10:case 12:
                x=31;break;
            case 4:case 6: case 9:case 11:
                x=30;break;
            case 2:
                if ((annee%4==0 && annee%100!=0) || (annee%400==0))
                    x=29;
                else
                    x=28;
            default:
                x=0;break;
        }

        if (jours>x)
        {
            jours=1;
            mois++;
            if (mois>12)
            {
                mois=1;
                annee++;
            }
        }
    }

    public void ajouterPluseursJours(int n)
    {
        for (int i=0; i < n; i++)
        {
            ajouterUnJour();
        }
    }

    public void ajouterUnMois()
    {
        if(mois==12)
        {
            mois=1;
            annee++;
        }
        else
        {
            mois++;
        }
    }

    public void ajouterUnAn()
    {
        annee++;
    }

    public static void main (String [] args)
    {
        MaDate d1 = new MaDate(5,3,2005);
        MaDate d2 = new MaDate(2025);

        System.out.println("les dates originales:");
        System.out.println("d1: "+d1);
        System.out.println("d2: "+d2);

        d1.setj(31);
        d2.setm(5);

        System.out.println("les dates apres setters:");
        System.out.println("d1: "+d1);
        System.out.println("d2: "+d2);

        Scanner s = new Scanner(System.in);

        System.out.println("-----------------------------------------------");
        System.out.println("date a modifier:");
        System.out.println("1 pour d1 et 2 pour d2");
        int date=s.nextInt();
        MaDate d = null;
        if (date == 1)
            d=d1;
        else if (date == 2)
            d=d2;
        else 
            System.out.println("Nope!!");

        System.out.println("-----------------------------------------------");
        System.out.println("veuillez donner un entier entre 1 et 4");
        System.out.println("1: ajouter un jour");
        System.out.println("2: ajouter plusieur jours");
        System.out.println("3: ajouter un mois");
        System.out.println("4: ajouter une annee");
        int choix = s.nextInt();

        switch (choix)
        {
            case 1: d.ajouterUnJour();break;
            case 2: 
                System.out.println("donne le nombre de jour");
                int n = s.nextInt();
                d.ajouterPluseursJours(n);break;
            case 3: d.ajouterUnMois();break;
            case 4: d.ajouterUnAn();break;
            default: System.out.println("veuillez donner un entier entre 1 et 4");break;
        }

        System.out.println("date apres channgement: "+d);


    }

}
