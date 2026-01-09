package h1;

public class Grid {
	private Cell[][] gridArray;

    public Grid(Cell[] cells, int gridRows, int gridCols) {
        gridArray = new Cell[gridRows][gridCols];

        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                gridArray[i][j] = new Cell(i, j, false);
            }
        }

        if (cells != null) {
            for (Cell pCell : cells) {
                int r = pCell.getIndexRow();
                int c = pCell.getIndexCol();
                if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
                    gridArray[r][c].setAlive(true);
                }
            }
        }

        updateAllNeighbors();
    }

    private void updateAllNeighbors() {
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[i].length; j++) {
                gridArray[i][j].countLivingNeighbors(this.gridArray);
            }
        }
    }

    public void computeNextGen() {
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[i].length; j++) {
                gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
            }
        }
        
        updateAllNeighbors();
    }

    public void computeGeneration(int n) {
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }

    public Cell[][] getGridArray() { 
    	return gridArray; 
    }
    
    public void setGridArray(Cell[][] gridArray) { 
    	this.gridArray = gridArray; 
    }
}
