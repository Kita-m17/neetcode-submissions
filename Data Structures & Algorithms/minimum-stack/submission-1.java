class MinStack {

    Stack<Long> stack;
    long min;

    public MinStack() {
        stack = new Stack<>();
    }
    
    public void push(int val) {
        //check of the stack is empty
        if(stack.isEmpty()){
            //first element is the minimum - thus push 0
            stack.push(0L);
            min = val;
        }else{
            //stack is not empty - we push the distance to the minimum
            stack.push(val-min);

            //check if the value is the current value
            if(val<min){
                min = val;
            }
        }
    }
    
    public void pop() {
        long pop = stack.pop();

        //if entry is 0 or positive, then the removed value wasnt  minimum - so the minimum stays the same
        if(pop<0){
            //entry is negative - removed value is the current minimum - so restore previous one
            min = min-pop;
        }
    }
    
    public int top() {
        long top = stack.peek(); //remember this is the distance from the min

        //add the top val to the min to get the value
        if(top>0){
            return (int) (top+min);
        }else{
            //thats the min val
            return (int) (min);
        }
    }
    
    public int getMin() {
        return (int) min;
    }
}
