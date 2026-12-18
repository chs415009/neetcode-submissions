class Solution {
    public boolean isValid(String s) {
        Deque<Character> queue = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                queue.addLast(c);
            } else if (c == ')') {
                if (queue.isEmpty() || queue.getLast() != '(') return false;
                queue.removeLast();
            } else if (c == ']') {
                if (queue.isEmpty() || queue.getLast() != '[') return false;
                queue.removeLast();
            } else if (c == '}') {
                if (queue.isEmpty() || queue.getLast() != '{') return false;
                queue.removeLast();
            }
        }
        return queue.isEmpty();
    }
}