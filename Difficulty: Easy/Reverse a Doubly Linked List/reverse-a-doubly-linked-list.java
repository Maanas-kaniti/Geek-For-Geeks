/* Structure of Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution {
    public Node reverse(Node head) {
        // code here
        Node curr = head;
        Node curr1 = head;
        // System.out.println(curr.data);
        int len = 0;
        while(curr1.next != null){
            curr1 = curr1.next;
            len++;
        }
        len = len/2+1;
        int c = 0;
        while(c!=len){
            int temp = curr.data;
            curr.data = curr1.data;
            curr1.data = temp;
            curr1 = curr1.prev;
            curr = curr.next;
            c++;
        }
        return head;
    }
}