import java.util.*;

class Node{
    int index;
    int parent;
    char letter;
    Node(int i, int p, char c){
        index = i;
        parent = p;
        letter = c;
    }
}


class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        Node[] nodes = new Node[n];

        // Create nodes array
        for (int i=0; i<n; i++){
            Node temp = new Node(i, parent[i], s.charAt(i));
            nodes[i] = temp;
        }
        Arrays.sort(nodes, Comparator.comparingInt(node -> node.parent));

        // Traverse the array to get the final parents array
        int[] finalParents = new int[n];
        int[][] occ = new int[n][26];
        for (int i=0; i<n; i++) Arrays.fill(occ[i], -1);

        // Traverse actual logic
        finalParents[0] = -1;
        occ[0][nodes[0].letter - 'a'] = 0;
        for (int i=1; i<n; i++){
            Node node = nodes[i];
            int[] parentOcc = occ[node.parent].clone();
            if (parentOcc[node.letter - 'a']!=-1){
                finalParents[node.index] = parentOcc[node.letter - 'a'];
            }else{
                finalParents[node.index] = node.parent;
            }
            parentOcc[node.letter - 'a'] = node.index;
            occ[node.index] = parentOcc;
        }

        int[] res = new int[n];
        Arrays.fill(res, 1);
        for (int i=1; i<n; i++){
            res[finalParents[i]] += res[i];
        }
        return res;
    }
}