//package virtualthread;
//
//import java.io.*;
//import java.net.ServerSocket;
//import java.net.Socket;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
///**
// * PS C:\Users\Jiang\IdeaProjects\exercise_cjv1\code\src> & 'C:\Program Files\Java\jdk-19.0.1\bin\javac' .\virtualthread\EchoServer.java --enable-preview --release 19
// * 注: .\virtualthread\EchoServer.java 使用 Java SE 19 的预览功能。
// * 注: 有关详细信息，请使用 -Xlint:preview 重新编译。
// * <br/>
// * <br/>
// * PS C:\Users\Jiang\IdeaProjects\exercise_cjv1\code\src> & 'C:\Program Files\Java\jdk-19.0.1\bin\java' --enable-preview  virtualthread.EchoServer 9000
// * <br/>
// * <br/>
// * exercise_cjv1\code\src 是项目的 classpath，java 命令必须在这个路径下运行，否则 错误: 找不到或无法加载主类 virtualthread.EchoServer
// * <br/>
// * <br/>
// * 获取线程的dump调用栈信息
// * <p>
// * PS C:\Users\Jiang\IdeaProjects\exercise_cjv1> & 'C:\Program Files\Java\jdk-19.0.1\bin\jcmd.exe' 23768 Thread.dump_to_file -format=text -overwrite  vd.txt
// * </p>
// */
//public class EchoServer {
//    public static void main(String[] args) {
//        // read port and prompt
//        if (args.length != 1) {
//            System.err.println("Usage: java EchoServer <port>");
//        }
//        int port = Integer.parseInt(args[0]);
//        try (
//                ServerSocket socket = new ServerSocket(port);
//                Socket s = socket.accept();
//                // character reader with buffer 带缓冲的字符读流
//                BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));
//                // character writer 带缓冲的字符写流
//                PrintWriter writer = new PrintWriter(s.getOutputStream(), true); // must ensure auto flush!
//
//                ExecutorService es = Executors.newVirtualThreadPerTaskExecutor()
//        ) {
//            es.submit(() -> {
//                Thread.currentThread().setName("virtual-read");
//                // thread read from input and write to output
//                String inputLine;
//                while (true) {
//                    try {
//                        if ((inputLine = reader.readLine()) == null) break;
//                        System.out.println("Got request: " + inputLine);
//                        writer.println("Are you fine, " + inputLine);
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            });
//        } catch (IOException e) {
//            System.err.println("Exception caught when trying to listen on port " + port + " or serve for a connection");
//        }
//    }
//}
