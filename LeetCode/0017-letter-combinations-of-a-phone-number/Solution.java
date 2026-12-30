class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) return new ArrayList<>();

        String[] map = {"", "", "abc", "def", "ghi",
                        "jkl", "mno", "pqrs", "tuv", "wxyz"};

        List<String> ans = new ArrayList<>();
        backtrack(digits, 0, "", ans, map);
        return ans;
    }

    void backtrack(String digits, int i, String s,
                   List<String> ans, String[] map) {
        if (i == digits.length()) {
            ans.add(s);
            return;
        }

        String letters = map[digits.charAt(i) - '0'];

        for (char c : letters.toCharArray()) {
            backtrack(digits, i + 1, s + c, ans, map);
        }
    }
}