package leecode.l_2483;

/**
 * @author ricardo
 */
public class Solution {

    public static void main(String[] args) {
        bestClosingTime("YYNY");
    }

    public static int bestClosingTime(String customers) {
        int n = customers.length();
        int res = 0;
        int cos = 0;
        //初始化关门i时间=0 代价是全部Y的数量
        for (char c : customers.toCharArray()) {
            if (c == 'Y') cos++;
        }
        int minCos = cos;
        //枚举i = 1到n
        for (int i = 1; i <= n; i++) {
            char prev = customers.charAt(i - 1);
            if (prev == 'Y') {
                cos--;
            } else {
                cos++;
            }
            if (cos < minCos) {
                minCos = cos;
                res = i;
            }
        }
        return res;
    }
}
