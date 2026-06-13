package org.testleaf.SeleniumLearing_VSCode.Week4;
public class Overloading {
    public void reportStep(String msg,String status)
    {
        System.out.println("Message:"+msg);
        System.out.println("Status:"+status);
    }
    public void reportStep(String msg,String status,boolean snap)
    {
          System.out.println("Message:"+msg);
          System.out.println("Status:"+status);
          System.out.println("Snapshot:"+snap);
    }
    public static void main(String[] args)
    {
        Overloading load = new Overloading();
        load.reportStep("Message","Status");
        load.reportStep("Message1","Status1",true);
    }
    }
