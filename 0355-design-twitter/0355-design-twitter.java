class Twitter {
    class Tweet{
        int id, time;
        Tweet next;

        Tweet(int id, int time, Tweet next){
            this.id = id;
            this.time = time;
            this.next = next;
        }
    }

    private int time = 0;
    Map<Integer, Tweet> tweets = new HashMap<>();
    Map<Integer, Set<Integer>> following = new HashMap<>(); 
    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.put(userId, new Tweet(tweetId, time++, tweets.get(userId)));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a,b) -> b.time - a.time);

        if(tweets.containsKey(userId)) pq.add(tweets.get(userId));

        for(int f: following.getOrDefault(userId, Collections.emptySet())){
            if(tweets.containsKey(f)) pq.add(tweets.get(f));
        } 

        List<Integer> res = new ArrayList<>();
        while(!pq.isEmpty() && res.size() < 10){
            Tweet t = pq.poll();
            res.add(t.id);
            if(t.next != null) pq.add(t.next);
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId) return;

        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId)){
            following.get(followerId).remove(followeeId);
        }
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */