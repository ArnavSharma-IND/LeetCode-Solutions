
class MinStack:

    def __init__(self):
        self.stack = []
        self.auxStack = []

    def push(self, val: int) -> None:
        self.stack.append(val)

        if not self.auxStack or self.auxStack[-1] >= val:
            self.auxStack.append(val)

    def pop(self) -> None:
        if self.stack[-1] == self.auxStack[-1]:
            self.auxStack.pop()

        self.stack.pop()

    def top(self) -> int:
        return self.stack[-1]

    def getMin(self) -> int:
        return self.auxStack[-1]
