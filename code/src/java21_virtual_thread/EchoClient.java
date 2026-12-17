//package virtualthread;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.io.PrintWriter;
//import java.net.Socket;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class EchoClient {
//    public static void main(String[] args) {
//        // read settings about server hostName and port, prompt error
//        if (args.length != 2) {
//            System.err.println("Usage: java EchoClient <hostName> <port>");
//        }
//        String hostName = args[0];
//        int port = Integer.parseInt(args[1]);
//
//        try (
//                Socket socket = new Socket(hostName, port);
//                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true); // must ensure auto flush!
//                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//
//                ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();
//                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))
//        ) {
//            executorService.submit(() -> {
//                String stringLine;
//                while (true) {
//                    // thread read from command line and print to socket outputStream
//                    try {
//                        stringLine = stdIn.readLine();
//                        if (stringLine == null) {
//                            break;
//                        }
//                        writer.println(stringLine);
//                        System.out.println("Got echo: " + reader.readLine());
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            });
//        } catch (IOException e) {
//            System.err.println("Exception caught when get IO connection to hostName " + hostName);
//        }
//    }
//}
