class Solution {
    public int vowelConsonantScore(String s) {
        int consonant = 0;
        int vowel = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' ||
                        ch == 'i' || ch == 'o' ||
                        ch == 'u') {

                    vowel++;
                } else {
                    consonant++;
                }

            }
        }
        if (consonant == 0) {
            return 0;
        }
        return vowel / consonant;

    }
}
