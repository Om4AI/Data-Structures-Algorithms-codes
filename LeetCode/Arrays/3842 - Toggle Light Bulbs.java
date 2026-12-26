import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        int[] arr = new int[101];
        for (int i=0; i<bulbs.size(); i++){
            int status = arr[bulbs.get(i)];
            arr[bulbs.get(i)] = 1-arr[bulbs.get(i)];
        }

        List<Integer> res = new ArrayList<>();
        for (int i=0; i<101; i++){
            if (arr[i]==1) res.add(i);
        }
        return res;
    }
}

