//Problem 1:-

import java.util.*;

class UsernameChecker {

    HashMap<String, Integer> users = new HashMap<>();
    HashMap<String, Integer> attempts = new HashMap<>();

    public boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    public void register(String username, int id) {
        users.put(username, id);
    }

    public List<String> suggestAlternatives(String username) {

        List<String> list = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            list.add(username + i);
        }

        list.add(username.replace("_", "."));

        return list;
    }

    public String getMostAttempted() {

        String maxUser = "";
        int max = 0;

        for (String u : attempts.keySet()) {
            if (attempts.get(u) > max) {
                max = attempts.get(u);
                maxUser = u;
            }
        }

        return maxUser;
    }

    public static void main(String[] args) {

        UsernameChecker u = new UsernameChecker();

        u.register("john_doe", 1);

        System.out.println(u.checkAvailability("john_doe"));
        System.out.println(u.checkAvailability("jane_smith"));

        System.out.println(u.suggestAlternatives("john_doe"));

        System.out.println(u.getMostAttempted());
    }
}




//Problem 2:-

class FlashSale {

    HashMap<String, Integer> stock = new HashMap<>();
    HashMap<String, Queue<Integer>> waiting = new HashMap<>();

    public void addProduct(String id, int count) {
        stock.put(id, count);
        waiting.put(id, new LinkedList<>());
    }

    public void checkStock(String id) {
        System.out.println(id + " -> " + stock.get(id) + " units");
    }

    public void purchase(String id, int user) {

        int s = stock.get(id);

        if (s > 0) {
            stock.put(id, s - 1);
            System.out.println("Success, remaining " + (s - 1));
        } else {
            waiting.get(id).add(user);
            System.out.println("Added to waiting list position " + waiting.get(id).size());
        }
    }

    public static void main(String[] args) {

        FlashSale f = new FlashSale();

        f.addProduct("IPHONE15", 2);

        f.purchase("IPHONE15", 1);
        f.purchase("IPHONE15", 2);
        f.purchase("IPHONE15", 3);
    }
}



//Problem 3:-

class DNSEntry {

    String ip;
    long expiry;

    DNSEntry(String ip, long ttl) {
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl;
    }
}

class DNSCache {

    HashMap<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {

            DNSEntry e = cache.get(domain);

            if (System.currentTimeMillis() < e.expiry) {
                return "Cache HIT -> " + e.ip;
            }
        }

        String ip = "172.217.14." + new Random().nextInt(200);

        cache.put(domain, new DNSEntry(ip, 3000));

        return "Cache MISS -> " + ip;
    }

    public static void main(String[] args) {

        DNSCache d = new DNSCache();

        System.out.println(d.resolve("google.com"));
        System.out.println(d.resolve("google.com"));
    }
}



//Problem 4:-

class PlagiarismDetector {

    HashMap<String, Set<String>> map = new HashMap<>();

    public void addDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 4; i++) {

            String gram = "";

            for (int j = i; j < i + 5; j++) {
                gram += words[j] + " ";
            }

            map.putIfAbsent(gram, new HashSet<>());
            map.get(gram).add(docId);
        }
    }

    public void check(String text) {

        String[] words = text.split(" ");

        int matches = 0;

        for (int i = 0; i < words.length - 4; i++) {

            String gram = "";

            for (int j = i; j < i + 5; j++) {
                gram += words[j] + " ";
            }

            if (map.containsKey(gram)) {
                matches++;
            }
        }

        System.out.println("Matching grams: " + matches);
    }

    public static void main(String[] args) {

        PlagiarismDetector p = new PlagiarismDetector();

        p.addDocument("doc1", "this is a sample essay written for testing plagiarism detection");

        p.check("this is a sample essay written today");
    }
}



//Problem 5:-

class Analytics {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, Set<String>> visitors = new HashMap<>();
    HashMap<String, Integer> sources = new HashMap<>();

    public void processEvent(String url, String user, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        visitors.putIfAbsent(url, new HashSet<>());
        visitors.get(url).add(user);

        sources.put(source, sources.getOrDefault(source, 0) + 1);
    }

    public void dashboard() {

        System.out.println("Top Pages");

        for (String p : pageViews.keySet()) {
            System.out.println(p + " -> " + pageViews.get(p));
        }

        System.out.println("Traffic Sources");

        for (String s : sources.keySet()) {
            System.out.println(s + " -> " + sources.get(s));
        }
    }

    public static void main(String[] args) {

        Analytics a = new Analytics();

        a.processEvent("/news", "user1", "google");
        a.processEvent("/news", "user2", "facebook");

        a.dashboard();
    }
}



//Problem 6:-

class TokenBucket {

    int tokens;
    long lastTime;

    TokenBucket(int limit) {
        tokens = limit;
        lastTime = System.currentTimeMillis();
    }
}

class RateLimiter {

    HashMap<String, TokenBucket> clients = new HashMap<>();
    int LIMIT = 5;

    public boolean check(String id) {

        clients.putIfAbsent(id, new TokenBucket(LIMIT));

        TokenBucket t = clients.get(id);

        if (t.tokens > 0) {
            t.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        RateLimiter r = new RateLimiter();

        for (int i = 0; i < 7; i++) {
            System.out.println(r.check("client1"));
        }
    }
}


//Problem 7:-

class Autocomplete {

    HashMap<String, Integer> queries = new HashMap<>();

    public void addQuery(String q) {
        queries.put(q, queries.getOrDefault(q, 0) + 1);
    }

    public void search(String prefix) {

        List<String> result = new ArrayList<>();

        for (String q : queries.keySet()) {
            if (q.startsWith(prefix)) {
                result.add(q);
            }
        }

        result.sort((a, b) -> queries.get(b) - queries.get(a));

        for (int i = 0; i < Math.min(10, result.size()); i++) {
            System.out.println(result.get(i));
        }
    }

    public static void main(String[] args) {

        Autocomplete a = new Autocomplete();

        a.addQuery("java tutorial");
        a.addQuery("javascript guide");

        a.search("jav");
    }
}



//Problem 8:-

class ParkingLot {

    String[] spots = new String[10];

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % spots.length;
    }

    public void park(String plate) {

        int index = hash(plate);

        while (spots[index] != null) {
            index = (index + 1) % spots.length;
        }

        spots[index] = plate;

        System.out.println("Parked at " + index);
    }

    public void exit(String plate) {

        for (int i = 0; i < spots.length; i++) {

            if (plate.equals(spots[i])) {
                spots[i] = null;
                System.out.println("Spot freed " + i);
                return;
            }
        }
    }

    public static void main(String[] args) {

        ParkingLot p = new ParkingLot();

        p.park("ABC123");
        p.park("XYZ999");

        p.exit("ABC123");
    }
}



//Problem 9:-

class TwoSum {

    public static void findTwoSum(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int comp = target - arr[i];

            if (map.containsKey(comp)) {
                System.out.println("Pair: " + comp + " " + arr[i]);
                return;
            }

            map.put(arr[i], i);
        }
    }

    public static void main(String[] args) {

        int[] transactions = {500, 300, 200};

        findTwoSum(transactions, 500);
    }
}



//Problem 10:-

class MultiLevelCache {

    LinkedHashMap<String, String> L1 = new LinkedHashMap<>(10, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry e) {
            return size() > 3;
        }
    };

    HashMap<String, String> L2 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            return "L1 HIT";
        }

        if (L2.containsKey(id)) {
            L1.put(id, L2.get(id));
            return "L2 HIT -> promoted";
        }

        L2.put(id, "videoData");

        return "DB HIT -> added to L2";
    }

    public static void main(String[] args) {

        MultiLevelCache c = new MultiLevelCache();

        System.out.println(c.getVideo("video1"));
        System.out.println(c.getVideo("video1"));
    }
}


