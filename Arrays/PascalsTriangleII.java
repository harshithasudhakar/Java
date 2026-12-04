class PascalsTriangleII {
    /* Brute Force
  public List<Integer> getRow(int rowIndex) {

        List<List<Integer>> pTriangle = new ArrayList<>();

        pTriangle.add(new ArrayList<>(List.of(1)));

        List<Integer> prevList = new ArrayList<>(List.of(1,1));
        
        for(int i = 2; i<=rowIndex+1; i++){
            List<Integer> row = new ArrayList<>();
            
            for(int j = 0; j<i; j++){
                if(j == 0 || j == i-1){
                    row.add(1);
                }
                else{
                    row.add(prevList.get(j-1) + prevList.get(j));
                }

            }

            pTriangle.add(row);
            prevList = row;
        }

        return pTriangle.get(rowIndex);
    }
  */
  
  // Optimal
  public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        long prev = 1;

        for(int i = 1; i<rowIndex+1; i++){
            long prod = (prev * (rowIndex - i +1))/i;
            row.add((int)(prod));

            prev = prod;
        }

        return row;
    }
}
