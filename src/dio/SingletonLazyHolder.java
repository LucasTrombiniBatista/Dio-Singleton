package dio;


/**
 * 
 * Singleton "Lazy Holder"
 * @author Lucas TBS
 * 
 * 
 */

 public class SingletonLazyHolder {

    private static class InstanceHolder {
        public static SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstancia() {
        return InstanceHolder.instancia;
    }

}
