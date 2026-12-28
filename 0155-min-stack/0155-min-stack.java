class MinStack {

    Stack<Integer> stack, auxStack;

    public MinStack() {
        this.stack=new Stack<>();
        this.auxStack=new Stack<>();
    }
    
    public void push(int value) {
        this.stack.push(value);
        if(auxStack.isEmpty() || auxStack.peek()>value){
            this.auxStack.push(value);
        }
    }
    
    public void pop() {
        if(this.top()==this.getMin()){
            this.auxStack.pop();
        }
        this.stack.pop();
    }
    
    public int top() {
        return this.stack.peek();
    }
    
    public int getMin() {
        return this.auxStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */