package org.testleaf.SeleniumLearing_VSCode.Week4;

public class BrowserImplementation extends Element
{
    public void sendValues()
{
System.out.println("This is sendvalues under BrowserImplemenation");
}
public static void main(String[] args) {
    BrowserImplementation Imple = new BrowserImplementation();
    Imple.click();
    Imple.sendValues();
    Imple.locateElement();
}
}
