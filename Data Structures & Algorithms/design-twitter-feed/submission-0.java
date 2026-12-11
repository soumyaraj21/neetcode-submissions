class Twitter {
        private int time;
        private HashMap<Integer,HashSet<Integer>> followmap;
        private HashMap<Integer,TweetNode> tweetmap;
        private static class TweetNode{
            int tweetId;
            int timestamp;
            TweetNode next;
            TweetNode(int tweetId,int timestamp){
                this.tweetId=tweetId;
                this.timestamp=timestamp;
                this.next=null;
            }
        }
        public Twitter(){
        time=0;
        followmap=new HashMap<>();
        tweetmap=new HashMap<>();
        }
    public void postTweet(int userId, int tweetId) {
        time++;
        TweetNode newtweet=new TweetNode(tweetId,time);
        newtweet.next=tweetmap.get(userId);
        tweetmap.put(userId,newtweet);
        
    }
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result=new ArrayList<>();
        Set<Integer> users= new HashSet<>();
        users.add(userId);
        if(followmap.containsKey(userId)){
            users.addAll(followmap.get(userId));
        }
        PriorityQueue<TweetNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.timestamp, a.timestamp));
        for (int id : users) {
    TweetNode head = tweetmap.get(id);
    if (head != null) {
        pq.offer(head);
    }
}
while (!pq.isEmpty() && result.size() < 10) {

    TweetNode current = pq.poll();

    result.add(current.tweetId);

    if (current.next != null) {
        pq.offer(current.next);
    }
}
return result;      
    }
   
   public void follow(int followerId, int followeeId) {
    followmap.putIfAbsent(followerId, new HashSet<>());
    followmap.get(followerId).add(followeeId);
}
   public void unfollow(int followerId, int followeeId) {
    if (followmap.containsKey(followerId)) {
        followmap.get(followerId).remove(followeeId);
    }
}
}
