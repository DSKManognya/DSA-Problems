import java.util.*;
/*
LeetCode 1813 - Sentence Similarity III

Pattern:
Two Pointers | Prefix & Suffix Matching

Time Complexity: O(n + m)
Space Complexity: O(n + m)

Solved On: 29-06-2026
*/
class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String shorter = "";
        String longer = "";
        if(sentence1.length()>sentence2.length()){
            shorter = sentence2;
            longer = sentence1;
        }
        else{
            shorter = sentence1;
            longer = sentence2;
        }
        String [] shorta = shorter.split(" ");
        String [] longa = longer.split(" ");
        int i =0;
        int j =0;
        while(i<shorta.length && j<longa.length && shorta[i].equals(longa[j])){
            i++;
            j++;
        }
        int prefix =i;
        int x = shorta.length-1;
        int y = longa.length-1;
        while(x>=i && y>=j && shorta[x].equals(longa[y])){
            x--;
            y--;
        }
        int suffix = shorta.length-1-x;
        if( prefix+suffix>= shorta.length){
            return true;
        }
        else{
            return false;
        }

        
    }
}