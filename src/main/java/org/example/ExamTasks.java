package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ExamTasks {

    // =========================
    // ListNode для задачи №4
    // =========================

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    // =====================================================
    // Задача 1
    // =====================================================

    public int[] productOfRightElements(int[] arr) {

        int rightProduct = 1;

        for (int i = arr.length - 1; i >= 0; i--) {

            int current = arr[i];

            arr[i] = rightProduct;

            rightProduct *= current;
        }

        return arr;
    }

    // =====================================================
    // Задача 2
    // =====================================================

    public int getCommonMedian(int[] nums1, int[] nums2) {

        List<Integer> common = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < nums1.length && j < nums2.length) {

            if (nums1[i] == nums2[j]) {

                common.add(nums1[i]);
                i++;
                j++;

            } else if (nums1[i] < nums2[j]) {

                i++;

            } else {

                j++;
            }
        }

        if (common.isEmpty()) {
            return -1;
        }

        int n = common.size();

        if (n % 2 == 1) {
            return common.get(n / 2);
        }

        return common.get(n / 2 - 1);
    }

    // =====================================================
    // Задача 3
    // =====================================================

    public String compressWithMinRange(int[] rawData) {

        if (rawData.length == 0) {
            return "";
        }

        TreeSet<Integer> set = new TreeSet<>();

        for (int num : rawData) {
            set.add(num);
        }

        List<Integer> nums = new ArrayList<>(set);

        List<String> result = new ArrayList<>();

        int start = nums.get(0);
        int prev = nums.get(0);

        for (int i = 1; i <= nums.size(); i++) {

            if (i < nums.size() && nums.get(i) == prev + 1) {

                prev = nums.get(i);
                continue;
            }

            int length = prev - start + 1;

            if (length >= 3) {

                result.add(start + "-" + prev);

            } else if (length == 2) {

                result.add(String.valueOf(start));
                result.add(String.valueOf(prev));

            } else {

                result.add(String.valueOf(start));
            }

            if (i < nums.size()) {
                start = nums.get(i);
                prev = nums.get(i);
            }
        }

        return String.join(",", result);
    }

    // =====================================================
    // Задача 4
    // =====================================================

    public ListNode mergeKListsUnique(ListNode[] lists) {

        PriorityQueue<ListNode> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a.val));

        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        Integer lastAdded = null;

        while (!pq.isEmpty()) {

            ListNode current = pq.poll();

            if (lastAdded == null || current.val != lastAdded) {

                tail.next = new ListNode(current.val);

                tail = tail.next;

                lastAdded = current.val;
            }

            if (current.next != null) {
                pq.offer(current.next);
            }
        }

        return dummy.next;
    }

    // =====================================================
    // Задача 5
    // =====================================================

    public List<Integer> intersectionAtLeastTwo(int[][] nums) {

        Map<Integer, Integer> count = new HashMap<>();

        for (int[] arr : nums) {

            for (int num : arr) {

                count.put(
                        num,
                        count.getOrDefault(num, 0) + 1
                );
            }
        }

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {

            if (entry.getValue() >= 2) {
                result.add(entry.getKey());
            }
        }

        Collections.sort(result);

        return result;
    }

    // =====================================================
    // Задача 6
    // =====================================================

    public int vowelDigitScore(String s) {

        int vowels = 0;
        int digits = 0;

        for (char ch : s.toCharArray()) {

            if ("aeiou".indexOf(ch) >= 0) {
                vowels++;
            }

            if (Character.isDigit(ch)) {
                digits++;
            }
        }

        if (digits == 0) {
            return 0;
        }

        return vowels / digits;
    }

    // =====================================================
    // Задача 7
    // =====================================================

    public int removeDuplicatesAtMostTwo(int[] nums) {

        if (nums.length <= 2) {
            return nums.length;
        }

        int write = 2;

        for (int read = 2; read < nums.length; read++) {

            if (nums[read] != nums[write - 2]) {

                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }

    // =====================================================
    // Задача 8
    // =====================================================

    public boolean canConstructTwice(
            String ransomNote,
            String magazine) {

        int[] mag = new int[26];
        int[] need = new int[26];

        for (char ch : magazine.toCharArray()) {
            mag[ch - 'a']++;
        }

        for (char ch : ransomNote.toCharArray()) {
            need[ch - 'a']++;
        }

        for (int i = 0; i < 26; i++) {

            int available = Math.min(mag[i], 2);

            if (need[i] > available) {
                return false;
            }
        }

        return true;
    }

    // =====================================================
    // Задача 9
    // =====================================================

    public int sumOfSquaresSign(int[] nums) {

        for (int num : nums) {

            if (num != 0) {
                return 1;
            }
        }

        return 0;
    }

    // =====================================================
    // Задача 10
    // =====================================================

    public int sumAfterAssignQueries(
            int[] nums,
            int[][] queries) {

        for (int[] q : queries) {

            int l = q[0];
            int r = q[1];
            int k = q[2];
            int v = q[3];

            for (int idx = l; idx <= r; idx += k) {

                nums[idx] = v;
            }
        }

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        return sum;
    }

    // =====================================================
    // ЧТЕНИЕ ФАЙЛОВ
    // =====================================================

    public static List<String> readLines(String fileName)
            throws IOException {

        return Files.readAllLines(Path.of(fileName));
    }

    // =====================================================
    // Парсинг обычного массива
    // =====================================================

    public static int[] parseArray(String line) {

        return Arrays.stream(line.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    // =====================================================
    // Задача 2
    // =====================================================

    public static int[][] parseTwoArrays(String line) {

        String[] parts = line.split("\\|");

        return new int[][]{
                parseArray(parts[0]),
                parseArray(parts[1])
        };
    }

    // =====================================================
    // Задача 5
    // =====================================================

    public static int[][] parse2DArray(String line) {

        String[] parts = line.split("\\|");

        int[][] result = new int[parts.length][];

        for (int i = 0; i < parts.length; i++) {

            result[i] = parseArray(parts[i]);
        }

        return result;
    }

    // =====================================================
    // Задача 8
    // =====================================================

    public static String[] parseStrings(String line) {

        return line.split("\\|");
    }

    // =====================================================
    // Задача 4
    // =====================================================

    public static ListNode buildList(String str) {

        if (str == null || str.isBlank()) {
            return null;
        }

        int[] nums = parseArray(str);

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int num : nums) {

            tail.next = new ListNode(num);

            tail = tail.next;
        }

        return dummy.next;
    }

    public static ListNode[] parseListNodes(String line) {

        String[] parts = line.split(";");

        ListNode[] lists =
                new ListNode[parts.length];

        for (int i = 0; i < parts.length; i++) {

            lists[i] = buildList(parts[i]);
        }

        return lists;
    }

    // =====================================================
    // Задача 10
    // =====================================================

    public static int[][] parseQueries(
            List<String> lines) {

        int[][] queries =
                new int[lines.size() - 1][4];

        for (int i = 1; i < lines.size(); i++) {

            String[] parts =
                    lines.get(i).split(",");

            for (int j = 0; j < 4; j++) {

                queries[i - 1][j] =
                        Integer.parseInt(parts[j].trim());
            }
        }

        return queries;
    }
}