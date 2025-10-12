import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleWebServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(55001), 0);
        server.createContext("/", new MyHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:55001");
    }

    static class MyHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>My Project</title>
                    <style>
                        body { font-family: Arial; text-align: center; margin: 50px; }
                        .container { max-width: 600px; margin: 0 auto; }
                        button { padding: 10px 20px; margin: 10px; font-size: 16px; }
                        #output { margin: 20px; padding: 20px; border: 1px solid #ccc; }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <h1>My Project</h1>
                        <p>Welcome to my interactive web application!</p>
                        <button onclick="showMessage()">Click Me!</button>
                        <button onclick="changeColor()">Change Color</button>
                        <div id="output">Click a button to see the magic!</div>
                    </div>
                    <script>
                        function showMessage() {
                            document.getElementById('output').innerHTML = 'Hello! You clicked the button at ' + new Date().toLocaleTimeString();
                        }
                        function changeColor() {
                            const colors = ['#ff6b6b', '#4ecdc4', '#45b7d1', '#96ceb4', '#feca57'];
                            const randomColor = colors[Math.floor(Math.random() * colors.length)];
                            document.body.style.backgroundColor = randomColor;
                            document.getElementById('output').innerHTML = 'Background changed to ' + randomColor;
                        }
                    </script>
                </body>
                </html>
                """;
            
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}