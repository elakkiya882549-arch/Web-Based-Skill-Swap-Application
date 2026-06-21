public class StringSearch {
    public static void main(String[] args) {
        String text = "I Love Java";
        String pattern = "Java";
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
        int j;
        for (j = 0; j < pattern.length(); j++) {
        if (text.charAt(i + j) != pattern.charAt(j)) {
             break;
          }
        }
        if (j == pattern.length()) {
            System.out.println("Pattern Found at index: " + i);
            return;
            }
        }
        System.out.println("Pattern Not Found");
    }
}
