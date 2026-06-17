package com.vmt.main;

import com.vmt.configuration.HibernateConfig;

public class EmployeeMain {

	public static void main(String args []) {
		
		HibernateConfig.getConfiguration();
		
		System.out.println("Table Created....");
	}
}
