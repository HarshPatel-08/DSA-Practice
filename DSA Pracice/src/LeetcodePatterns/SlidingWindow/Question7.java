package LeetcodePatterns.SlidingWindow;

public class Question7 {

    public static void main(String[] args) {
//longest repeating character replacement
        String s="ABAB";
        int[] arr = new int[26];
        int res = 0;
        int max = 0;
        int k=2;
        int l = 0;
        for (int r = 0; r < s.length(); r++) {
            char ch=s.charAt(r);
            arr[ch - 'A']++;
            max = Math.max(max, arr[ch - 'A']);
            if (r - l + 1 - max > k) {
                arr[s.charAt(l) - 'A']--;
                l++;
            }
            res = Math.max(res, r - l + 1);
        }
    }
}
