package problem1;

import java.util.List;
import java.util.stream.Collectors;

public class TaskUtils {

    public static class Task {
        private String title;
        private boolean done;

        public Task(String title, boolean done) {
            this.title = title;
            this.done = done;
        }

        private String getTitle() {
            return title;
        }
    }

    /**
     * TODO
     *
     * 모든 task의 title만 추출해서 반환하세요.
     *
     * 예
     * [ {title:"A"}, {title:"B"} ]
     * -> ["A","B"]
     */
    public List<String> extractTitles(List<Task> tasks) {
        return tasks.stream().map(Task::getTitle).toList();
    }

}