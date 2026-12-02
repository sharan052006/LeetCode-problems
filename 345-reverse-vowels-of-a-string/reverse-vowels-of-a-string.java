class Solution {
    public String reverseVowels(String s) {
        int i = 0;
        int j = s.length() - 1;

        HashSet<Character> set = new HashSet<>();
        set.add('A');
        set.add('a');
        set.add('E');
        set.add('e');
        set.add('I');
        set.add('i');
        set.add('O');
        set.add('o');
        set.add('U');
        set.add('u');

        char[] arr = s.toCharArray();

        while(i < j) {
            while(i < s.length() && i < j && !set.contains(arr[i])) {
                i++;
            }
            while(j > i && !set.contains(arr[j])) {
                j--;
            }
            char ch = arr[i];
            arr[i] = arr[j];
            arr[j] = ch;

            i++;
            j--;
        }

        return new String(arr);
    }
}