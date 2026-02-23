public class typecast {
    public static void main(String[] args) {

        // Implicit conversion
        //(byt to int)

        // byte b = 24;
        // int i;
        // i=b;

        // char to int

        // char c = 'a';
        // int i;
        // i=c;

        // 2. Explict conversion

        // int i = 300;
        // byte b; //-128 to 127
        // b=(byte) i;

        // 3. Truncating conversion

        // float f = 15.678f;
        // int i;
        // i=(int) f;

        //Boolean to any data type
        // These conversations are not possible

        byte b = 50;
        b = (byte) (b*2); //100




        System.out.println(b);
    }
    
}
