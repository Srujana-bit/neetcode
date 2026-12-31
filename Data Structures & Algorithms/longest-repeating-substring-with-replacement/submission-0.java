class Solution {
    public int characterReplacement(String s, int k) {
      // Input: s = "AAABABB", k = 1
      // Output: 5 
      int[] freq = new int[26];
      int left =0; 
      int maxfreq=0;
      int maxwindow = 0;
      for(int right =0; right < s.length(); right++){
        freq[s.charAt(right) - 'A']++;
       
        maxfreq = Math.max(maxfreq , freq[s.charAt(right)-'A']);  // 3
        int windowlength = right - left +1;  // 6 
      //  no of characters to be changed > k reduce window
      if(windowlength - maxfreq > k){   // 3
        freq[s.charAt(left) - 'A']--;
        left++;
      }
      windowlength = right -left +1; // recalculate window len
      maxwindow = Math.max(maxwindow, windowlength);
    }
    return maxwindow;
}
}