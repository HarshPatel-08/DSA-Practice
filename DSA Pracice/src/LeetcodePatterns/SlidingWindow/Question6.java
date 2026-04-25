package LeetcodePatterns.SlidingWindow;

public class Question6 {

    public static void main(String[] args) {
        //Number of Substrings Containing All Three Characters
        String s = "bbacba";
        int[] hash = {-1, -1, -1};
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a'] = i;

            if (hash[0] < 0 && hash[1] < 0 && hash[2] < 0) continue;

            int min = Math.min(hash[0], Math.min(hash[1], hash[2]));
            count += min + 1;
        }
        System.out.println(count);
    }
}
