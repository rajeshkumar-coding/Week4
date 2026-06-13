package org.testleaf.SeleniumLearing_VSCode.Week4;

public abstract class Element implements Browser {
public void locateElement()
{
System.out.println("This is locateElement in Abstract Element");
}
 public void click()
 {
System.out.println("This is click in Abstract Element");
 }
}
