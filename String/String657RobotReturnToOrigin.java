package String;

public class String657RobotReturnToOrigin {
    /**
     * 或者一个增一个减少最后只确认两个数值是不是为0即可 2026 chewy的面经看的
     */
    public boolean judgeCircle(String moves) {
        int[] frequencies = new int[4]; // Four element are L R U D

        for (char c : moves.toCharArray()) { // Get frequency of each direction move
            if (c == 'L') {
                frequencies[0] ++;
            }
            if (c == 'R') {
                frequencies[1] ++;
            }
            if (c == 'U') {
                frequencies[2] ++;
            }
            if (c == 'D') {
                frequencies[3] ++;
            }
        }

        return (frequencies[0] == frequencies[1]) && (frequencies[2] == frequencies[3]);
    }
}
