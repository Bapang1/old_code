
package com.hashMap;

class MyHashMap<K, V> {
    // Entry class to store key-value pairs
    static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    // Default capacity of the hash table
    private static final int INITIAL_CAPACITY = 16;
    // Load factor threshold to resize the table
    private static final float LOAD_FACTOR = 0.75f;
    // Array of entries (buckets)
    private Entry<K, V>[] buckets;
    // Current size of the HashMap
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = new Entry[INITIAL_CAPACITY];
        size = 0;
    }

    private int getBucketIndex(K key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode % buckets.length);
    }

    public void put(K key, V value) {
        int bucketIndex = getBucketIndex(key);
        Entry<K, V> newEntry = new Entry<>(key, value);

        if (buckets[bucketIndex] == null) {
            // No collision, directly place the entry
            buckets[bucketIndex] = newEntry;
        } else {
            // Collision handling using linked list chaining
            Entry<K, V> current = buckets[bucketIndex];
            Entry<K, V> previous = null;

            while (current != null) {
                if (current.key.equals(key)) {
                    current.value = value; // Update the value if key already exists
                    return;
                }
                previous = current;
                current = current.next;
            }

            // Insert the new entry at the end of the chain
            previous.next = newEntry;
        }

        size++;

        // Resize if the load factor exceeds the threshold
        if ((float) size / buckets.length > LOAD_FACTOR) {
            resize();
        }
    }

    public V get(K key) {
        int bucketIndex = getBucketIndex(key);
        Entry<K, V> current = buckets[bucketIndex];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        return null; // Key not found
    }

    public void remove(K key) {
        int bucketIndex = getBucketIndex(key);
        Entry<K, V> current = buckets[bucketIndex];
        Entry<K, V> previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    // Removing the first entry in the bucket
                    buckets[bucketIndex] = current.next;
                } else {
                    // Removing an entry in the middle or end of the chain
                    previous.next = current.next;
                }
                size--;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        // Double the size of the hash table
        Entry<K, V>[] newBuckets = new Entry[buckets.length * 2];

        for (Entry<K, V> entry : buckets) {
            while (entry != null) {
                int newBucketIndex = Math.abs(entry.key.hashCode() % newBuckets.length);

                Entry<K, V> nextEntry = entry.next;
                entry.next = newBuckets[newBucketIndex];
                newBuckets[newBucketIndex] = entry;

                entry = nextEntry;
            }
        }

        buckets = newBuckets;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

  }
