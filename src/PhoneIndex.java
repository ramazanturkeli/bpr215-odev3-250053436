public class PhoneIndex {
    private static class Entry {
        String phone;
        Contact contact;
        Entry next;

        Entry(String phone, Contact contact, Entry next) {
            this.phone = phone;
            this.contact = contact;
            this.next = next;
        }
    }

    private static final int INITIAL_CAPACITY = 8;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    private Entry[] buckets;
    private int entryCount;

    public PhoneIndex() {
        this.buckets = new Entry[INITIAL_CAPACITY];
        this.entryCount = 0;
    }

    private int bucketIndex(String phoneNumber) {
        return Math.floorMod(phoneNumber.hashCode(), buckets.length);
    }

    public void put(String phone, Contact contact) {
        if (phone == null || contact == null) {
            return;
        }

        int index = bucketIndex(phone);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        entryCount++;

        if ((double) entryCount / buckets.length > LOAD_FACTOR_THRESHOLD) {
            resizeBuckets();
        }
    }

    private void resizeBuckets() {
        int oldCapacity = buckets.length;
        int newCapacity = oldCapacity * 2;
        Entry[] newBuckets = new Entry[newCapacity];

        for (int i = 0; i < oldCapacity; i++) {
            Entry current = buckets[i];
            while (current != null) {
                Entry nextEntry = current.next;
                int newIndex = Math.floorMod(current.phone.hashCode(), newCapacity);
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;
                current = nextEntry;
            }
        }

        buckets = newBuckets;
        System.out.println("PhoneIndex kapasitesi " + oldCapacity + " -> " + newCapacity + " olarak guncellendi.");
    }

    public Contact get(String phone) {
        if (phone == null) {
            return null;
        }
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                return current.contact;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String phone) {
        if (phone == null) {
            return false;
        }
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                entryCount--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return entryCount;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int i = 0; i < buckets.length; i++) {
            int countInBucket = 0;
            Entry current = buckets[i];
            while (current != null) {
                countInBucket++;
                current = current.next;
            }
            System.out.println("Kova " + i + ": " + countInBucket + " kayit");
        }
    }
}