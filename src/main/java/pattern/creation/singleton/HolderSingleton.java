package pattern.creation.singleton;

public class HolderSingleton {

    /*
    * 延迟创建（holder模式）
    * */
    public static HolderSingleton getInstance() {
        return SecondHolder.INSTANCE;
    }

    private HolderSingleton() {
    }

    private static class SecondHolder {
        private static final HolderSingleton INSTANCE = new HolderSingleton();
        private SecondHolder() {
        }
    }
}
