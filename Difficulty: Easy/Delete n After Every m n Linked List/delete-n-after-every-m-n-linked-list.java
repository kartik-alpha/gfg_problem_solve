/* Structure of Linked List Node
class Node
{
  int data;
  Node next;
  Node(int data)
  {
      this.data = data;
      this.next = null;
  }
}*/

class Solution {
    static void linkDelete(Node head, int n, int m) {
        Node prev = null;
        Node curr = head;
         
         while(curr != null) {
             
             for(int i = 1; i <= m && curr != null; i++) {
                 
                 prev = curr;
                 curr = curr.next;
             }
             
             while(curr == null) {
                 return;
             }
             
             for(int i = 1; i <= n && curr != null;i++) {
                 
                 curr = curr.next;
             } 
             
             prev.next = curr;

         } 
    } 
}