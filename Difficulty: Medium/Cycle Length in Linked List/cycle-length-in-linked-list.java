/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public int lengthOfLoop(Node head) {
        // code here
        int len = 1;
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(slow==fast){
                slow = head;
                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                cycle = true;
                break;
            }
        }
        fast = slow;
        fast = fast.next;
        if(cycle){
            while(fast!=slow){
                len++;
                fast = fast.next;
            }
        }
        else{
            len = 0;
        }
        return len;
    }
}