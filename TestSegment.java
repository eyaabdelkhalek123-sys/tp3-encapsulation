import java.util.Scanner;

class Point 
{
    private String nom;
    private int abs;
    private int ord;

    public Point()
    {
        abs=0;
        ord=0;
        nom="O";
    }

    public Point( String nom , int abs , int ord)
    {
        this.abs=abs;
        this.ord=ord;
        this.nom=nom;
    }

    public int getabs()
    {
        return abs;
    }

    public int getord()
    {
        return ord;
    }

    public void setabs(int abs)
    {
        this.abs=abs;
    }

    public void setord(int ord)
    {
        this.ord=ord;
    }

    public String affiche()
    {
        return (nom+"("+abs+","+ord+")");
    }

    public double distance(Point p)
    {
        return Math.sqrt(Math.pow(abs-p.abs,2)+Math.pow(ord-p.ord,2));
    }
}

class Segment
{
    Point extr1;
    Point extr2;

    public Segment()
    {
        extr1=new Point();
        extr2=new Point("I",5,5);
    }

    public Segment(Point extr1 , Point extr2)
    {
        this.extr1=extr1;
        this.extr2=extr2;
    }

    @Override
    public String toString()
    {
        return ("[ "+extr1.affiche()+" , "+extr2.affiche()+" ]");  
    }

    public double longueur()
    {
        return extr1.distance(extr2);
    } 

    public boolean appartient(Point p)
    {
        return (longueur() == (p.distance(extr1)+p.distance(extr2)));
    }

    public void translaterSeg(int a , int b)
    {
        extr1.setabs(extr1.getabs()+a);
        extr1.setord(extr1.getord()+b);
        extr2.setabs(extr2.getabs()+a);
        extr2.setord(extr2.getord()+b);
    }
}

public class TestSegment 
{
    public static void main (String [] args)
    {
        Segment s1=new Segment();
        Point p1=new Point("A",10,3);
        Point p2=new Point("B",12,0);
        Segment s2=new Segment(p1,p2);

        System.out.println("le segment s1: "+s1);
        System.out.println("la longueur de s1: "+s1.longueur());

        System.out.println("-----------------------------------------");

        System.out.println("le segment s2: "+s2);
        System.out.println("la longueur de s1: "+s2.longueur());

        System.out.println("-----------------------------------------");

        Scanner n = new Scanner(System.in);

        System.out.println("segment que vous voullez :");
        System.out.println("1 pour s1 et 2 pour s2");
        int s=n.nextInt();
        Segment delta = null;
        if (s == 1)
            delta=s1;
        else if (s == 2)
            delta=s2;
        else 
            System.out.println("false");


        System.out.println("verifier l'appartenance d'une point au 2 segments");
        System.out.println("saisir l'abscisse x = ");
        int abscisse=n.nextInt();
        System.out.println("saisir l'ordonnee y = ");
        int ordonnee=n.nextInt();
        System.out.println("saisir le nom du point ");
        String name=n.next();

        Point test=new Point(name,abscisse,ordonnee);

        if (delta.appartient(test))
            System.out.println("le point appartient au segment");
        else 
        {
            System.out.println("le point n'appartient pas au segment");
            System.out.println("le segment sera deplace pour inclure le point");

            delta.translaterSeg((test.getabs()-delta.extr1.getabs()),(test.getord()-delta.extr1.getord()));        
            System.out.println("le point appartient au segment maintenant "+delta.appartient(test));
        }
        System.out.println("le segment : "+delta);
    }
}