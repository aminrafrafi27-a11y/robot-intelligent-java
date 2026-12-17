package models;

import java.util.*;

public class AStarAlgorithm {
    private static class Node {
        int x, y, cost, heuristic;
        Node parent;

        Node(int x, int y, int cost, int heuristic, Node parent) {
            this.x = x;
            this.y = y;
            this.cost = cost;
            this.heuristic = heuristic;
            this.parent = parent;
        }
    }

    public static List<int[]> findPath(char[][] grid, int startX, int startY, int destX, int destY) {
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingInt(n -> n.cost + n.heuristic));
        Set<String> closedSet = new HashSet<>();
        Map<String, Integer> gCosts = new HashMap<>();

        openList.add(new Node(startX, startY, 0, heuristic(startX, startY, destX, destY), null));
        gCosts.put(startX + "," + startY, 0);

        while (!openList.isEmpty()) {
            Node current = openList.poll();
            String currentKey = current.x + "," + current.y;

            if (current.x == destX && current.y == destY) {
                return reconstructPath(current);
            }

            closedSet.add(currentKey);

            for (int[] dir : new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } }) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];
                String neighborKey = newX + "," + newY;

                if (!isValidMove(grid, newX, newY) || closedSet.contains(neighborKey)) {
                    continue;
                }

                int tentativeGCost = gCosts.get(currentKey) + 1;

                if (!gCosts.containsKey(neighborKey) || tentativeGCost < gCosts.get(neighborKey)) {
                    gCosts.put(neighborKey, tentativeGCost);
                    openList.add(new Node(newX, newY, tentativeGCost, heuristic(newX, newY, destX, destY), current));
                }
            }
        }

        return new ArrayList<>();
    }

    private static int heuristic(int x, int y, int destX, int destY) {
        return Math.abs(x - destX) + Math.abs(y - destY);
    }

    private static boolean isValidMove(char[][] grid, int x, int y) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] != 'X';
    }

    private static List<int[]> reconstructPath(Node destination) {
        List<int[]> path = new ArrayList<>();
        Node current = destination;
        while (current != null) {
            path.add(new int[] { current.x, current.y });
            current = current.parent;
        }
        Collections.reverse(path);
        return path;
    }
}