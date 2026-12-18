package com.cms.bootstrap;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppBootstrap implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        System.out.println("--------------------------------");
        System.out.println("Complaint Management System");
        System.out.println("Application Started Successfully");
        System.out.println("--------------------------------");

    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {

        System.out.println("Complaint Management System Stopped");

    }
}
