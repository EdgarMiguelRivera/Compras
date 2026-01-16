import java.util.Scanner;
public class Aaa{
    public static void main(String[] args){
        Scanner sca = new Scanner(System.in);
        Float producto1,producto2,producto3,producto4,producto5,total,total_desc;

        System.out.println("Ingresele precio del Primer producto ");
        producto1= sca.nextFloat();
        System.out.println("Ingresele precio del Segundo producto ");
        producto2= sca.nextFloat();
        System.out.println("Ingresele precio del Tercer producto ");
        producto3= sca.nextFloat();
        System.out.println("Ingresele precio del Cuarto producto ");
        producto4= sca.nextFloat();
        System.out.println("Ingresele precio del Quinto  producto ");
        producto5= sca.nextFloat();
        total=producto1+producto2+producto3+producto4+producto5;
        System.out.println("El toal de su compra es: "+total);
        total_desc=total*90;  
        System.out.println("El total de su compra con un descuneto del 10% es: "+total_desc);
        


        

    }
}
