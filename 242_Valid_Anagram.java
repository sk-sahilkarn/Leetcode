class Solution {
    public boolean isAnagram(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();
        if(n1!=n2){
            return false;
        }
        HashMap<Character, Integer> map1= new HashMap<>();
        HashMap<Character, Integer> map2= new HashMap<>();

        for(int i=0; i<n1; i++){
            if(map1.containsKey(s.charAt(i))){
                map1.put(s.charAt(i), map1.get(s.charAt(i))+1);
            }
            else{
                map1.put(s.charAt(i), 1);
            }
            if(map2.containsKey(t.charAt(i))){
                map2.put(t.charAt(i), map2.get(t.charAt(i))+1);
            }
            else{
                map2.put(t.charAt(i), 1);
            }
        }
        if(map1.equals(map2)){
            return true;
        }
        else{
            return false;
        }
       
    }
}
