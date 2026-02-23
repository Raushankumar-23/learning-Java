public class logical_operator {
    public static void main(String[] args) {
       // logical operation 

       int a = 5;
       int b = 10;
       int c = 15;

       boolean d = (a<b)||(b<c);
       boolean e = (a<b)||(b<c);
       //short circuit
       System.out.println(d+","+e);
    }
    
}
