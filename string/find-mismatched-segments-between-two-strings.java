import java.util.*;
class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res = new ArrayList<>();
        int i = 0, n = s1.length();

        while(i<n) {
            if(s1.charAt(i) == s2.charAt(i)){
                i++;
                continue;
            }
            int j= i;
            while(i < n && s1.charAt(i) != s2.charAt(i)) i++;
            res.add(Arrays.asList(s1.substring(j, i), s2.substring(j, i)));
        }
        return res;
    }
}