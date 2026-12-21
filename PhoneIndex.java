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

    private Entry[] buckets;
    private int count;

    public PhoneIndex() {
        this.buckets = new Entry[8];
        this.count = 0;
    }

    private int bucketIndex(String phone, int capacity) {
        return Math.floorMod(phone.hashCode(), capacity);
    }

    public void put(String phone, Contact contact) {
        int index = bucketIndex(phone, buckets.length);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        count++;

        if (count > buckets.length * 0.75) {
            resize();
        }
    }

    private void resize() {
        int oldCapacity = buckets.length;
        int newCapacity = oldCapacity * 2;
        Entry[] newBuckets = new Entry[newCapacity];

        for (Entry bucketHead : buckets) {
            Entry current = bucketHead;
            while (current != null) {
                Entry nextEntry = current.next;
                int newIndex = bucketIndex(current.phone, newCapacity);
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;
                current = nextEntry;
            }
        }

        buckets = newBuckets;
        System.out.println("Kapasite büyütüldü: " + oldCapacity + " -> " + newCapacity + " (kayıt: " + count + ")");
    }

    public Contact get(String phone) {
        int index = bucketIndex(phone, buckets.length);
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
        int index = bucketIndex(phone, buckets.length);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                count--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return count;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int index = 0; index < buckets.length; index++) {
            int bucketSize = 0;
            Entry current = buckets[index];
            while (current != null) {
                bucketSize++;
                current = current.next;
            }
            System.out.println("  Kova " + index + ": " + bucketSize + " kayıt");
        }
    }
}
