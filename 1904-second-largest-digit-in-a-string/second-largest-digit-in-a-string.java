class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = s.charAt(i)-'0';
            

                if(digit>largest){
                    secondLargest = largest;
                    largest = digit;
                }else if(digit<largest && digit>secondLargest){
                    secondLargest = digit;
                }
            }
        }
        return secondLargest == Integer.MIN_VALUE ? -1 : secondLargest;
    }
}