
package observernoticias;
public class Main {
 public static void main(String[] args){
 Noticias noticias=new Noticias();
 noticias.addObserver(new WebObserver());
 noticias.addObserver(new TVObserver());
 noticias.addObserver(new AppObserver());
 Reportero r1=new Reportero("Reportero 1",noticias);
 Reportero r2=new Reportero("Reportero 2",noticias);
 Reportero r3=new Reportero("Reportero 3",noticias);
 Reportero r4=new Reportero("Reportero 4",noticias);
 r1.enviarNoticia("La bolsa ha caido");
 System.out.println();
 r3.enviarNoticia("El Real Madrid de nuevo gana la Champions");
 }
}
