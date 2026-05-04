package factory;

import dao.DaoImpl;
import dao.StdDao;

public class DaoFactory {

	private static  StdDao dao=null;
	static {
		dao= new DaoImpl();
	}
	public static StdDao getdao(){
		return dao;
	}
	
}