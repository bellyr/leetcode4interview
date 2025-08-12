package 滑动窗口;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 找到字符串中所有字母异位词_438 {

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> anagrams = new 找到字符串中所有字母异位词_438().findAnagrams1(s, p);
        System.out.println(anagrams);
    }

    // 示例 1:
    //输入: s = "cbaebabacd", p = "abc"
    //输出: [0,6]
    //解释:
    //起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
    //起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
    public List<Integer> findAnagrams(String s, String p) {
        if (s == null || s.length() < p.length()) {
            return new ArrayList<>();
        }

        List<Integer> res = new ArrayList<>();

        int[] countS = new int[26];
        int[] countP = new int[26];

        for (int i = 0; i < p.length(); i++) {
            int i1 = p.charAt(i) - 'a';
            countP[i1]++;

            int i2 = s.charAt(i) - 'a';
            countS[i2]++;
        }

        if (Arrays.equals(countP, countS)) res.add(0);


        // i = 0 already done above
        for (int i = 1; i < s.length() - p.length() + 1; i++) {

            int i1 = s.charAt(i - 1) - 'a';
            countS[i1]--;

            int i2 = s.charAt(i + p.length() - 1) - 'a';
            countS[i2]++;

            if (Arrays.equals(countP, countS)) res.add(i);

        }

        return res;
    }


    public List<Integer> findAnagrams1(String s, String p) {
        List<Integer> ans = new ArrayList<Integer>();
        int slen = s.length();
        int plen = p.length();

        // 判不合理
        if (slen < plen) {
            return new ArrayList<Integer>();
        }

        int[] count = new int[26];
        // 用起始索引0的情况初始化count数组
        for (int i = 0; i < plen; i++) {
            count[s.charAt(i) - 'a']++;
            count[p.charAt(i) - 'a']--;
        }

        // 初始化differ
        int differ = 0;
        for (int j = 0; j < 26; j++) {
            if (count[j] != 0) {
                differ++;
            }
        }
        // 初始化ans
        if (differ == 0) {
            ans.add(0);
        }
        // 滑动过程，起始索引是i+1
        for (int i = 0; i < slen - plen; i++) {
            // 把左端滑出窗口，判断differ变化
            count[s.charAt(i) - 'a']--;
            if (count[s.charAt(i) - 'a'] == 0) {
                differ--;
            } else if (count[s.charAt(i) - 'a'] == -1) {
                differ++;
            }
            // 把右端滑入，判断differ变化
            count[s.charAt(i + plen) - 'a']++;
            if (count[s.charAt(i + plen) - 'a'] == 0) {
                differ--;
            } else if (count[s.charAt(i + plen) - 'a'] == 1) {
                differ++;
            }

            // 符合条件否
            if (differ == 0) {
                ans.add(i + 1);
            }
        }
        return ans;
    }

}
