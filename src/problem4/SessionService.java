package problem4;

import java.util.Arrays;
import java.util.List;

public class SessionService {

    public static class Session {
        private int start;
        private int end;

        public Session(int start, int end) {
            this.start = start;
            this.end = end;
        }

        private int getStart() {
            return start;
        }

        private int getEnd() {
            return end;
        }

    }

    /**
     * TODO
     *
     * 동시에 접속한 최대 사용자 수를 구하세요.
     *
     * 예
     *
     * [1,5]
     * [2,6]
     * [4,8]
     *
     * -> 3
     */
    public int maxConcurrentUsers(List<Session> sessions) {

        int[] arr = new int[25];
        for (Session s : sessions) {
            for (int i = s.getStart(); i < s.getEnd(); i++) {
                arr[i]++;
            }
        }

        Arrays.sort(arr);

        return arr[24];
    }
}