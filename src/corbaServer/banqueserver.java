package corbaServer;
import corbaBanque.*;
import service.BanqueImpl;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;
import java.util.Properties;

public class banqueserver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  try {
	            Properties props = new Properties();
	            props.put("org.omg.CORBA.ORBInitialPort", "900");
	            props.put("org.omg.CORBA.ORBInitialHost", "localhost");
	            ORB orb = ORB.init(args, props);

	            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
	            rootpoa.the_POAManager().activate();

	            BanqueImpl banqueImpl = new BanqueImpl();
	            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
	            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

	            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
	            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

	            String name = "BanqueService";
	            NameComponent path[] = ncRef.to_name(name);
	            ncRef.rebind(path, href);

	            System.out.println(" Serveur CORBA prêt...");
	            orb.run();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	}

}
