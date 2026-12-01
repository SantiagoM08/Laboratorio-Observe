
package observernoticias;
public class Reportero {
 private String nombre; private Noticias noticias;
 public Reportero(String nombre, Noticias noticias){this.nombre=nombre;this.noticias=noticias;}
 public void enviarNoticia(String texto){System.out.println("Esperando noticia: "+nombre+" - "+texto); noticias.publicarNoticia(texto);} }
