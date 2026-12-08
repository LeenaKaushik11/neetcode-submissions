class LRUCache {
    int CAP;
    HashMap<Integer, Node> hm;
    DoublyList dl;
    class Node {
        int key;
        int val;
        Node next;
        Node prev;
        Node() {
            key = 0;
            val = 0;
            next = null;
            prev = null;
        }
        Node(int k, int v) {
            key = k;
            val = v;
            next = null;
            prev = null;
        }
        Node(int k, int v, Node n, Node p) {
            key = k;
            val = v;
            next = n;
            prev = p;
        }
    }
    class DoublyList {
        Node head;
        Node tail;
        DoublyList() {
            head = new Node();
            tail = new Node();
            head.next = tail;
            tail.prev = head;
        }
    }

    public LRUCache(int capacity) {
        CAP = capacity;
        dl = new DoublyList();
        hm = new HashMap<>();
        // System.out.println(dl.head.val);
    }

    public void insert(Node node) {
        // System.out.println("insert");
        Node nex = dl.head.next;
        dl.head.next = node;
        nex.prev = node;
        node.prev = dl.head;
        node.next = nex;
        hm.put(node.key, node);
    }

    public void remove(Node n) {
        // System.out.println(n.val+ " val  ");
        Node next = n.next;
        Node prev = n.prev;
        prev.next = next;
        next.prev = prev;
        hm.remove(n.key);
    }

    public int get(int key) {
        // System.out.println("get");
        if (!hm.containsKey(key))
            return -1;
        Node n = hm.get(key);
        if (n.prev == dl.head)
            return n.val;
        remove(n);
        insert(n);
        return n.val;
    }

    public void put(int key, int value) {
        //  System.out.println("put");
        Node node = new Node(key, value);
        if (hm.containsKey(key)) {
            Node n = hm.get(key);
            remove(n);
            insert(node);
            // hm.put(key, node);
        } else {
            if (hm.size() == CAP) {
                Node p = dl.tail.prev;
                remove(p);
            }
            insert(node);
            // hm.put(key, node);
        }
    }
}
