//package virtualthread;
//
//import java.util.Scanner;
//import java.util.concurrent.*;
//
//public class CreateVirtualThread {
//
//    public static void main(String[] args) throws InterruptedException, ExecutionException {
//        two();
//    }
//
//    public static void one() throws InterruptedException {
//        Thread vThread = Thread.ofVirtual().name("one-virtual").start(() -> {
//            System.out.println("The thread id is " + Thread.currentThread().threadId());
//            System.out.println("The thread name is " + Thread.currentThread().getName());
//        });
//        vThread.join();
//        System.out.println("judge is virtual:" + vThread.isVirtual());
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println(scanner.next().equals("foo"));
//    }
//
//    public static void two() throws ExecutionException, InterruptedException {
//        try (
//                ExecutorService es = Executors.newVirtualThreadPerTaskExecutor();
//        ) {
//            Future<String> f = es.submit(() -> {
//                System.out.println("Running Thread");
//                Thread.sleep(2000);
//                return "finish";
//            });
//            System.out.println(f.get());
//        }
//    }
//}
