package ensak.tp;

import org.h2.tools.Server;
import java.sql.SQLException;

public class H2Console {
    public static void main(String[] args) throws SQLException {
        // Démarrer le serveur H2 en mode console web
        Server server = Server.createWebServer("-web", "-webAllowOthers", "-webPort", "8082").start();
        System.out.println("🌐 Console H2 démarrée: http://localhost:8082");
        System.out.println("📊 URL JDBC: jdbc:h2:~/test");
        System.out.println("👤 User: sa | Password: (vide)");
        System.out.println("Appuyez sur Entrée pour arrêter...");
        
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        server.stop();
    }
}