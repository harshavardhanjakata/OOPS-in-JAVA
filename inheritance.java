class Owner2 {
    String ownerName = "Harsha";
    int age = 19;
    long num = 73278990;
    void boom(){
        System.out.println("boom");
    }
}

class ChaiShop2 extends Owner2 {
    
    String branchName;
    int cupsSold;
    int pricePerCup;
    int biscuit;
    int workers;
    int salary;
    
    // public ChaiShop2(String branchName, int cupsSold, int pricePerCup,
    //     int biscuit, int workers, int salary) {
            
    //         this.branchName = branchName;
    //         this.cupsSold = cupsSold;
    //         this.pricePerCup = pricePerCup;
    //         this.biscuit = biscuit;
    //         this.workers = workers;
    //         this.salary = salary;
    //     }
        
        public void annachaii(int enthamandi) {
            cupsSold += enthamandi;
        }
        
        public void annabiscut(int enni) {
            biscuit += enni;
        }
        
        public void revenue() {
            int revenue = (cupsSold * pricePerCup) + biscuit - (workers * salary);
            System.out.println("Revenue: " + revenue);
        }
        
        // public void display() {
        //     System.out.println("Branch Name: " + branchName);
        //     System.out.println("Cups Sold: " + cupsSold);
        //     System.out.println("Price Per Cup: " + pricePerCup);
        //     System.out.println("Biscuits: " + biscuit);
        //     System.out.println("Workers: " + workers);
        //     System.out.println("Salary per Worker: " + salary);
            
        //     revenue();
        // }
        //method overloading
        void gf(){
            System.out.println("no");
        }
        void gf(String bike){
            System.out.println("maybe");
        }
        void gf(String bike,int cash){
            System.out.println("yes");
        }
    }
    
    class room extends ChaiShop2{
       int roomNo =9;
       int noOfChairs=8;
       boolean IsAcRoom=true;
       
    }
    
    class XeroxShop2 extends Owner2 {
        
        String branchName;
    int papersSold;
    int pricePerPaper;

    public XeroxShop2(String branchName, int papersSold, int pricePerPaper) {
        this.branchName = branchName;
        this.papersSold = papersSold;
        this.pricePerPaper = pricePerPaper;
    }

    public void display() {
        System.out.println("Branch Name: " + branchName);
        System.out.println("Papers Sold: " + papersSold);
        System.out.println("Price Per Paper: " + pricePerPaper);
    }
}


public class inheritance {

    public static void main(String[] args) {


        // ChaiShop2 branch1 = new ChaiShop2("Adda", 5, 7, 0, 3, 100);
        // // branch1.display();
        // // branch1.boom();
        // branch1.gf();
        // branch1.gf("yamaha");
        // branch1.gf("yamaha", 1000);
       
        // System.out.println("Owner Name: " + branch1.ownerName);

        // XeroxShop2 xbranch1 = new XeroxShop2("IARE", 3, 4);
        // xbranch1.display();
        room r =new room();
      System.out.println ( r.IsAcRoom);
            r.gf();
            r.boom();

    }
}

