class Solution {
    public String addBinary(String a, String b) {
        long a1 = Long.parseLong(a, 2);
        long b1 = Long.parseLong(b, 2);
        long sum = a1 + b1;
        return Long.toBinaryString(sum);
    }
}