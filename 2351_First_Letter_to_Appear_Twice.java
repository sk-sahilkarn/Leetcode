class Solution {
    public char repeatedCharacter(String s) {
        int n = s.length();
        int i;
        HashSet<Character> set = new HashSet<>();

        for(i=0; i<n; i++){
            if(set.contains(s.charAt(i))){
            break;
            }
            set.add(s.charAt(i));
        }
    return s.charAt(i);
    }
}
