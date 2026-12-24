class LRUCache {
    class Node{
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val){
            this.val=val;
            this.key=key;
        }
    }
    HashMap<Integer,Node> map;
    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity){
        this.capacity=capacity;
        map=new HashMap<>();
        head = new Node(0,0);
        tail = new Node(0,0);

        head.next=tail;
        tail.prev= head;
    }

    private void removeNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    private void addToFront(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;
    }

    
    
    
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        removeNode(node);
        addToFront(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.val = value;

            removeNode(node);
            addToFront(node);
        } else {
            Node newNode = new Node(key, value);

            map.put(key, newNode);
            addToFront(newNode);

            if (map.size() > capacity) {
                Node lru = tail.prev;

                removeNode(lru);
                map.remove(lru.key);
            }
        }
    
    }
}
