package trivia.use_case.view_results;

public class ResultsInputData {

    private final String quizId;

    public ResultsInputData(String quizId) {
        this.quizId = quizId;
    }

    public String getQuizId() {
        return quizId;
    }

}
