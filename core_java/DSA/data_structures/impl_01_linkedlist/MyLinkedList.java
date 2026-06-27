package core_java.DSA.data_structures.impl_01_linkedlist;



public class MyLinkedList<K> {

    Node<K> head;
    int size;

    public void addAtFirst(K val) {

        Node<K> newNode = new Node<>(val);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void addAtLast(K val) {

        Node<K> newNode = new Node<>(val);
        if (head == null) {
            head = newNode;
        } else {
            Node<K> curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        size++;
    }

    public void deleteAtFirst() {
        if (head == null)
            return ;
        head=head.next;
        size--;
    }

    public void deleteAtLast() {
        if (head == null)
           return;
        if(head.next == null)
            head = null;
        else {
           Node<K> curr = head;
            while (curr.next.next != null) {
                curr = curr.next;
            }
            curr.next = null;
        }
        size--;
    }

    public void addAtIndex(int index, K val) {

        if (index < 0 || index > size)
            return;

        if (index == 0) {
            addAtFirst(val);
            return;
        }

        Node<K> curr = head;

        for (int i = 0; i < index - 1; i++)
            curr = curr.next;

        Node<K> newNode = new Node<>(val);
        newNode.next = curr.next;
        curr.next = newNode;

        size++;
    }

    public void deleteAtIndex(int index) {

        if (index < 0 || index>=size)
            return;

        if(index==0){
            deleteAtFirst();
            return;
        }
        Node<K> curr = head;
        for(int i =0;i<index-1;i++)
            curr= curr.next;

        curr.next=curr.next.next;
        size--;

    }

    public K get(int index){

        if(index<0 || index>=size)
            return null;

        Node<K> curr = head;
        for(int i =0;i<index;i++)
            curr=curr.next;

        return curr.val;
    }

    public int size(){
        return size;
    }

    public int CountNodes(){

        if(head==null)
            return 0;
        int cnt=0;
        Node<K> curr = head;
        while(curr!=null){
            cnt++;
            curr=curr.next;
        }
        return cnt;
    }

    public void print() {

        if (head == null)
            return;
        Node<K> curr = head;

        while (curr != null) {
            System.out.print(curr.val + "->");
            curr = curr.next;
        }
    }


}
