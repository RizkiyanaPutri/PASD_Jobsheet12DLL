public class DoubleLinkedList21 {
    Node21 head;
    Node21 tail;

    public DoubleLinkedList21() {
        head = null;
        tail = null;
    }

    boolean isEmpty() {
        return head == null;
    }

    void addFirst(Mahasiswa21 data) {
        Node21 newNode = new Node21(null, data, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    void addLast(Mahasiswa21 data) {
        Node21 newNode = new Node21(null, data, null);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    void insertAfter(String keyNim, Mahasiswa21 data) {
        Node21 current = head;
        while (current != null) {
            if (current.data.nim.equals(keyNim)) {
                if (current == tail) {
                    addLast(data);
                } else {
                    Node21 newNode =
                            new Node21(current, data, current.next);
                    current.next.prev = newNode;
                    current.next = newNode;
                }
                System.out.println("Data berhasil disisipkan");
                return;
            }
            current = current.next;
        }
        System.out.println("Data NIM tidak ditemukan");
    }

    void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked List kosong");
        } else if (head == tail) {
            System.out.println("Data yang dihapus:");
            head.data.tampil();
            head = tail = null;
        } else {
            System.out.println("Data yang dihapus:");
            head.data.tampil();
            head = head.next;
            head.prev = null;
        }
    }

    void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked List kosong");
        } else if (head == tail) {
            System.out.println("Data yang dihapus:");
            tail.data.tampil();
            head = tail = null;
        } else {
            System.out.println("Data yang dihapus:");
            tail.data.tampil();
            tail = tail.prev;
            tail.next = null;
        }
    }

    void print() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong");
        } else {
            Node21 temp = head;
            while (temp != null) {
                temp.data.tampil();
                temp = temp.next;
            }
        }
    }

    void printReverse() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong");
        } else {
            Node21 temp = tail;
            while (temp != null) {
                temp.data.tampil();
                temp = temp.prev;
            }
        }
    }
}