
class Solution {

    public String encode(List<String> strs) {

        StringBuilder encoded = new StringBuilder();

        for (String word : strs) {
            encoded.append(word.length())
                   .append("#")
                   .append(word);
        }

        return encoded.toString();
    }

    public List<String> decode(String str) {

        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {

            int j = i;

            // Find the # separator
            while (str.charAt(j) != '#') {
                j++;
            }

            // Get the length of the word
            int length = Integer.parseInt(str.substring(i, j));

            // Start of the actual word
            int start = j + 1;

            // Extract exactly 'length' characters
            String word = str.substring(start, start + length);

            result.add(word);

            // Move to the next encoded word
            i = start + length;
        }

        return result;
    }
}
