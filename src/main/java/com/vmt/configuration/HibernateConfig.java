package com.vmt.configuration;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
public class HibernateConfig {

	public static void getConfiguration() {
		
		Configuration cfg=new Configuration();
		cfg.configure();//hibernate.cfg.xml file read
		
		SessionFactory sf=cfg.buildSessionFactory();
		
		return sf;
	}
}
