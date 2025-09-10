package jvm;

public class HappenBefore {
    private int x = 0;
    private int y = 0;
    private volatile int z = 0;

    // 规则1: 程序顺序规则
    public void programOrder() {
        x = 1;  // 1
        y = 2;  // 2
        // 1 happens-before 2
    }

    // 规则2: 监视器锁规则
    public synchronized void lockRule1() {
        x = 3;  // 1
    }

    public synchronized void lockRule2() {
        int a = x;  // 2
        // 1 happens-before 2
    }

    // 规则3: volatile变量规则
    public void volatileRule() {
        z = 1;  // 1
    }

    public void volatileRule2() {
        int a = z;  // 2
        // 1 happens-before 2
    }

    // 规则4: 传递性
    public void transitivity() {
        x = 1;     // 1
        y = 2;     // 2
        z = x;     // 3
        // 1 happens-before 2, 2 happens-before 3, 所以 1 happens-before 3
    }

    // 规则5: start规则
    public void startRule() {
        x = 1;  // 1
        Thread t = new Thread(() -> {
            int a = x;  // 2
            // 1 happens-before 2
        });
        t.start();
    }

    // 规则6: join规则
    public void joinRule() throws InterruptedException {
        Thread t = new Thread(() -> {
            x = 1;  // 1
        });
        t.start();  // 2
        t.join();   // 3
        int a = x;  // 4
        // 1 happens-before 2, 2 happens-before 3, 3 happens-before 4
    }

    // 规则7: 中断规则
    public void interruptRule() {
        Thread t = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                // do something
            }
            x = 1;  // 2
        });
        t.start();
        t.interrupt();  // 1
        // 1 happens-before 2
    }

    // 规则8: finalizer规则
    public class ExampleObject {
        private int value;

        public ExampleObject() {
            value = 1;  // 1
        }

        @Override
        protected void finalize() throws Throwable {
            int a = value;  // 2
            // 1 happens-before 2
            super.finalize();
        }
    }

    public static void main(String[] args) {

    }
}
