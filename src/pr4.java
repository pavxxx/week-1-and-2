import java.util.*;

public class pr4 {

    Map<String, Set<String>> index = new HashMap<>();

    public void addDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 4; i++) {

            String gram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + 5));

            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }
    }

    public int analyzeDocument(String docId, String text) {

        String[] words = text.split(" ");

        int matches = 0;

        for (int i = 0; i < words.length - 4; i++) {

            String gram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + 5));

            if (index.containsKey(gram))
                matches++;
        }

        return matches;
    }

    public static void main(String[] args) {

        pr4 p = new pr4();

        p.addDocument("doc1",
                "machine learning is very powerful technology");

        int matches = p.analyzeDocument("doc2",
                "machine learning is very powerful system");

        System.out.println("Matching ngrams: " + matches);
    }
}