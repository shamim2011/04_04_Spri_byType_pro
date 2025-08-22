package Com.spring_04_Projects._04_Spri_byType_pro;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("ByType.setter.xml");
    	
    	Engine engobj1=(Engine)ctx.getBean("eng1");      // For byType need
    	System.out.println( engobj1 );
        
    	
//    	Engine engobj1=(Engine)ctx.getBean("eng");     // For byName need
//        System.out.println( engobj1 );
        
        Car carobj=(Car)ctx.getBean("cr");
        System.out.println( carobj);
    }
}
