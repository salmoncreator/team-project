package trivia.interface_adapter.view_results;

import java.util.ArrayList;
import java.util.List;

public class ResultsState {
    private String quizName = "";
    private List<String> resultIds = new ArrayList<>();
    private List<String> participantNames = new ArrayList<>();
    private List<Integer> scores = new ArrayList<>();
    private int totalQuestions = 0;

    private String errorMessage = "";


    public String getQuizName() {
        return quizName;
    }

    public List<String> getResultIds() {
        return resultIds;
    }

    public List<String> getParticipantNames() {
        return participantNames;
    }

    public List<Integer> getScores() {
        return scores;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public String getErrorMessage(){
        return errorMessage;
    }

    public void setScores(List<Integer> scores) {
        this.scores = scores;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public void setQuizName(String quizName) {
        this.quizName = quizName;
    }

    public void setResultIds(List<String> resultIds) {
        this.resultIds = resultIds;
    }

    public void setParticipantNames(List<String> participantNames) {
        this.participantNames = participantNames;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
