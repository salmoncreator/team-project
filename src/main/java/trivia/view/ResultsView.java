package trivia.view;

import trivia.interface_adapter.view_results.ResultsController;
import trivia.interface_adapter.view_results.ResultsState;
import trivia.interface_adapter.view_results.ResultsViewModel;
import trivia.interface_adapter.view_results.ResultsViewModelListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;


public class ResultsView extends JPanel implements ResultsViewModelListener {

    private final ResultsController controller;
    private final ResultsViewModel resultsViewModel;

    private final DefaultListModel<String> quizListModel = new DefaultListModel<>();
    private final JList<String> quizList = new JList<>(quizListModel);

    private final JButton viewResultsButton;

    private List<String> availableQuizIds = new ArrayList<>();

    public ResultsView(ResultsController controller, ResultsViewModel resultsViewModel) {
        this.resultsViewModel = resultsViewModel;
        this.controller = controller;
        this.resultsViewModel.addListener(this);

        this.setLayout(new BorderLayout(10, 10));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        quizList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.add(new JScrollPane(quizList), BorderLayout.CENTER);

        this.viewResultsButton = new JButton("View Results");

        this.add(viewResultsButton, BorderLayout.SOUTH);

        viewResultsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.execute(availableQuizIds.get(quizList.getSelectedIndex()));
            }
        });



    }
    // Will probably need to refactor to make UI more modular
    public void display(List<String> quizNameList, List<String> quizIdList){
        JFrame window = new JFrame();
        window.setSize(400,400);
        window.add(this);
        window.setVisible(true);

        String[] nameList = new String[quizIdList.size()];
        for (int i = 0; i < quizIdList.size(); i ++){
            nameList[i] = quizNameList.get(i);
        }
        this.quizList.setListData(nameList);
        this.availableQuizIds = quizIdList;
    }

    @Override
    public void stateChanged() {
        ResultsState state = resultsViewModel.getState();
        String errorMessage =  state.getErrorMessage();
        if (errorMessage.isEmpty()){
            JFrame reviewWindow = new JFrame();
            reviewWindow.setTitle("The " + state.getQuizName() + " quiz with a total of "
                    + state.getTotalQuestions() + " questions");
            reviewWindow.setSize(600,500);

            JTable table = new JTable(state.getParticipantNames().size(), 2);
            for (int i = 0; i < state.getResultIds().size(); i++) {
                table.setValueAt(state.getParticipantNames().get(i), i, 0);
            }
            for (int i = 0; i < state.getResultIds().size(); i++) {
                table.setValueAt(state.getScores().get(i), i, 1);
            }

            reviewWindow.add(table);
            reviewWindow.setVisible(true);
        } else {
            new JOptionPane(errorMessage);
        }

    }
}