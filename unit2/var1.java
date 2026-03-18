class Test2{
    Test2(){

    }
    String check(){
        var s= "hello";
        return s;
        // System.out.println(s);
    }
}

public class var1{
    public static void main(String[] args) {
        Test2 t= new Test2();
        System.out.println(t.check());

        for(var i=0 ; i<=4 ; i++){
            System.out.println(i);
        }

        //text block
        String s="""
                11/2,
                Kiet
                """;
                System.out.println(s);
    }
}