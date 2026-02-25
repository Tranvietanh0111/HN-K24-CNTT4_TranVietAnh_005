package  Cau1;
public class StringProcessing {

    public static void main(String[] args) {
        StringProcessing sp = new StringProcessing();

        System.out.println(sp.compressString("aabccccaaa"));
        System.out.println(sp.compressString("aabbcc"));

        System.out.println(sp.reverseWordsInSentence("Lap trinh Java"));
        System.out.println(sp.reverseWordsInSentence("Rikkei Education"));
    }

    public String compressString(String input) {
        if (input == null || input.isEmpty()) return input;

        StringBuilder compressed = new StringBuilder();
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            count++;

            if (i + 1 >= input.length() || input.charAt(i) != input.charAt(i + 1)) {
                compressed.append(input.charAt(i));
                compressed.append(count);
                count = 0;
            }
        }

        String result = compressed.toString();
        return result.length() < input.length() ? result : input;
    }

    public String reverseWordsInSentence(String input) {
        if (input == null || input.isEmpty()) return input;

        String[] words = input.split(" ");
        StringBuilder finalResult = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            StringBuilder reversedWord = new StringBuilder(words[i]);
            finalResult.append(reversedWord.reverse());

            if (i < words.length - 1) {
                finalResult.append(" ");
            }
        }

        return finalResult.toString();
    }
}
