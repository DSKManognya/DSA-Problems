import java.util.*;

    /*
LeetCode 763 - Partition Labels

Pattern:
Greedy | Preprocessing | Last Occurrence

Time Complexity: O(n)
Space Complexity: O(1)

Solved On: 28-06-2026
*/
class Solution {
    public List<Integer> partitionLabels(String s) {
        int lastIndex[] = new int[26];
        for(int i =0;i<s.length();i++){
            //int index = s.lastIndexOf(s.charAt(i));
            lastIndex[s.charAt(i)-'a'] = i;
        }
        ArrayList<Integer> partSizes = new ArrayList<>();
        int partStart = 0;
        int partEnd = 0;
        for(int i =0;i<s.length();i++){
            partEnd = Math.max(partEnd,lastIndex[s.charAt(i)-'a']);
            if(i==partEnd){
                int size = partEnd - partStart+1;
                partSizes.add(size);
                partStart = partEnd+1;
            }
        }
        return partSizes;
    }
}    

