class PascalsTriangleI {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> pTriangle = new ArrayList<>();

        pTriangle.add(new ArrayList<>(List.of(1)));

        List<Integer> prevList = new ArrayList<>(List.of(1,1));
        
        for(int i = 2; i<numRows+1; i++){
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

        return pTriangle; 
    }
}
