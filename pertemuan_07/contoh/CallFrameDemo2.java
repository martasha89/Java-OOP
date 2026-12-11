public class CallFrameDemo2 {
    private static void printAll(String s1, String s2, String s3) {
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }

    public static void main(String[] args) {
        String str1 = new String("string 1");
        String str2 = new String("string 2");
        String str3 = new String("string 3");

        printAll(str1, str2, str3);
    }
}
