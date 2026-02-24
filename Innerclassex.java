class mental{
    String hospital ="yeragada";
    class Thikka{
        String evariki ="naka";
    }
}

public class Innerclassex {
   public static void main(String[] args) {
    mental branch1=new mental();
    System.out.println(branch1.hospital);
    mental.Thikka th= branch1.new Thikka();
    System.out.println(th.evariki);
   } 
}
