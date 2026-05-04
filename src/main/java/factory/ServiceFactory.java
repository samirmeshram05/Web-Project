package factory;

import services.ServiceImpl;
import services.StdService;

public class ServiceFactory {
	
	private static StdService service = null; // ref var
	
	static {
		service =  new ServiceImpl();
	}
	
	public static StdService getService() {
		return service;
	}

}
