
class Solution {
    public int romanToInt(String s) {
        int x = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (i < s.length() - 1) {
                if (s.charAt(i) == 'I' && s.charAt(i+1) == 'V') {
                    x += 4; i++; continue;
                }
                if (s.charAt(i) == 'I' && s.charAt(i+1) == 'X') {
                    x += 9; i++; continue;
                }
                if (s.charAt(i) == 'X' && s.charAt(i+1) == 'L') {
                    x += 40; i++; continue;
                }
                if (s.charAt(i) == 'X' && s.charAt(i+1) == 'C') {
                    x += 90; i++; continue;
                }
                if (s.charAt(i) == 'C' && s.charAt(i+1) == 'D') {
                    x += 400; i++; continue;
                }
                if (s.charAt(i) == 'C' && s.charAt(i+1) == 'M') {
                    x += 900; i++; continue;
                }
            }
        
            if(s.charAt(i)=='I'){
                x += 1;
            }
            else if(s.charAt(i)=='V')
                x += 5;
            else if(s.charAt(i)=='X')
                x += 10;
            else if(s.charAt(i)=='L')
                x += 50;
            else if(s.charAt(i)=='C')
                x += 100;
            else if(s.charAt(i)=='D')
                x += 500;
            else if(s.charAt(i)=='M')
                x += 1000;
        }
        return x;
        
    }
}
