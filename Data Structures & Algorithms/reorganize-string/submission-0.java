class Solution {
    public String reorganizeString(String s) {
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        int maxfreq=0;
        for(int i=0;i<26;i++){
            maxfreq=Math.max(freq[i],maxfreq);
        }
        if(maxfreq>(s.length()+1)/2){
            return "";
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for(int i = 0; i < 26; i++) {
    if(freq[i] > 0) {
        pq.offer(new int[]{freq[i], i + 'a'});
    }
}
        StringBuilder result = new StringBuilder();
        int prev[] = null;
        while(!pq.isEmpty()) {
    int current[] = pq.poll();
    result.append((char)current[1]);
    current[0]--;
    if(prev != null && prev[0] > 0) {
        pq.offer(prev);
    }
    prev = current;
}
return result.toString();
    }
}