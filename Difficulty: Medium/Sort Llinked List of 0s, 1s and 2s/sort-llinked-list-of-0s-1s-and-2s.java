/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        Node zeroHead = new Node(-1);
        Node zeroTail = zeroHead;
        
        Node oneHead = new Node(-1);
        Node oneTail = oneHead;
        
        Node twoHead = new Node(-1);
        Node twoTail = twoHead;
        
        
        Node temp = head;
        
        while(temp != null) {
            if(temp.data == 0) {
                Node nodeinsert  = temp;
                temp = temp.next;
                zeroTail.next = nodeinsert;
                zeroTail = nodeinsert;
                
            }
            else if(temp.data == 1) {
                Node nodeinsert  = temp;
                temp = temp.next;
                oneTail.next = nodeinsert;
                oneTail = nodeinsert;
                
            }
            else if(temp.data == 2) {
                Node nodeinsert  = temp;
                temp = temp.next;
                twoTail.next = nodeinsert;
                twoTail = nodeinsert;
            }
        }
        
        zeroTail.next = (oneHead.next != null) ? oneHead.next: twoHead.next;
        oneTail.next = twoHead.next;
        twoTail.next = null;
        
        
        zeroHead = zeroHead.next;
        
        
        return zeroHead;
    } 
}