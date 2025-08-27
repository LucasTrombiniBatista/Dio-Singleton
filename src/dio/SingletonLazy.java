package dio;

/**
 * 
 * Singleton Lazy"Preguiçoso"
 * @author Lucas TBS
 * 
 * 
 */


public class SingletonLazy {

    private static SingletonLazy instancia;

    private SingletonLazy() {
        super();
    }

    public static SingletonLazy getInstancia() {
        if (instancia == null) {
            instancia = new SingletonLazy();
        }
        return instancia;
    }

}
