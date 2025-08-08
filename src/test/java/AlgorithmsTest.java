import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    @Test
    void binarySearchTest() {
        assertEquals(4, Algorithms.binarySearch(new int[]{-1,0,3,5,9,12}, 9));
    }

    @Test
    void testPalindrome() {
        assertFalse(Algorithms.isPalindrome(6016));
        assertTrue(Algorithms.isPalindrome(0));
        assertTrue(Algorithms.isPalindrome(1221));
        assertFalse(Algorithms.isPalindrome(-121));
    }

    @Test
    void testValidParentheses() {
        assertTrue(Algorithms.isValidParentheses("()"));
        assertTrue(Algorithms.isValidParentheses("([])"));
        assertFalse(Algorithms.isValidParentheses("(]"));
    }

//    @Test
//    void testRemoveElement() {
//        assertEquals(3, Algorithms.removeElement(new int[]{3,2,2,3}, 1));
//        int[] a = {3,2,2,3};
//        int k = Algorithms.removeElement(a, 3);
//        assertEquals(2, k);
//        assertArrayEquals(new int[]{2,2,2,3}, a); // first k elems are 2,2 (rest don't matter)
//    }

    @Test
    void testStrStr() {
        assertEquals(0, Algorithms.strStr("sadbutsad", "sad"));
        assertEquals(-1, Algorithms.strStr("leetcode", "leeto"));
    }

    @Test
    void testRemoveDuplicates() {
        assertEquals(5, Algorithms.removeDuplicates(new int[]{0,1,1,1,2,2,3,3,4}));
    }

    @Test
    void testUniqueValues() {
        String[] input = {"Apple", "banana", "APPLE", "Banana", "orange", "  Orange "};
        Set<String> set = Set.of(Algorithms.uniqueValues(input));
        assertEquals(Set.of("apple","banana","orange"), set);
    }

    @Test
    void testWordBreak() {
        assertTrue(Algorithms.wordBreak("applepenapple", Arrays.asList("apple","pen")));
        assertFalse(Algorithms.wordBreak("catsandog", Arrays.asList("cats","dog","sand","and","cat")));
    }

    @Test
    void testContainsNearbyDuplicate() {
        assertFalse(Algorithms.containsNearbyDuplicate(new int[]{1,2,3,1,2,3}, 2));
        assertTrue(Algorithms.containsNearbyDuplicate(new int[]{1,0,1,1}, 1));
    }

    @Test
    void testIntersectionTwo() {
        assertArrayEquals(new int[]{2,2}, Algorithms.intersectionTwo(new int[]{1,2,2,3}, new int[]{2,2}));
    }

    @Test
    void testThirdMax() {
        assertEquals(3, Algorithms.thirdMax(new int[]{2,3}));
        assertEquals(1, Algorithms.thirdMax(new int[]{3,2,1}));
        assertEquals(2, Algorithms.thirdMax(new int[]{1,2}));
    }

    @Test
    void testGenerateAndGetRow() {
        assertEquals(List.of(1), Algorithms.getRow(0));
        assertEquals(List.of(1,4,6,4,1), Algorithms.getRow(4));
        assertEquals(List.of(List.of(1), List.of(1,1), List.of(1,2,1), List.of(1,3,3,1), List.of(1,4,6,4,1)), Algorithms.generate(5));
    }

    @Test
    void testFindDisappearedNumbers() {
        assertEquals(List.of(5,6), Algorithms.findDisappearedNumbers(new int[]{4,3,2,7,8,2,3,1}));
    }

    @Test
    void testMoveZeroes() {
        int[] a = {0,1,0,3,12};
        Algorithms.moveZeroes(a);
        assertArrayEquals(new int[]{1,3,12,0,0}, a);
    }

    @Test
    void testFindContentChildren() {
        assertEquals(2, Algorithms.findContentChildren(new int[]{1,2}, new int[]{1,2,3}));
    }

    @Test
    void testIslandPerimeter() {
        int[][] grid = {
                {0,1,0,0},
                {1,1,1,0},
                {0,1,0,0},
                {1,1,0,0}
        };
        assertEquals(16, Algorithms.islandPerimeter(grid));
    }

    @Test
    void testFindMaxConsecutiveOnes() {
        assertEquals(3, Algorithms.findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
    }

//    @Test
//    void testFindPoisonedDuration() {
//        assertEquals(5, Algorithms.findPoisonedDuration(new int[]{1,2,4,5}, 2));
//    }

    @Test
    void testFindWords() {
        assertArrayEquals(new String[]{"Alaska"}, Algorithms.findWords(new String[]{"Alaska", "Dadq"}));
    }

    @Test
    void testArrayPairSum() {
        assertEquals(9, Algorithms.arrayPairSum(new int[]{6,2,6,5,1,2}));
    }

    @Test
    void testSubSeqWord() {
        assertEquals(2, Algorithms.subSeqWord("dsahjpjauf", new String[]{"ahjpjau","ja","ahbwzgqnuk","tnmlanowax"}));
    }

    @Test
    void testIsIsomorphic() {
        assertFalse(Algorithms.isIsomorphic("badc","baba"));
        assertTrue(Algorithms.isIsomorphic("egg","add"));
    }

    @Test
    void testIsAnagram() {
        assertFalse(Algorithms.isAnagram("rat","car"));
        assertTrue(Algorithms.isAnagram("anagram","nagaram"));
    }

    @Test
    void testBinaryTreePaths() {
        Integer[] input = {1, 2, 3, null, 5};
        Algorithms.TreeNode root = Algorithms.TreeNode.buildTree(input);
        List<String> paths = Algorithms.binaryTreePaths(root);
        assertEquals(Set.of("1->2->5","1->3"), Set.copyOf(paths));
    }

    @Test
    void testReverseString() {
        char[] a = {'h','e','l','l','o'};
        Algorithms.reverseString(a);
        assertArrayEquals(new char[]{'o','l','l','e','h'}, a);
    }

    @Test
    void testCanConstruct() {
        assertTrue(Algorithms.canConstruct("aa","aab"));
        assertFalse(Algorithms.canConstruct("aa","ab"));
    }

    @Test
    void testFirstUniqChar() {
        assertEquals(0, Algorithms.firstUniqChar("leetcode"));
        assertEquals(2, Algorithms.firstUniqChar("loveleetcode"));
        assertEquals(-1, Algorithms.firstUniqChar("aabb"));
    }

    @Test
    void testMergeAlternately() {
        assertEquals("apbqrs", Algorithms.mergeAlternately("ab","pqrs"));
    }

    @Test
    void testGcdOfStrings() {
        assertEquals("ABC", Algorithms.gcdOfStrings("ABCABC","ABC"));
        assertEquals("", Algorithms.gcdOfStrings("ABAB","ABBA"));
    }

    @Test
    void testKidsWithCandies() {
        List<Boolean> res = Algorithms.kidsWithCandies(new int[]{2,3,5,1,3}, 3);
        assertEquals(List.of(true, true, true, false, true), res);
    }

    @Test
    void testReverseVowels() {
        assertEquals("AceCreIm", Algorithms.reverseVowels("IceCreAm"));
    }

    @Test
    void testReverseWords() {
        assertEquals("world hello", Algorithms.reverseWords("  hello world"));
    }

    @Test
    void testMaximumProduct() {
        assertEquals(24, Algorithms.maximumProduct(new int[]{1,2,3,4}));
    }

    @Test
    void testFindErrorNums() {
        assertArrayEquals(new int[]{2,3}, Algorithms.findErrorNums(new int[]{1,2,2,4}));
    }

    @Test
    void testCheckPossibility() {
        assertFalse(Algorithms.checkPossibility(new int[]{4,2,1}));
        assertFalse(Algorithms.checkPossibility(new int[]{3,4,2,3}));
        assertTrue(Algorithms.checkPossibility(new int[]{-1,4,2,3}));
        assertTrue(Algorithms.checkPossibility(new int[]{5,7,1,8}));
    }

    @Test
    void testCalPoints() {
        assertEquals(30, Algorithms.calPoints(new String[]{"5","2","C","D","+"}));
    }

    @Test
    void testGetImportance() {
        assertEquals(11, Algorithms.getImportance(
                List.of(
                        new Algorithms.Employee(1,5, List.of(2,3)),
                        new Algorithms.Employee(2,3, List.of()),
                        new Algorithms.Employee(3,3, List.of())
                ), 1
        ));
        assertEquals(-3, Algorithms.getImportance(
                List.of(
                        new Algorithms.Employee(1,2, List.of(5)),
                        new Algorithms.Employee(5,-3, List.of())
                ), 5
        ));
        assertEquals(13, Algorithms.getImportance(
                List.of(
                        new Algorithms.Employee(1,5, List.of(2,3)),
                        new Algorithms.Employee(2,3, List.of(4)),
                        new Algorithms.Employee(3,4, List.of()),
                        new Algorithms.Employee(4,1, List.of())
                ), 1
        ));
    }

    @Test
    void testFindShortestSubArray() {
        assertEquals(2, Algorithms.findShortestSubArray(new int[]{1,2,2,3,1}));
        assertEquals(6, Algorithms.findShortestSubArray(new int[]{1,2,2,3,1,4,2}));
    }

    @Test
    void testCanPartitionKSubsets() {
        assertTrue(Algorithms.canPartitionKSubsets(new int[]{4,3,2,3,5,2,1}, 4));
        assertFalse(Algorithms.canPartitionKSubsets(new int[]{1,2,3,4}, 3));
    }

    @Test
    void testBinarySearch() {
        assertEquals(4, Algorithms.binarySearch(new int[]{-1,0,3,5,9,12}, 9));
        assertEquals(-1, Algorithms.binarySearch(new int[]{-1,0,3,5,9,12}, 2));
    }
}
