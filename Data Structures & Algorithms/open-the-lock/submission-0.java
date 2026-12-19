class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead=new HashSet<>();
        Set<String> visited=new HashSet<>();
        Queue<String> q=new LinkedList<>();
        int turns=0;
        for(String d:deadends){
            dead.add(d);
        }
        if(dead.contains("0000")){
            return -1;
        }
        q.offer("0000");
        visited.add("0000");
        while(!q.isEmpty()){
            int size=q.size();
            for (int j = 0; j < size; j++) {
        String curr = q.poll();
            if(curr.equals(target)){
                return turns;
            }
            for(int i=0;i<4;i++){
                char arr[]=curr.toCharArray();
                if(arr[i]=='9'){
                    arr[i]='0';
                }else{
                    arr[i]=(char)(arr[i]+1);
                }
String forward=new String(arr);
if (!dead.contains(forward) && !visited.contains(forward)) {
    q.offer(forward);
    visited.add(forward);
}

char arr2[]=curr.toCharArray();
if(arr2[i]=='0'){
    arr2[i]='9';
}
else{
    arr2[i]=(char)(arr2[i]-1);
}
String backward=new String(arr2);
if (!dead.contains(backward) && !visited.contains(backward)) {
    q.offer(backward);
    visited.add(backward);
}
            }
           
}
turns++;
        }
        return -1;
    }
}