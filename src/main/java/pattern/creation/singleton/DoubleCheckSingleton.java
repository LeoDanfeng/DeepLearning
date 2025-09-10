package pattern.creation.singleton;

public class DoubleCheckSingleton {

    /*
     * 延迟创建（双重检查模式）
     * */
    private static volatile DoubleCheckSingleton instance;

    public static DoubleCheckSingleton getInstance() {
        DoubleCheckSingleton ins = instance;
        if (ins == null) {
            synchronized (DoubleCheckSingleton.class) {
                ins = instance;
                if (ins == null) {
                    ins = instance = new DoubleCheckSingleton();
                }
            }
        }
        return ins;
    }

    private DoubleCheckSingleton() {
    }
}
