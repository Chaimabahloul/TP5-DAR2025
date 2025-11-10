package corbaClient;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;
import corbaBanque.*; 
public class BanqueClient {
    public static void main(String[] args) {
        try {
            // a.  Récupération des propriétés JNDI
            Properties props = new Properties();
            props.put("java.naming.factory.initial", "com.sun.jndi.cosnaming.CNCtxFactory");
            props.put("java.naming.provider.url", "iiop://localhost:900"); // port du tnameserv

            Context ctx = new InitialContext(props);

            // b.  Récupération de la référence de l'objet distant
            Object ref = ctx.lookup("BanqueService"); // même nom utilisé dans le serveur

            // c.  Conversion (narrow) vers IBanqueRemote pour créer le Stub
            IBanqueRemote banque = IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) ref);

            // d.  Appels distants des méthodes du service
            System.out.println("=== Test des méthodes distantes ===");

            // Création de compte
            Compte c1 = new Compte(1, 1000);
            banque.creerCompte(c1);
            System.out.println("Compte créé : code = " + c1.code + ", solde = " + c1.solde);

            // Dépôt
            banque.verser(500, 1);
            System.out.println("Dépôt de 500 sur le compte 1");

            // Retrait
            banque.retirer(200, 1);
            System.out.println("Retrait de 200 du compte 1");

            // Consultation
            Compte c = banque.getCompte(1);
            System.out.println("Compte récupéré : code = " + c.code + ", solde = " + c.solde);

            // Conversion
            double montantEuro = banque.conversion(1000);
            System.out.println("Conversion de 1000 Dinar = " + montantEuro + " Euros");

            System.out.println("=== Fin du test ===");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
