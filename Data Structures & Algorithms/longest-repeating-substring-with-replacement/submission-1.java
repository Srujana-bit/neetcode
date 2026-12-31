class Solution {
    public int characterReplacement(String s, int k) {
       int left = 0;
       int maxfreq =0;
       int maxwindow =0;
       int freq[] = new int[26];
       for(int right =0; right < s.length(); right++){
            // calc freq 
            char ch = s.charAt(right);
            freq[ch - 'A']++;  
            maxfreq = Math.max(maxfreq , freq[s.charAt(right)-'A']); //  [ a ,a , a,b ]  // 3
            int maxlength = right - left + 1;
            if(maxlength - maxfreq > k){
                // reduce window size
                  freq[s.charAt(left)-'A']--;
                  left++;
            }
            maxlength = right -left +1;
            maxwindow = Math.max(maxwindow ,maxlength);
        
       }
       return maxwindow; 
    }
}
