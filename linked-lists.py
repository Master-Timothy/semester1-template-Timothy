class Node:
    def __init__(self, value, next_node=None):
        self.value = value
        self.next = next_node

head = Node("head")
head.next = Node("body1")
head.next.next = Node("body2")
head.next.next.next = Node("tail")

current = head

while current is not None:
    print(current.value)
    current = current.next

