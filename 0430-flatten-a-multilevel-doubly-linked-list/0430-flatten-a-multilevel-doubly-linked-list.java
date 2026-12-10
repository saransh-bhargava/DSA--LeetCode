class Solution {
    public Node flatten(Node head) {
        if (head == null) return null;

        Stack<Node> stack = new Stack<>();
        Node curr = head;

        while (curr != null) {
            if (curr.child != null) {
                if (curr.next != null) stack.push(curr.next);
                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child = null;
            } else if (curr.next == null && !stack.isEmpty()) {
                Node nxt = stack.pop();
                curr.next = nxt;
                nxt.prev = curr;
            }
            curr = curr.next;
        }
        return head;
    }
}