import java.util.*;

public class Algorithms {

    public static void main(String[] args) {

    }



    public static int binarySearch(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + ((hi - lo) / 2);
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int x : nums) sum += x;
        if (k <= 0 || sum % k != 0) return false;
        int target = sum / k;

        Arrays.sort(nums);
        if (nums[nums.length - 1] > target) return false;

        // descending for better pruning
        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
            int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
        }

        boolean[] used = new boolean[nums.length];
        return canPartitionDfs(nums, k, 0, 0, target, used);
    }

    private static boolean canPartitionDfs(int[] nums, int bucketsLeft, int start, int curr, int target, boolean[] used) {
        if (bucketsLeft == 1) return true;
        if (curr == target) return canPartitionDfs(nums, bucketsLeft - 1, 0, 0, target, used);

        int prev = -1;
        for (int i = start; i < nums.length; i++) {
            if (used[i] || nums[i] == prev) continue;
            if (curr + nums[i] > target) continue;

            used[i] = true;
            if (canPartitionDfs(nums, bucketsLeft, i + 1, curr + nums[i], target, used)) return true;
            used[i] = false;

            prev = nums[i];
            if (curr == 0) break; // key prune
        }
        return false;
    }

    public static int findShortestSubArray(int[] nums) {
        Map<Integer, IndexRange> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            IndexRange r = map.get(x);
            if (r == null) { r = new IndexRange(); r.start = i; }
            r.end = i;
            r.count++;
            map.put(x, r);
        }
        int degree = 0;
        for (IndexRange r : map.values()) degree = Math.max(degree, r.count);

        int ans = nums.length;
        for (IndexRange r : map.values()) {
            if (r.count == degree) ans = Math.min(ans, r.end - r.start + 1);
        }
        return ans;
    }

    public static class IndexRange {
        public int start = -1, end = -1, count = 0;
    }

    // Employee importance
    public static class Employee {
        public int id;
        public int importance;
        public List<Integer> subordinates;

        public Employee(int id, int importance, List<Integer> subordinates) {
            this.id = id;
            this.importance = importance;
            this.subordinates = subordinates;
        }
    }

    private static int indirectSubs(HashMap<Integer, Employee> map, Employee e) {
        int sum = 0;
        for (int subId : e.subordinates) {
            Employee sub = map.get(subId);
            sum += sub.importance;
            sum += indirectSubs(map, sub);
        }
        return sum;
    }

    public static int getImportance(List<Employee> employees, int id) {
        HashMap<Integer, Employee> map = new HashMap<>();
        for (Employee e : employees) map.put(e.id, e);
        Employee e = map.get(id);
        return e.importance + indirectSubs(map, e);
    }

    public static int calPoints(String[] ops) {
        Deque<Integer> stack = new ArrayDeque<>();
        if (ops.length == 0) return 0;
        if (ops.length == 1) {
            try { return Integer.parseInt(ops[0]); }
            catch (NumberFormatException e) { return 0; }
        }
        for (String op : ops) {
            switch (op) {
                case "C": stack.pop(); break;
                case "D": if (!stack.isEmpty()) stack.push(stack.peek() * 2); break;
                case "+":
                    Iterator<Integer> it = stack.iterator();
                    int sum = 0;
                    if (it.hasNext()) sum += it.next();
                    if (it.hasNext()) sum += it.next();
                    stack.push(sum);
                    break;
                default: stack.push(Integer.parseInt(op));
            }
        }
        int sum = 0;
        while (!stack.isEmpty()) sum += stack.pop();
        return sum;
    }

    public static boolean checkPossibility(int[] nums) {
        boolean canModify = true;
        int n = nums.length;
        int modifiedNum = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (!canModify && nums[i] < modifiedNum) return false;
            if (i + 1 < n && nums[i] > nums[i + 1]) {
                if (!canModify) return false;
                if (i - 1 >= 0 && nums[i - 1] > nums[i + 1]) {
                    modifiedNum = nums[i];
                    canModify = false;
                    i++;
                } else {
                    canModify = false;
                    modifiedNum = nums[i + 1];
                }
            }
        }
        return true;
    }

    public static int[] findErrorNums(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int duplicate = 0, actualSum = 0;
        for (int num : nums) {
            if (!seen.add(num)) duplicate = num;
            actualSum += num;
        }
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int missing = expectedSum - (actualSum - duplicate);
        return new int[]{duplicate, missing};
    }

    public static double findMaxAverage(int[] nums, int k) {
        double sum = 0;
        int i = 0;
        for (; i < k; i++) sum += nums[i];
        double maxSum = sum;
        for (; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            if (sum > maxSum) maxSum = sum;
        }
        return maxSum / k;
    }

    public static int maximumProduct(int[] nums) {
        int n = nums.length;
        if (n < 3) return -1;
        Arrays.sort(nums);
        return Math.max(nums[n - 3] * nums[n - 2] * nums[n - 1], nums[0] * nums[1] * nums[n - 1]);
    }

    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        for (int i = 0, j = words.length - 1; i < j; i++, j--) {
            String t = words[i]; words[i] = words[j]; words[j] = t;
        }
        return String.join(" ", words);
    }

    public static String reverseVowels(String s) {
        Set<Character> vowels = new HashSet<>(Arrays.asList(
                'a','e','i','o','u','A','E','I','O','U'
        ));
        StringBuilder sb = new StringBuilder(s);
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (vowels.contains(sb.charAt(i))) {
                while (i < j) {
                    if (vowels.contains(sb.charAt(j))) {
                        char t = sb.charAt(i);
                        sb.setCharAt(i, sb.charAt(j));
                        sb.setCharAt(j, t);
                        j--;
                        break;
                    }
                    j--;
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Integer.MIN_VALUE;
        for (int num : candies) max = Math.max(max, num);
        List<Boolean> res = new ArrayList<>(candies.length);
        for (int num : candies) res.add(num + extraCandies >= max);
        return res;
    }

    public static String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) return "";
        int len = gcd(str1.length(), str2.length());
        return str1.substring(0, len);
    }

    private static int gcd(int a, int b) {
        while (b != 0) { int t = b; b = a % b; a = t; }
        return a;
    }

    public static String mergeAlternately(String w1, String w2) {
        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0;
        while (i < w1.length() && j < w2.length()) {
            sb.append(w1.charAt(i++));
            sb.append(w2.charAt(j++));
        }
        while (i < w1.length()) sb.append(w1.charAt(i++));
        while (j < w2.length()) sb.append(w2.charAt(j++));
        return sb.toString();
    }

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n <= 0) return true;
        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0) {
                int left = (i == 0) ? 0 : flowerbed[i - 1];
                int right = (i == flowerbed.length - 1) ? 0 : flowerbed[i + 1];
                if (left == 0 && right == 0) {
                    flowerbed[i] = 1;
                    if (--n == 0) return true;
                }
            }
        }
        return n <= 0;
    }

    public static int firstUniqChar(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        for (int i = 0; i < s.length(); i++) if (count[s.charAt(i) - 'a'] == 1) return i;
        return -1;
    }

    public static boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> stock = new HashMap<>();
        for (char c : magazine.toCharArray()) stock.put(c, stock.getOrDefault(c, 0) + 1);
        for (char c : ransomNote.toCharArray()) {
            Integer left = stock.get(c);
            if (left == null || left == 0) return false;
            stock.put(c, left - 1);
        }
        return true;
    }

    public static void reverseString(char[] s) {
        int i = 0, j = s.length - 1;
        while (i < j) {
            char t = s[i]; s[i] = s[j]; s[j] = t;
            i++; j--;
        }
    }

    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        dfsTree(root, "", paths);
        return paths;
    }

    private static void dfsTree(TreeNode node, String path, List<String> paths) {
        if (node == null) return;
        path += node.val;
        if (node.left == null && node.right == null) paths.add(path);
        else {
            dfsTree(node.left, path + "->", paths);
            dfsTree(node.right, path + "->", paths);
        }
    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> m = new HashMap<>();
        for (char c : s.toCharArray()) m.put(c, m.getOrDefault(c, 0) + 1);
        for (char c : t.toCharArray()) {
            Integer left = m.get(c);
            if (left == null) return false;
            if (left == 1) m.remove(c); else m.put(c, left - 1);
        }
        return m.isEmpty();
    }

    public static boolean isIsomorphic(String s, String t) {
        int[] mapS = new int[256], mapT = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i), c2 = t.charAt(i);
            if (mapS[c1] == 0 && mapT[c2] == 0) { mapS[c1] = i + 1; mapT[c2] = i + 1; }
            else if (mapS[c1] != mapT[c2]) return false;
        }
        return true;
    }

    public static int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int sum = 0;
        for (int i = 0; i < nums.length; i += 2) sum += nums[i];
        return sum;
    }

    public static int subSeqWord(String s, String[] words) {
        int valid = 0;
        for (String w : words) {
            Map<Character, Integer> cnt = new HashMap<>();
            for (char c : s.toCharArray()) cnt.put(c, cnt.getOrDefault(c, 0) + 1);
            boolean ok = true;
            for (char c : w.toCharArray()) {
                Integer left = cnt.get(c);
                if (left == null || left == 0) { ok = false; break; }
                cnt.put(c, left - 1);
            }
            if (ok) valid++;
        }
        return valid;
    }

    public static String[] findRelativeRanks(int[] score) {
        int n = score.length;
        String[] res = new String[n];
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) { pairs[i][0] = score[i]; pairs[i][1] = i; }
        Arrays.sort(pairs, (a, b) -> b[0] - a[0]);
        for (int i = 0; i < n; i++) {
            int idx = pairs[i][1];
            if (i == 0) res[idx] = "Gold Medal";
            else if (i == 1) res[idx] = "Silver Medal";
            else if (i == 2) res[idx] = "Bronze Medal";
            else res[idx] = String.valueOf(i + 1);
        }
        return res;
    }

    public static String[] findWords(String[] words) {
        List<String> valid = new ArrayList<>();
        String[] rows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        List<Set<Character>> rowSets = new ArrayList<>();
        for (String row : rows) {
            Set<Character> set = new HashSet<>();
            for (char c : row.toCharArray()) set.add(c);
            rowSets.add(set);
        }
        for (String word : words) {
            char[] arr = word.toLowerCase().toCharArray();
            for (Set<Character> row : rowSets) {
                boolean all = true;
                for (char c : arr) if (!row.contains(c)) { all = false; break; }
                if (all) { valid.add(word); break; }
            }
        }
        return valid.toArray(new String[0]);
    }

    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries.length == 0 || duration == 0) return 0;
        int total = 0;
        for (int i = 0; i < timeSeries.length - 1; i++) {
            int gap = timeSeries[i + 1] - timeSeries[i];
            total += Math.min(gap, duration);
        }
        total += duration;
        return total;
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int best = 0, cur = 0;
        for (int x : nums) {
            if (x == 1) cur++;
            else { best = Math.max(best, cur); cur = 0; }
        }
        return Math.max(best, cur);
    }

    public static int islandPerimeter(int[][] grid) {
        int p = 0, R = grid.length, C = grid[0].length;
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                if (grid[r][c] == 1) {
                    p += 4;
                    if (r > 0 && grid[r - 1][c] == 1) p--;
                    if (r < R - 1 && grid[r + 1][c] == 1) p--;
                    if (c > 0 && grid[r][c - 1] == 1) p--;
                    if (c < C - 1 && grid[r][c + 1] == 1) p--;
                }
            }
        }
        return p;
    }

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i = 0, j = 0;
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) i++;
            j++;
        }
        return i;
    }

    public static void moveZeroes(int[] nums) {
        int idx = 0;
        for (int x : nums) if (x != 0) nums[idx++] = x;
        while (idx < nums.length) nums[idx++] = 0;
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {
        int[] mark = new int[nums.length];
        for (int x : nums) mark[x - 1] = x;
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < mark.length; i++) if (mark[i] == 0) missing.add(i + 1);
        return missing;
    }

    public static List<Integer> getRow(int rowIndex) {
        List<List<Integer>> tri = new ArrayList<>();
        tri.add(Arrays.asList(1));
        if (rowIndex < 1) return tri.getFirst();
        for (int i = 0; i < rowIndex; i++) {
            List<Integer> row = new ArrayList<>(), last = tri.getLast();
            row.add(1);
            for (int j = 1; j < last.size(); j++) row.add(last.get(j - 1) + last.get(j));
            row.add(1);
            tri.add(row);
        }
        return tri.getLast();
    }

    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> tri = new ArrayList<>();
        if (numRows < 1) return tri;
        tri.add(Arrays.asList(1));
        if (numRows == 1) return tri;
        for (int i = 0; i < numRows - 1; i++) {
            List<Integer> row = new ArrayList<>(), last = tri.getLast();
            row.add(1);
            for (int j = 1; j < last.size(); j++) row.add(last.get(j - 1) + last.get(j));
            row.add(1);
            tri.add(row);
        }
        return tri;
    }

    public static int thirdMax(int[] nums) {
        Long a = null, b = null, c = null;
        for (int num : nums) {
            long x = num;
            if ((a != null && x == a) || (b != null && x == b) || (c != null && x == c)) continue;
            if (a == null || x > a) { c = b; b = a; a = x; }
            else if (b == null || x > b) { c = b; b = x; }
            else if (c == null || x > c) { c = x; }
        }
        return c == null ? a.intValue() : c.intValue();
    }

    public static int[] intersectionTwo(int[] nums1, int[] nums2) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums1) cnt.put(x, cnt.getOrDefault(x, 0) + 1);
        List<Integer> out = new ArrayList<>();
        for (int x : nums2) {
            Integer c = cnt.get(x);
            if (c != null && c > 0) {
                out.add(x);
                cnt.put(x, c - 1);
            }
        }
        int[] arr = new int[out.size()];
        for (int i = 0; i < out.size(); i++) arr[i] = out.get(i);
        return arr;
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> a = new HashSet<>();
        for (int x : nums1) a.add(x);
        Set<Integer> res = new HashSet<>();
        for (int x : nums2) if (a.contains(x)) res.add(x);
        int[] arr = new int[res.size()];
        int i = 0; for (int x : res) arr[i++] = x;
        return arr;
    }

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int x : nums) if (!s.add(x)) return true;
        return false;
    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer p = last.get(nums[i]);
            if (p != null && i - p <= k) return true;
            last.put(nums[i], i);
        }
        return false;
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) { dp[i] = true; break; }
            }
        }
        return dp[s.length()];
    }

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int k = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) nums[k++] = nums[i];
        }
        return k;
    }

    public static int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }

    public static int removeElement(int[] nums, int val) {
        int k = 0;
        for (int x : nums) if (x != val) nums[k++] = x;
        return k;
    }

    public static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int orig = x;
        long rev = 0;
        while (x > 0) {
            int d = x % 10;
            rev = rev * 10 + d;
            x /= 10;
        }
        return orig == rev;
    }

    public static boolean isValidParentheses(String s) {
        Deque<Character> st = new ArrayDeque<>();
        Map<Character, Character> pairs = Map.of('(', ')','{', '}','[', ']');
        for (char ch : s.toCharArray()) {
            if (pairs.containsKey(ch)) st.push(pairs.get(ch));
            else if (pairs.containsValue(ch)) {
                if (st.isEmpty() || st.pop() != ch) return false;
            }
        }
        return st.isEmpty();
    }

    public static String[] uniqueValues(String[] arr) {
        Set<String> set = new HashSet<>();
        for (String x : arr) set.add(x.trim().toLowerCase());
        return set.toArray(new String[0]);
    }

    // ===== TreeNode helper for binaryTreePaths =====
    public static class TreeNode {
        public int val;
        public TreeNode left, right;
        public TreeNode(int v) { this.val = v; }

        // Build from level-order array with nulls, e.g. [1,2,3,null,5]
        public static TreeNode buildTree(Integer[] arr) {
            if (arr == null || arr.length == 0 || arr[0] == null) return null;
            TreeNode root = new TreeNode(arr[0]);
            Queue<TreeNode> q = new ArrayDeque<>();
            q.add(root);
            int i = 1;
            while (!q.isEmpty() && i < arr.length) {
                TreeNode node = q.poll();
                if (i < arr.length && arr[i] != null) {
                    node.left = new TreeNode(arr[i]);
                    q.add(node.left);
                }
                i++;
                if (i < arr.length && arr[i] != null) {
                    node.right = new TreeNode(arr[i]);
                    q.add(node.right);
                }
                i++;
            }
            return root;
        }
    }
}
