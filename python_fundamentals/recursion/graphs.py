from queue import Queue

class Graphs():
    def __init__(self, directed=True):
        self.graph = dict()
        self.directed = directed

    def add_element(self, node):
        self.graph[node] = []
    
    def add_edge(self, node1, node2):
        self.graph[node1].append(node2)
        if (not self.directed):
            self.graph[node2].append(node1)
        
    def remove_edge(self, node1, node2):
        self.graph[node1].remove(node2)
        if (not self.directed):
            self.graph[node2].remove(node1)

    def find_reachable_nodes(self, node):
        returnArr = []
        to_visit = Queue()
        visited_nodes = [node]
        returnArr += self.graph[node]
        for i in range(len(returnArr)):
            if (returnArr[i] not in visited_nodes):
                to_visit.enqueue(returnArr[i])
        nextNode = to_visit.dequeue()
        while (nextNode != None):
            returnArr += self.graph[nextNode]
            for i in range(len(self.graph[nextNode])):
                if (self.graph[nextNode][i] not in visited_nodes):
                    to_visit.enqueue(self.graph[nextNode][i])
            nextNode = to_visit.dequeue()

        print(returnArr)
        print(to_visit)

    def __str__(self):
        return f"{self.graph}"
    
    
graph = Graphs()
graph.add_element(2)
graph.add_element(4)
graph.add_edge(2, 4)
print(graph)
graph.remove_edge(2, 4)
print(graph)

print()

g = {
   'A': ['B', 'C'],
   'B': ['D', 'E'],
   'C': ['E'],
   'D': ['F', 'H'],
   'E': ['G', 'H'],
   'F': [],
   'G': [],
   'H': []
}
graph = Graphs(False)
graph.graph = g
print(graph)
graph.find_reachable_nodes("A")


#remove duplicates from the list
#in find_reachable_nodes, change the code to not repeat