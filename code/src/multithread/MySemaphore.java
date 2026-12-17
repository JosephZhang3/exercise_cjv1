package multithread;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.LockSupport;

/**
 * Semaphore维护了一个许可集合，创建Semaphore的时候设置许可数，每个线程只有在获得了一个许可才可以继续往下执行逻辑
 * （申请一个许可，则Semaphore的许可池中减少一个许可；释放一个许可，则Semaphore的许可池中增加一个许可），没有获得许可的线程会进入阻塞状态。
 * 作用：控制处于run或者就绪状态的活跃线程数
 */
public class MySemaphore {

    public static void main(String[] args) {
        // 创建一个Semaphore 有5条许可
        final Semaphore semaphore = new Semaphore(5);
        for (int i = 1; i <= 10; i++) {
            final int finalI = i;
            new Thread(() -> {
                try {
                    //申请一个许可  许可池-1   若许可池为0则申请许可失败，阻塞线程
                    semaphore.acquire();
                    System.out.println(finalI);
                    //模仿耗时操作
                    LockSupport.parkNanos(1_000_000_000L);
                    //释放一个许可  许可池+1
                    semaphore.release();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
