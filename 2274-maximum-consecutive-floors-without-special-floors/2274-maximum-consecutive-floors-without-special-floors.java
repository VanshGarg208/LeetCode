class Solution {
    public int maxConsecutive(int bottom, int top, int[] special) {

        Arrays.sort(special);

        int max = 0;

        // Floors before the first special floor
        max = special[0] - bottom;

        // Floors between special floors
        for (int i = 1; i < special.length; i++) {
            int gap = special[i] - special[i - 1] - 1;
            max = Math.max(max, gap);
        }

        // Floors after the last special floor
        max = Math.max(max, top - special[special.length - 1]);

        return max;
    }
}