
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg = 0;
        double maxavg = Double.NEGATIVE_INFINITY;
        int i = 0;
        int j = 0;
        int sum = 0;

        while (j < k) {
            sum += nums[j];
            j++;
        }

        maxavg = (double) sum / k;

        while (j < nums.length) {
            sum -= nums[i];
            sum += nums[j];

            i++;
            j++;

            avg = (double) sum / k;

            if (avg > maxavg) {
                maxavg = avg;
            }
        }

        return maxavg;
    }
}
