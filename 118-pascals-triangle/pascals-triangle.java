import java.util.*;

class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> list = new ArrayList<>();

        for (int row = 0; row < numRows; row++) {

            List<Integer> currentRow = new ArrayList<>();

            for (int col = 0; col <= row; col++) {

                if (col == 0 || col == row) {

                    currentRow.add(1);

                } else {

                    List<Integer> prevRow = list.get(row - 1);

                    int left = prevRow.get(col -1);
                    int right = prevRow.get(col);

                    currentRow.add(left + right);

                }

                
            }

            list.add(currentRow);
        }

        return list;
    }
}