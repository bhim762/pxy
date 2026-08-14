import java.util.*;
// find the nth node from the end  of linked list
public class nthNodeFromEnd {
    public static Node nthNode(Node head,int n){
        int size=0;
        Node temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        int m=size-n+1;
        temp = head;
        // nth node from start
        for (int i=1; i<=m-1; i++){
            temp = temp.next;
        }
        return temp;
    }
    public static Node nthNode2(Node head , int n){
        Node slow= head;
           Node fast = head;
           for (int i=1; i<=n; i++){
               fast = fast.next;
           }
           while (fast!=null){
               slow=slow.next;
               fast= fast.next;
           }
           return slow;
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(100);
        Node b=new Node(200);
        Node c=new Node(300);
        Node d=new Node(400);
        Node e=new Node(500);
        Node f=new Node(600);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        Node q=nthNode2(a,4);
        Node temp=nthNode(a,3);
        System.out.println(q.data);



    }
}
