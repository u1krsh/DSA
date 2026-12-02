import java.util.*;

class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) union(p.get(0), p.get(1));

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] res = new char[n];
        for (List<Integer> idx : groups.values()) {
            char[] chars = new char[idx.size()];
            for (int k = 0; k < idx.size(); k++) chars[k] = s.charAt(idx.get(k));
            Arrays.sort(chars);
            for (int k = 0; k < idx.size(); k++) res[idx.get(k)] = chars[k];
        }
        return new String(res);
    }
}