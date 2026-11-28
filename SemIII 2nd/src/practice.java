class practice{
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
        public static Node addfirst(Node head,int data){
            Node newnode = new Node(data);
            newnode.next = head;
            head = newnode;
            return head;
        }
        public static Node deletelast(Node head){
            if(head==null || head.next==null){
                return null;
            }
            Node temp = head;
            Node prev = null;
            while(temp.next !=null){
                prev = temp;
                temp = temp.next;
            }
            prev.next = null;
            return head;
        }
        public static Node addlast(Node head,int data){
            Node newNode = new Node(data);

            if(head==null || head.next==null){
                return null;
            }
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = newNode;
            return head;
        }

        public static Node deletefirst(Node head,int data){
            if(head==null){
                return null;
            }
            head = head.next;
            return head;
        }

        public static Node deletemid(int key,Node head){
            if(head == null){
                return null;
            }
            if(head.data == key){
                return head.next;
            }

            Node temp = head;
            Node prev = null;

            while(temp!=null || temp.data!=key){
                prev = temp;
                temp = temp.next;
            }
            if(temp==null){
                return head;
            }
            prev.next = temp.next;
            return head;
        }
    }
}