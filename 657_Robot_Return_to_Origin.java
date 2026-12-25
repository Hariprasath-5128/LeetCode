class Solution {
    public boolean judgeCircle(String moves) {
        char[] move = moves.toCharArray();

        int horizontal = 0;
        int vertical = 0;

        for(char m : move){
            if(m == 'U')
                vertical++;
            else if(m == 'D')
                vertical--;
            else if(m == 'R')
                horizontal++;
            else
                horizontal--;
        }

        return (vertical == 0 && horizontal == 0);
    }
}