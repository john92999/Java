class Three_Type_conversion{
    public static void main(String[] args) {
        byte b = 127;
        System.out.println(b);
        int a = 12;
        a = b; // This is called implicit casting
        System.out.println(a);
        
        byte c = 127;
        int d = 12;
        c = (byte) d;  // As c is smaller of 1 byte and int is 8 bytes it will give error to convert we should explicitly give the type
        System.out.println(c);

        int e = 257;
        byte f = (byte) a;
        System.out.println(f);

        float g  = 5.6f;
        int h = (int) g;

        byte i = 10;
        byte j = 30;
        int result = i*j; // This is called type promotion
        System.out.println(result);
    }
}