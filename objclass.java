class ChaiShop{
    String branchName;
    int cupsSold;

    public void classFun(String s){
        System.out.println("class lopala fun"+s);
    }
}
class Main{
    public static void main(String[] args) {
        ChaiShop branch1 = new ChaiShop();
        branch1.branchName="bahubali Adda";
        branch1.cupsSold=5;
        branch1.classFun("mawa");
        System.out.println(branch1.branchName);
        System.out.println(branch1.cupsSold);

        ChaiShop branch2 =new ChaiShop();
        branch2.branchName="jalsaKottu";
        branch2.cupsSold=10;
        System.out.println(branch2.branchName);
        System.out.println(branch2.cupsSold);
    }
}