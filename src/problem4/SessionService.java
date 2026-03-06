package problem4;

import java.util.List;

public class SessionService {

    public static class Session {
        int start;
        int end;

        public Session(int start, int end) {
            this.start = start;
            this.end = end;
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

        return 0;
    }
}