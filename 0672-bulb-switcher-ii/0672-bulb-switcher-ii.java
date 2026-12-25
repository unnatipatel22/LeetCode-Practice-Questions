class Solution {
    
    public int flipLights(int n, int p) {
        
        HashSet<String> finalState = new HashSet<>(); 
        for(int mask = 0; mask < 16; mask++) {
            int cnt = Integer.bitCount(mask); 
            if(cnt <= p &&  (p - cnt) % 2 == 0) {
               
                StringBuilder str = new StringBuilder(); 
                for(int j = 1; j <= Math.min(n, 6); j++) {
                    
                    int state = 1; // on 
                    if((mask & 1) != 0 ) state ^= 1; 
                    if((mask & 2) != 0 && j % 2 == 0) state ^= 1;
                    if((mask & 4) != 0 && j % 2 != 0) state ^= 1;
                    if((mask & 8) != 0 && j % 3 == 1) state ^= 1;

                    str.append(state); 
                }
                finalState.add(String.valueOf(str)); 
            }
        }
        return finalState.size(); 
    }
}