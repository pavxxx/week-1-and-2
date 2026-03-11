import java.util.*;

class DNSEntry {

    String ip;
    long expiryTime;

    DNSEntry(String ip, long ttl) {
        this.ip = ip;
        this.expiryTime = System.currentTimeMillis() + ttl;
    }
}

public class pr3 {

    Map<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {

            DNSEntry entry = cache.get(domain);

            if (System.currentTimeMillis() < entry.expiryTime)
                return "Cache HIT → " + entry.ip;
        }

        String newIP = queryUpstream(domain);

        cache.put(domain, new DNSEntry(newIP, 300000));

        return "Cache MISS → " + newIP;
    }

    private String queryUpstream(String domain) {

        Random r = new Random();
        return "172.217." + r.nextInt(255) + "." + r.nextInt(255);
    }

    public static void main(String[] args) {

        pr3 dns = new pr3();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
    }
}