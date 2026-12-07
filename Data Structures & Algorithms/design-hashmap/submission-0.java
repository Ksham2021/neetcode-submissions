class MyHashMap {

    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int size = 1000;
    Node[] buckets;

    public MyHashMap() {
        buckets = new Node[size];

        for (int i = 0; i < size; i++) {
            buckets[i] = new Node(-1, -1);
        }
    }

    public void put(int key, int value) {

        int index = key % size;

        Node curr = buckets[index];

        while (curr.next != null) {

            if (curr.next.key == key) {
                curr.next.value = value;
                return;
            }

            curr = curr.next;
        }

        curr.next = new Node(key, value);
    }

    public int get(int key) {

        int index = key % size;

        Node curr = buckets[index].next;

        while (curr != null) {

            if (curr.key == key) {
                return curr.value;
            }

            curr = curr.next;
        }

        return -1;
    }

    public void remove(int key) {

        int index = key % size;

        Node curr = buckets[index];

        while (curr.next != null) {

            if (curr.next.key == key) {
                curr.next = curr.next.next;
                return;
            }

            curr = curr.next;
        }
    }
}