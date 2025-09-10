package pattern.creation.singleton;

public class EagerSingleton {
    /*
    * 饥饿创建
    * */
    private static EagerSingleton instance = new EagerSingleton();

    public static EagerSingleton getInstance() {
        return instance;
    }

    private EagerSingleton() {
    }
}
