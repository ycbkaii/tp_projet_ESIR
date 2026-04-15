package tpEsir;
import jakarta. persistence .*;
import java.util.List;
public class ESIRifyPersistence {
    // L"EntityManagerFactory est creeee une seule fois pour toute 1’application.
    // Elle est thread-safe et peut etre partagee entre tous les threads
    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("esirify");

    public static EntityManagerFactory getEMF() {
        return EMF;
    }

    // Appeler cette methode a la fermeture de 1’application
    public static void close() {
        EMF.close();
    }
}