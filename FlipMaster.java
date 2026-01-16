
import java.util.*;

/*
 * FlipMaster
 * CS 330: Fall 2026
 * Author: Alex Steiger
 */

public class FlipMaster {

    private int[] ids;
    private int flipCount = 0;

    FlipMaster(int[] ids) {
        this.ids = Arrays.copyOf(ids, ids.length);
    }

    /*
     * returns ID of the i-th package
     */
    public int peek(int i) {
        return this.ids[i];
    }

    /*
     * reverses the sublist of packages from
     * indices i to j-1, inclusive.
     */
    public void flip(int i, int j) {
        flipCount += Math.max(1,j-i);

        if (i > j-1) return;

        for (int k = 0; k < (j-i)/2; k++) {
            int tmp = this.ids[i+k];
            this.ids[i+k] = this.ids[j-1-k];
            this.ids[j-1-k] = tmp;
        }
    }

    /*
     * return the package IDs of a FlipMaster
     *  for debugging purposes, e.g., for printing
     */
    public String toString() {
        return Arrays.toString(this.ids);
    }

    /*
     * returns the number of packages of a FlipMaster,
     *  for debugging purposes
     * Not present on the autograder
     */
    public int length() {
        return this.ids.length;
    }

    /*
     * helper function to verify if the packages from
     *  indices i to j-1, inclusive, are partitioned
     *  with respect to "pivot" p
     */
    public boolean isPartitioned(int i, int j, int p) {
        int lastSmaller = i-1;
        int firstAtLeast = j;

        for (int k = i; k < j; k++) {
            int x = this.ids[k];

            if (x < p && k > lastSmaller) {
                lastSmaller = k;
            }

            if (x >= p && k < firstAtLeast) {
                firstAtLeast = k;
            }
        }

        return firstAtLeast > lastSmaller;
    }

    public int getFlipCount() {
        return this.flipCount;
    }
}
