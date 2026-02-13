package MavenTestNGXmlGroupsPriority;

import org.testng.annotations.Test;

public class Class1 {
	@Test  //This is called testNG annotation and will declare without main method
	public void Class1A()  //Test1
	{
		System.out.println("This is class1A");
	}
	
	@Test(groups= {"smoke"},priority=2) //This is called testNG annotation and will declare without main method
	public void Class1B()  //Test2
	{
		System.out.println("This is class1B");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void Class1C()  //Test3
	{
		System.out.println("This is class1C");
	}
	
	@Test(groups= {"smoke"},priority=1)   //This is called testNG annotation and will declare without main method
	public void Class1D()  //Test4
	{
		System.out.println("This is class1D");
	}
}
