import java.util.*;

class courseSchedule1 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indeg = new int[numCourses];
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int preq = pair[1];
            adj.get(preq).add(course);
            indeg[course]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indeg[i] == 0) q.add(i);
        }

        int count = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            count++;
            for (int neighbor : adj.get(curr)) {
                indeg[neighbor]--;
                if (indeg[neighbor] == 0) q.add(neighbor);
            }
        }

        return count == numCourses;
    }

    public static void main(String[] args) {
         courseSchedule1 c1 = new courseSchedule1();
        
        // Test case 1
        int numCourses1 = 2;
        int[][] prerequisites1 = {{1, 0}};
        System.out.println("Can finish all courses (Test 1): " + c1.canFinish(numCourses1, prerequisites1));

        // Test case 2
        int numCourses2 = 2;
        int[][] prerequisites2 = {{1, 0}, {0, 1}};
        System.out.println("Can finish all courses (Test 2): " + c1.canFinish(numCourses2, prerequisites2));
    }
}
