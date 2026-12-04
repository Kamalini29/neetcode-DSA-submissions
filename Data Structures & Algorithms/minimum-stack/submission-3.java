class MinStack {

    private Stack<Integer> stk;
    private Stack<Integer> minStack;

    public MinStack() {
        stk = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        stk.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            int min = Math.min(val, minStack.peek());
            minStack.push(min);
        }


    }
    
    public void pop() {
        minStack.pop();
        stk.pop();
    }
    
    public int top() {
        
        return stk.peek();
    }
    
    public int getMin() {
        
        
        return minStack.peek();
    }
}
