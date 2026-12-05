package trivia.use_case.view_results;

import trivia.entity.Quiz;
import trivia.entity.QuizResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The Quiz Results interactor.
 */
public class ResultsInteractor implements ResultsInputBoundary{

    private final ResultsOutputBoundary resultsPresenter;
    private final ResultsQuizResultDataAccessInterface quizResultDataAccessObject;
    private final ResultsQuizDataAccessInterface quizDataAccessObject;

    public ResultsInteractor(ResultsOutputBoundary resultsOutputBoundary,
                             ResultsQuizResultDataAccessInterface quizResultDataAccessInterface,
                             ResultsQuizDataAccessInterface quizDataAccessInterface) {
        this.resultsPresenter = resultsOutputBoundary;
        this.quizResultDataAccessObject = quizResultDataAccessInterface;
        this.quizDataAccessObject = quizDataAccessInterface;

    }

    @Override
    public void getResults(ResultsInputData resultsInputData) {
        String quizId = resultsInputData.getQuizId();
        List<QuizResult> results = quizResultDataAccessObject.getAllById(quizId);
        if (results.isEmpty()) {
            resultsPresenter.prepareError("No results for that quiz");
            return;
        }
        String quizName = results.get(0).getQuizTitle();
        List<String> resultIds = new ArrayList<>();
        List<String> participantNames = new ArrayList<>();
        List<Integer> scores = new ArrayList<>();
        int totalQuestions = results.get(0).getTotalQuestions();
        for (QuizResult result : results) {
            resultIds.add(result.getResultId());
            participantNames.add(result.getParticipantName());
            scores.add(result.getScore());
        }

        ResultsOutputData outputData = new ResultsOutputData(quizName,
                                                            resultIds,
                                                            participantNames,
                                                            scores,
                                                            totalQuestions);

        resultsPresenter.prepareResults(outputData);
    }

    @Override
    public void getQuizList() {
        List<Quiz> quizzes = quizDataAccessObject.getAvailableQuizzes();
        Map<String, String> availableQuizzes = new HashMap<>();
        for (Quiz quiz : quizzes) {
            availableQuizzes.put(quiz.getId(), quiz.getTitle());
        }
        resultsPresenter.prepareQuizList(availableQuizzes);
    }

}
