public class Sub_Sequence_string {
    public static void generate(String str, int i, String temp) {
        if (i == str.length()) {
            System.out.println(temp);
            return;
        }
        generate(str, i + 1, temp + str.charAt(i));
        generate(str, i + 1, temp);
    }

    public static void main(String[] args) {
        String str = "ABC";
        generate(str, 0, "");
    }
}
