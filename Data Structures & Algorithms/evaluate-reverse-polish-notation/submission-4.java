class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stk = new ArrayDeque<>();
        for (String token : tokens){
            switch(token){
                case "+":
                    stk.push(stk.pop()+stk.pop());
                    break;
                case "-":
                    int b = stk.pop();
                    int a = stk.pop();
                    stk.push(a - b);
                    break;
                case "*":
                    stk.push(stk.pop()*stk.pop());
                    break;
                case "/":{
                    int c = stk.pop();
                    int d = stk.pop();
                    stk.push(d / c);
                    break;
                }
                default:
                    stk.push(Integer.parseInt(token));
                    break;
            }

        }

        return stk.pop();
    }
}
