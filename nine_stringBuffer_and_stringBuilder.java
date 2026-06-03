/*

String buffer and String builder are used to create mutable strings

String buffer will give a buffer of 16 bytes

String buffer is thread safe and String builder is not

*/


public class nine_stringBuffer_and_stringBuilder {
    
    public static void main(String[] args) {
        
        // StringBuffer sb = new StringBuffer();
        // System.out.println(sb.capacity());

        StringBuffer sb = new StringBuffer("John");
        System.out.println(sb.capacity()); //it will add 16 + 4 bytes as it is John
        System.out.println(sb.length());
        sb.append(" wesley");
        String str = sb.toString();
        sb.deleteCharAt(2);
        sb.insert(0, "Prasanth");
        System.out.println(sb);
        sb.ensureCapacity(100);


    }

}
