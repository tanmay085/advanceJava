package dbUtils;



import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class DBUtils {
	
	private static SessionFactory sessionFactory;
	
	static {
		Configuration configuration=new Configuration();
		configuration.configure();
		sessionFactory=configuration.buildSessionFactory();
	}
	
	public static SessionFactory getFactory() {
		return sessionFactory;
	}

}
