
package observernoticias;
import java.util.*;
public class Noticias {
 private List<Observer> observers=new ArrayList<>();
 public void addObserver(Observer o){observers.add(o);} 
 public void removeObserver(Observer o){observers.remove(o);} 
 public void notifyObservers(String noticia){for(Observer o:observers){o.update(noticia);}}
 public void publicarNoticia(String noticia){notifyObservers(noticia);} }
