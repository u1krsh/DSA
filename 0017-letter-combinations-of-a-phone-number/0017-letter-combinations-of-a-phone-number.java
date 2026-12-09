class Solution {
    public List<String> letterCombinations(String digits) {
        ArrayList<String> result = new ArrayList<>();

        if(digits.length() == 0){
            return result;
        }
        result.add("");

        HashMap<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        for(int i = 0; i<digits.length(); i++){
            String letters = map.get(digits.charAt((i)));

            ArrayList<String> temp = new ArrayList<>();

            for(int j = 0; j<result.size(); j++){
                for(int k = 0; k<letters.length(); k++){
                    temp.add(result.get(j) + letters.charAt(k));
                }
            }
            result = temp;
        }
        return result;
    }
}