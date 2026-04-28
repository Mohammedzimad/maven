package com.example;

import org.junit.Test;
/**
 * Unit test for simple App.
 */
public class AppTest 
{
    public void testApp()
    {
        App app=new App();
        int result=app.add(2,3);
        System.out.println("2+3:"+result);
        System.out.println( "Application Executed Succesully" );
    }
}
