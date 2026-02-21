public class O4_CeilString {


    //Return the smallest character in an array that is larger than the target.
    // array on an alphabet in non-decreasing order i.e. ['a', 'b', 'j'] etc.

    // SOMETHING WENT WRONG (either leetcode is right & this is wrong)
    public static void main(String[] args) {
        char[] letter = {'c', 'f', 'j', 'm'};
        char target = 'd';

        char ans = NextGreatestLetter(letter, target);
        System.out.println(ans);
    }

    public static char NextGreatestLetter(char[] letter, char target) {
        int start = 0;
        int end = letter.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (target < letter[mid]) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }
        return letter[start % letter.length];
    }


}
