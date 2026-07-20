package com.mycompany.app;

/**
 * Hello world! Generated as part of the Maven Lab Sheet activity.
 */
public class App
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        String appName = System.getProperty("app.name");
        String appVersion = System.getProperty("app.version");
        System.out.println("App Name: " + appName);
        System.out.println("App Version: " + appVersion);
    }
}
