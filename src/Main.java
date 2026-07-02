import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {

        StudentService service = new StudentService();
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // API routes
        server.createContext("/api", new ApiHandler(service));

        // Serve HTML file
        server.createContext("/", exchange -> {
            String projectDir = System.getProperty("user.dir");
            File htmlFile = new File(projectDir + "/../web/index.html");
            
            if (!htmlFile.exists()) {
                String err = "index.html not found";
                exchange.sendResponseHeaders(404, err.length());
                exchange.getResponseBody().write(err.getBytes());
                exchange.getResponseBody().close();
                return;
            }

            byte[] bytes = Files.readAllBytes(htmlFile.toPath());
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        server.start();
        System.out.println("Server started!");
        System.out.println("Open browser: http://localhost:8080");
    }
}