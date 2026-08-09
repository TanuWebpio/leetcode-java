class BinaryGap {
    public static void main(String[] args) {
        System.out.println(binaryGap(9));
    }
    public static int binaryGap(int n) {
        String s = Integer.toBinaryString(n);
        int maxgap = 0;
        int currentgap = 0;
        for(int i = 0;i <s.length(); i++){
            if(s.charAt(i) == '1'){
                maxgap = Math.max(maxgap, currentgap);
                currentgap = 1;
            }
            else{
                currentgap++;
            }
        }
        return maxgap;
    }
}