class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // check if already fed by a bucket placed on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue; // already fed, nothing to do
                }
                // try placing a bucket to the right first (greedy preference,
                // since it can potentially also feed a future hamster)
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                } else {
                    return -1; // no valid spot to feed this hamster
                }
            }
        }

        return count;
    }
}