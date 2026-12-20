class Solution {
    public String simplifyPath(String path) {
        LinkedList<String> stack = new LinkedList<>();
        StringBuilder res = new StringBuilder();

        int i = 0;
        while (i < path.length()) {
            while (i < path.length() && path.charAt(i) == '/') {
                i++;
            }

            StringBuilder v = new StringBuilder();
            while (i < path.length() && path.charAt(i) != '/') {
                v.append(path.charAt(i));
                i++;
            }
            if (v.toString().equals(".")) continue;
            else if (v.toString().equals(".."))  { if (!stack.isEmpty()) stack.pop(); }
            else  { if (!v.isEmpty()) stack.push(v.toString()); }
        }

        while (!stack.isEmpty()) {
            res.append('/');
            res.append(stack.removeLast());
        }

        return res.length() == 0 ? "/" : res.toString();
    }
}