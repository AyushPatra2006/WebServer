import java.io.IOException;
import java.net.InetSocketAddress;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpContext;
import java.io.OutputStream;
import java.time.LocalDate;
public class HelloWebServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000),0);
        HttpContext context = server.createContext("/");
        context.setHandler(exchange -> {
	    System.out.println("Server Received HTTP Request");
	    String query = exchange.getRequestURI().getQuery();

            String course_value = "";
            String name_value = "";

            if (query != null) {
                String[] pairs = query.split("&");
                for (String pair : pairs) {
                    String[] parts = pair.split("=");
                    if (parts.length == 2) {
                        if (parts[0].equals("course")) {
                            course_value = parts[1];
                        } else if (parts[0].equals("name")) {
                            name_value = parts[1];
                        }
                    }
                }
            }

            name_value = name_value.replace("%20", " ");

            String response = "Hello " + name_value + "! <br/> I hope you are having a great " + LocalDate.now();

            exchange.getResponseHeaders().add("Content-type", "text/html");
            exchange.sendResponseHeaders(200, response.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
	    });

        server.start();
	System.out.println("Hello Web Server Running...");
    }
}

