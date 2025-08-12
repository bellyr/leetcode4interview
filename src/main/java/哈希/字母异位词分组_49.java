package 哈希;

import java.util.*;

public class 字母异位词分组_49 {


    public List<List<String>> groupAnagrams(String[] strs) {

        ArrayList<List<String>> list = new ArrayList<>();

        if (strs == null) {
            return null;
        }

        if (strs.length <= 1) {
            list.add(List.of(strs));
            return list;
        }

        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String s = new String(charArray);
            if (map.containsKey(s)) {
                map.get(s).add(str);
            } else {
                map.put(s, new ArrayList<>(List.of(str)));
            }
        }

        return new ArrayList<>(map.values());

    }

    public List<List<String>> groupAnagrams1(String[] strs) {

        Map<String, List<String>> map = new HashMap<String, List<String>>();
        for (String str : strs) {
            char[] array = str.toCharArray();
            Arrays.sort(array);
            String key = new String(array);
            List<String> list = map.getOrDefault(key, new ArrayList<String>());
            list.add(str);
            map.put(key, list);
        }
        return new ArrayList<List<String>>(map.values());
    }
}
