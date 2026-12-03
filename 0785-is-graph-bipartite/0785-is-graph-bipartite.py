class Solution:
    def isBipartite(self, graph: list[list[int]]) -> bool:

        n = len(graph)

        colour = [-1]*n

        for i in range(n):

            if colour[i] == -1:

                q = deque()

                colour[i] = 0
                q.append(i)

                while q:

                    node = q.popleft()
                    for nei in graph[node]:

                        if colour[nei] == -1:
                            colour[nei] = 1-colour[node]
                            q.append(nei)
                    
                        elif colour[nei] == colour[node]:
                            return False
        return True

        