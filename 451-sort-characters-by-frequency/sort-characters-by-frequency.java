class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i =0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);   
        }

        StringBuilder sb = new StringBuilder();

        while(!map.isEmpty()){
            int maxFreq = 0;
            char maxChar = ' ';

            for(char ch : map.keySet()){
                if(map.get(ch) > maxFreq){
                    maxFreq = map.get(ch);
                    maxChar = ch;
                }
            }

            for(int i =0;i<maxFreq;i++){
                sb.append(maxChar);
            }

            map.remove(maxChar);
        }
        return sb.toString();
        
    }
}