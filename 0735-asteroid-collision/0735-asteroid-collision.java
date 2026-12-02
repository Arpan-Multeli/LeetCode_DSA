class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int x : asteroids) {
            if (x > 0) {
                stack.push(x);
            } else {
                while (!stack.isEmpty() && stack.peek() > 0 && stack.peek() < -x) {
                    stack.pop();
                }
                if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(x);
                } else if (stack.peek() == -x) {
                    stack.pop();
                }

            }
        }
        int i = 0;
        int[] res = new int[stack.size()];
        for (int x : stack) {
            res[i++] = x;
        }
        return res;
    }
}