 class otherclass {
    static int cnt =0;
    int btn =0;
    static void fun(){
        System.out.println(cnt);
        // System.out.println(btn); error
    }
    
}
 class parent {
    int p=1;
    int c =1;
   static void display(){
        System.out.println("parent");
    }
    
}
 class Child extends parent {
int p=2;
int c=2;
 static void display(){
    System.out.println("child");
}
    
}

public class aboutstatic {
    public static void main(String[] args) {
    //    otherclass ch=new otherclass();
    //    ch.btn++;
    //    ch.cnt++;
    //     otherclass.cnt++;
    //     otherclass.fun();

        //inheritance
        parent obj =new Child();
        System.out.println(obj.c);
        System.out.println(obj.p);
        obj.display();

    }
}
