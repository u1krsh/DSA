class Solution {
    public int minGenerations(int[][] points, int[] target) {
        Set<Integer> seen = new HashSet<>();
        List<int[]> list = new ArrayList<>();

        for (int[] p : points) {
            seen.add(key(p[0], p[1], p[2]));
            list.add(p);
        }

        int goal = key(target[0], target[1], target[2]);
        int generation = 0;

        while (!seen.contains(goal)) {
            List<int[]> made = new ArrayList<>();

            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    int[] a = list.get(i), b = list.get(j);
                    int x = (a[0] + b[0]) / 2;
                    int y = (a[1] + b[1]) / 2;
                    int z = (a[2] + b[2]) / 2;

                    if (seen.add(key(x, y, z))) {
                        made.add(new int[]{x, y, z});
                    }
                }
            }

            if (made.isEmpty()) return -1;

            list.addAll(made);
            generation++;
        }
        return generation;
    }

    private int key(int x, int y, int z) {
        return x * 49 + y * 7 + z;
    }
}