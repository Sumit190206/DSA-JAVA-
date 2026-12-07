class Solution {
    public String convertToTitle(int columnNumber) {
        char arr[] = new char[27];
        for( int i = 1;i<=26;i++){
            arr[i] = (char) ('A' + i-1);
        }
        String ans = "";
           while (columnNumber > 0) {
            int rem = (columnNumber - 1) % 26;
            ans = arr[rem + 1] + ans;
            columnNumber = (columnNumber - 1) / 26;
           }
        return ans;
    }
}