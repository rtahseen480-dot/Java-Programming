
package hashing;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Objects;

public class impHashMap {

    static class HashMap<K, V> {

        // Node class
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;
        private int N;

        private LinkedList<Node> buckets[];

        // Constructor
        @SuppressWarnings("unchecked")
        public HashMap() {

            this.N = 4;
            this.n = 0;

            this.buckets = new LinkedList[N];

            for (int i = 0; i < N; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        // Hash Function
        private int hashFunction(K key) {

            if (key == null) {
                return 0;
            }

            int hc = key.hashCode();

            return Math.floorMod(hc, N);
        }

        // Search in LinkedList
        private int searchInLL(K key, int bi) {

            LinkedList<Node> ll = buckets[bi];

            for (int i = 0; i < ll.size(); i++) {

                Node node = ll.get(i);

                if (Objects.equals(node.key, key)) {
                    return i;
                }
            }

            return -1;
        }

        // Rehashing
        @SuppressWarnings("unchecked")
        private void rehash() {

            LinkedList<Node> oldBuck[] = buckets;

            N = N * 2;

            buckets = new LinkedList[N];

            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>();
            }

            n = 0;

            for (int i = 0; i < oldBuck.length; i++) {

                LinkedList<Node> ll = oldBuck[i];

                for (int j = 0; j < ll.size(); j++) {

                    Node node = ll.get(j);

                    put(node.key, node.value);
                }
            }
        }

        // Put
        public void put(K key, V value) {

            int bi = hashFunction(key);

            int di = searchInLL(key, bi);

            if (di != -1) {

                Node node = buckets[bi].get(di);

                node.value = value;

            } else {

                buckets[bi].add(new Node(key, value));

                n++;
            }

            double lambda = (double) n / N;

            if (lambda > 2.0) {
                rehash();
            }
        }

        // Contains Key
        public boolean containsKey(K key) {

            int bi = hashFunction(key);

            int di = searchInLL(key, bi);

            return di != -1;
        }

        // Remove
        public V remove(K key) {

            int bi = hashFunction(key);

            int di = searchInLL(key, bi);

            if (di != -1) {

                Node node = buckets[bi].remove(di);

                n--;

                return node.value;

            } else {

                return null;
            }
        }

        // Get
        public V get(K key) {

            int bi = hashFunction(key);

            int di = searchInLL(key, bi);

            if (di != -1) {

                Node node = buckets[bi].get(di);

                return node.value;

            } else {

                return null;
            }
        }

        // KeySet
        public ArrayList<K> keySet() {

            ArrayList<K> keys = new ArrayList<>();

            for (int i = 0; i < buckets.length; i++) {

                LinkedList<Node> ll = buckets[i];

                for (Node node : ll) {

                    keys.add(node.key);
                }
            }

            return keys;
        }

        // Is Empty
        public boolean isEmpty() {

            return n == 0;
        }

        // Size
        public int size() {

            return n;
        }
    }

    // Main Method
    public static void main(String[] args) {

        HashMap<String, Integer> hm = new HashMap<>();

        // Insert
        hm.put("india", 100);
        hm.put("china", 150);
        hm.put("nepal", 20);
        hm.put("us", 50);

        hm.put("uk", 70);
        hm.put("japan", 80);
        hm.put("germany", 90);
        hm.put("france", 60);
        hm.put("brazil", 40);

        // KeySet
        ArrayList<String> keys = hm.keySet();

        for (String key : keys) {
            System.out.println(key);
        }

        // Get
        System.out.println("India = " + hm.get("india"));

        // Remove
        System.out.println("Removed = " + hm.remove("india"));

        // Get after remove
        System.out.println("India = " + hm.get("india"));

        // ContainsKey
        System.out.println("Contains China = " + hm.containsKey("china"));

        // IsEmpty
        System.out.println("Is Empty = " + hm.isEmpty());

        // Size
        System.out.println("Size = " + hm.size());

        // All Keys
        System.out.println("All Keys = " + hm.keySet());
    }
}
