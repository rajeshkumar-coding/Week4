package org.testleaf.SeleniumLearing_VSCode.Week4;
public class Overriding extends ReportDemo {
    public void takeSnap()
{
    super.takeSnap();
    System.out.println("Print this message");
}
public void sample()
{
    System.out.println("Sample method");
}
public static void main(String[] args) {
    Overriding obj = new Overriding();
    obj.takeSnap();
    obj.reportStep();
    obj.sample();
}
}
