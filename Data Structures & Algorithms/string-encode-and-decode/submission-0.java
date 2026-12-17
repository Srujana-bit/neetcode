class Solution {
 //   helllo -> 5#hello
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s :strs){
            sb.append(s.length()).append('#').append(s);
        }
    return sb.toString(); // res = 5#hello5#world
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        // return list 
        int i = 0;
        while(i< str.length()){
              int j = str.indexOf('#',i);
              int length = Integer.parseInt(str.substring(i,j)) ; // 5
              int start = j+1; //h
              res.add(str.substring(start,start+length));
              i = start+length;
           
    }
    return res;
}}
