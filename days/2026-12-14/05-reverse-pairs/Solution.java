class Solution {
    int[] tmp;
    public int reversePairs(int[] nums) {
        tmp = new int[nums.length];
        return sort(nums, 0, nums.length - 1);
    }
    int sort(int[] a, int l, int r) {
        if (l >= r) return 0;
        int mid = (l + r) / 2;
        int cnt = sort(a, l, mid) + sort(a, mid + 1, r);
        int j = mid + 1;
        for (int i = l; i <= mid; i++) {
            while (j <= r && (long) a[i] > 2L * a[j]) j++;
            cnt += j - (mid + 1);
        }
        int i = l, k = l;
        j = mid + 1;
        while (i <= mid && j <= r) {
            if (a[i] <= a[j]) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= r) tmp[k++] = a[j++];
        for (k = l; k <= r; k++) a[k] = tmp[k];
        return cnt;
    }
}
