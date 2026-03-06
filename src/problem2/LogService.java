package problem2;

import java.util.List;
import java.util.Map;

public class LogService {

    public static class Log {
        String userId;
        String action;

        public Log(String userId, String action) {
            this.userId = userId;
            this.action = action;
        }
    }

    /**
     * TODO
     *
     * userId별 action 발생 횟수를 집계하세요.
     *
     * 결과 형태
     *
     * {
     *   "u1": 3,
     *   "u2": 1
     * }
     */
    public Map<String, Integer> countUserActions(List<Log> logs) {

        return null;
    }
}