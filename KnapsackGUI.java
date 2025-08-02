package KnapsackSolver;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

public class KnapsackGUI {
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("0/1 Knapsack Problem");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2));

        JLabel labelWeights = new JLabel("Enter weights (comma-separated):");
        JTextField inputWeights = new JTextField();
        JLabel labelProfits = new JLabel("Enter profits (comma-separated):");
        JTextField inputProfits = new JTextField();
        JLabel labelCapacity = new JLabel("Enter max capacity:");
        JTextField inputCapacity = new JTextField();
        JButton greedyButton = new JButton("Solve using Greedy");
        JButton dpButton = new JButton("Solve using Dynamic Programming");
        JTextArea outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);

        panel.add(labelWeights);
        panel.add(inputWeights);
        panel.add(labelProfits);
        panel.add(inputProfits);
        panel.add(labelCapacity);
        panel.add(inputCapacity);
        panel.add(greedyButton);
        panel.add(dpButton);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        greedyButton.addActionListener(e -> {
            try {
                String weightsStr = inputWeights.getText();
                String profitsStr = inputProfits.getText();
                int capacity = Integer.parseInt(inputCapacity.getText());
                int[] weights = Arrays.stream(weightsStr.split(",")).mapToInt(Integer::parseInt).toArray();
                int[] profits = Arrays.stream(profitsStr.split(",")).mapToInt(Integer::parseInt).toArray();

                String result = solveGreedy(weights, profits, capacity);
                outputArea.setText("Greedy Solution:\n" + result);
            } catch (Exception ex) {
                outputArea.setText("Error: Invalid input!");
            }
        });

        dpButton.addActionListener(e -> {
            try {
                String weightsStr = inputWeights.getText();
                String profitsStr = inputProfits.getText();
                int capacity = Integer.parseInt(inputCapacity.getText());
                int[] weights = Arrays.stream(weightsStr.split(",")).mapToInt(Integer::parseInt).toArray();
                int[] profits = Arrays.stream(profitsStr.split(",")).mapToInt(Integer::parseInt).toArray();

                String result = solveDynamicProgramming(weights, profits, capacity);
                outputArea.setText("Dynamic Programming Solution:\n" + result);
            } catch (Exception ex) {
                outputArea.setText("Error: Invalid input!");
            }
        });

        frame.setVisible(true);
    }

    public static String solveGreedy(int[] weights, int[] profits, int capacity) {
        int n = weights.length;
        double[] ratio = new double[n];
        for (int i = 0; i < n; i++) {
            ratio[i] = (double) profits[i] / weights[i];
        }

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (i, j) -> Double.compare(ratio[j], ratio[i]));

        int totalWeight = 0, totalProfit = 0;
        StringBuilder items = new StringBuilder();
        for (int i : indices) {
            if (totalWeight + weights[i] <= capacity) {
                totalWeight += weights[i];
                totalProfit += profits[i];
                items.append("Item ").append(i + 1).append(", ");
            }
        }

        return "Total Weight: " + totalWeight + "\nTotal Profit: " + totalProfit + "\nSelected Items: " + items;
    }

    public static String solveDynamicProgramming(int[] weights, int[] profits, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(profits[i - 1] + dp[i - 1][w - weights[i - 1]], dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        StringBuilder matrixBuilder = new StringBuilder();
        matrixBuilder.append("Solution Matrix:\n");
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                matrixBuilder.append(dp[i][w]).append("\t");
            }
            matrixBuilder.append("\n");
        }

        int w = capacity;
        StringBuilder selectedItems = new StringBuilder();
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selectedItems.append("Item ").append(i).append(", ");
                w -= weights[i - 1];
            }
        }

        return matrixBuilder.toString() +
                "\nMaximum Profit: " + dp[n][capacity] +
                "\nSelected Items: " + selectedItems;
    }
}

    

