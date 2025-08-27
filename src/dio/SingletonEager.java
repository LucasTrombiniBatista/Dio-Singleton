package dio;

/**
 * 
 * Singleton Eager"Apressado"
 * @author Lucas TBS
 * 
 * 
 */


public class SingletonEager {

    private static SingletonEager instancia = new SingletonEager();

    private SingletonEager() {
        super();
    }

    public static SingletonEager instancia() {
        return instancia;
    }

}
