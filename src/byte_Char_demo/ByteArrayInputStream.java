package byte_Char_demo;

public class ByteArrayInputStream {
    public static void main(String[] args) throws Exception{

        byte[] b = {'a','b','c','d','e','f','g','h','i','j'};
        //can use for each loop
        //now array is treated like a stream with help of byteArrayInputStream class
        java.io.ByteArrayInputStream bis = new java.io.ByteArrayInputStream(b);

    /*
        //reading one byte at a time
        int x;
        while((x=bis.read()) != -1){
            System.out.print((char) x);
        }

     */
     /*
        //reading all the bytes together
        String str = new String(bis.readAllBytes());
        System.out.print(str);

      */

    /*
        //whether it supports mark or not
        //in file cannot(only moving forward), but in array we can comeback

        System.out.print(bis.markSupported());

     */

        bis.close();
    }
}
