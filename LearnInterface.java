 interface Ownerchai {
 String ownerName ="harsha";
 int age=18;
 int num=45674674;

 void show();
    
}
 interface ChaipathiSupplier {
String suppliername ="jaisai";

    
}
 class ChaiShopkada implements Ownerchai,ChaipathiSupplier{
   String branchName="medchal";
   public void show(){
    System.out.println(1);
   }
}
public class LearnInterface {

    public static void main(String[] args) {
        ChaiShopkada b1 =new ChaiShopkada();
        System.out.println(b1.suppliername);
        b1.show();
    }
}
