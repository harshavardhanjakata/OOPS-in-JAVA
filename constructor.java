// class ChaiShop{
//     String branchName;
//     int cupsSold;
//     int pricePerCup;
//     int biscut;
//     int workers;
//     int salary;
//     public ChaiShop(String branchName,int cupsSold,int pricePerCup,int biscut,int workers,int salary){
//         this.branchName= branchName;
//         this.cupsSold=cupsSold;
//         this.pricePerCup=pricePerCup;
//         this.biscut=biscut;
//         this.workers=workers;
//         this.salary=salary;
//     }
//     public void annachaii(int enthamandi){
//         cupsSold+=enthamandi;
//     }
//     public void annabiscut(int enni){
//         biscut+=enni;
//     }
//     public void revenue(){
//         System.out.println("revenue" + (cupsSold*pricePerCup+biscut-(workers*salary)));
//     }
//     public void display(){
//         System.out.println(branchName);
//         System.out.println(cupsSold);
//         System.out.println(pricePerCup);
//         System.out.println(biscut);
//         System.out.println(workers);
//         System.out.println(salary);

//         revenue();
//     }
//     public void classFun(){
//         System.out.println("class lopla");
//     }

// }
//inhertance contructor
class papa{
    papa(String message){
        System.out.println("Parent Constructor" + message);

    }
}
class beta extends papa{
    beta(String message){
        super("From parent");
        System.out.println("Child Constructoer"+ message);
    }
}
class constructor{
    public static void main(String[] args) {
    //     ChaiShop branch1 = new ChaiShop("adda", 5, 7,0,3,100);
    //    branch1.annachaii(9);
    //    branch1.annabiscut(3);
    //     branch1.display();

        beta c =new beta("from Child");
        

  

    }
}