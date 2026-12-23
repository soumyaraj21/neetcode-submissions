

class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        boolean[][] isPrerequisite = new boolean[numCourses][numCourses];
        for (int[] pre : prerequisites) {
            int a = pre[0];
            int b = pre[1];
            isPrerequisite[a][b] = true;
        }
        for (int k = 0; k < numCourses; k++) {
            for (int i = 0; i < numCourses; i++) {
                for (int j = 0; j < numCourses; j++) {
                    if (isPrerequisite[i][k] && isPrerequisite[k][j]) {
                        isPrerequisite[i][j] = true;
                    }
                }
            }
        }
        List<Boolean> answer = new ArrayList<>();
        for (int[] query : queries) {
            int u = query[0];
            int v = query[1];
            answer.add(isPrerequisite[u][v]);
        }
        return answer;
    }
}
