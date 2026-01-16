/*
 * CS 330: Homework 6 (Applied) Java
 * Flartiton template file
 * Fall 2026
 */


public class Flartition {

    /*
     * 	mutates FlipMaster fm's packages from indices i to j-1, inclusive,
	    via .peek() and .flip() operations then returns index k such that:
		    - all packages' IDs from indices i to k-1 are less than p,
		    - all packages' IDs from indices k to j-1 are at least p;

		e.g., if k=j, then all IDs from indices i to j-1 are less than p and
		      if k=i, then all IDs from indices i to j-1 are at least p.
     */
    public int flartition(FlipMaster fm, int i, int j, int p) {
        if(j - i <= 1){
            if(j - i == 1 && f.peek < p ){
                return i + 1;
            }
            else{
                return i;
            }
        }

        mid = Math.floor((i + j) / 2);

        k1 = flartition(f, i, mid, p);
        k2 = flartition(f, mid, j, p);

        if (k1 < mid && mid < k2){
            f.flip(k1, k2);
        }
        
        return k1 + (k2 - mid);

    }

    public static void main(String[] args) {
        int[] L = new int[] { 4, 9, 330, 1, 2, 290, 8, 531 };
        FlipMaster fm = new FlipMaster(L);

        System.out.println(fm.toString());
        System.out.println(fm.isPartitioned(0,L.length,330));
        fm.flip(2, 7);
        System.out.println(fm.toString());
        System.out.println(fm.isPartitioned(0,L.length,330));
    }
}
