package ch14_simulation;

public class P65_JumpAndTeleport {

    public int solution(int n) {
        return Integer.toBinaryString(n).replace("0","").length();
    }

}