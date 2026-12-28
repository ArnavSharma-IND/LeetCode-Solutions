class MinStack:

    def __init__(self):
        self.stack = []      # each entry: (value, min of everything up to and including it)

    def push(self, value: int) -> None:
        if self.stack:
            curr_min = min(value, self.stack[-1][1])
        else:
            curr_min = value
        self.stack.append((value, curr_min))

    def pop(self) -> None:
        self.stack.pop()

    def top(self) -> int:
        return self.stack[-1][0]     # peek, don't pop

    def getMin(self) -> int:
        return self.stack[-1][1]


# Your MinStack object will be instantiated and called as such:
# obj = MinStack()
# obj.push(value)
# obj.pop()
# param_3 = obj.top()
# param_4 = obj.getMin()