import java.util.Scanner;
public class Aaa{
    public static void main(String[] args){
        Scanner sca = new Scanner(System.in);
        double producto1,producto2,producto3,producto4,producto5,total,totalfin;
        final double DESC = .90;

        System.out.println("Ingresele precio del Primer producto ");
        producto1= sca.nextDouble();
        System.out.println("Ingresele precio del Segundo producto ");
        producto2= sca.nextDouble();
        System.out.println("Ingresele precio del Tercer producto ");
        producto3= sca.nextDouble();
        System.out.println("Ingresele precio del Cuarto producto ");
        producto4= sca.nextDouble();
        System.out.println("Ingresele precio del Quinto  producto ");
        producto5= sca.nextDouble();
        total=producto1+producto2+producto3+producto4+producto5;
        System.out.println("El toal de su compra es: "+total);
        totalfin= total * DESC;
        System.out.println("El total de su compra con un descuneto del 10% es: "+totalfin);
        


        

    }
}
