class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        go(new StringBuilder(), 0, 0, n, res);
        return res;
    }

    private void go(StringBuilder cur, int open, int close, int n, List<String> res) {
        if (cur.length() == 2 * n) {
            res.add(cur.toString());
            return;
        }
        if (open < n) {
            cur.append('(');
            go(cur, open + 1, close, n, res);
            cur.deleteCharAt(cur.length() - 1);
        }
        if (close < open) {
            cur.append(')');
            go(cur, open, close + 1, n, res);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}