class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> nig = new ArrayList<>();

        int ls = s.length();
        int lp = p.length();

        if(lp > ls ) return nig;

        int[] have = new int[26];
        int[] need = new int[26];
        for(int i = 0;i<lp;i++){
            need[p.charAt(i) - 'a']++;
        }


        for(int i = 0; i<ls;i++){
            have[s.charAt(i) - 'a']++;

            if(i>=lp) have[s.charAt(i-lp) - 'a']--;

            if(Arrays.equals(need, have) ) nig.add(i-lp+1);
        }
        return nig;
    }

}