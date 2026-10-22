class Solution {
    public String convertToTitle(int columnNumber) {
        
        StringBuilder sb = new StringBuilder();

        while(columnNumber > 0){
            columnNumber -=1;

            int reminder = columnNumber%26;

            sb.append((char) (reminder + 'A'));
            columnNumber /=26;


        }

        return sb.reverse().toString();
    }
}