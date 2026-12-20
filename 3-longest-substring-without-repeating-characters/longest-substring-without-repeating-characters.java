class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new LinkedHashSet<>();
        int len=0,maxL=0;
        int l=0;
        char arr[]=s.toCharArray();
        int n=arr.length;
        for(int r=0;r<n;r++){
            while(hs.contains(arr[r])){
                hs.remove(arr[l]);
                l++;
            }
            hs.add(arr[r]);
            maxL=Math.max(hs.size(),maxL);
        }
        return maxL;
    }
}