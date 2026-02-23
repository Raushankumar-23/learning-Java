public class operator {
    public static void main(String[] args) {
        System.out.println("hello");
        //Operator in java
        //Arithmatic operator  --> +,-,*,/,%,+=,-=,/=,%=,++,--
        int a = 5;
        int b = 10;
        int c = a + b; // 15
        int d = a - b; // -5
        int e = a * b; // 50
        int f = b / a; // 2
        int g = b % a; // 0
        System.out.println(c + ", " + d + ", " + e + ", " + f + ", " + g);
        int h = a + 2;

        h = h + 2;
        System.out.println(h);
        h += 2;
        System.out.println(h);
        h -= 3;
        // pre increament and post increent/decrement
        System.out.println(h);
        h++; // h = h + 1
        System.out.println(h);
        ++h;
        System.out.println(h);
        h--; // h = h -1
        System.out.println(h);
        --h;
        System.out.println(h);

        


    }
    
}
