package h1;

public class Cell {
	private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public Cell(int indexRow, int indexCol) {
        this(indexRow, indexCol, false);
    }

    public void countLivingNeighbors(Cell[][] gridArray) {
        int a = 0;
        int rows = gridArray.length;
        int cols = gridArray[0].length;

        for (int r = -1; r <= 1; r++) {
            for (int c = -1; c <= 1; c++) {
                if (r == 0 && c == 0) continue;
                int pRow = indexRow + r;
                int pCol = indexCol + c;

                if (pRow >= 0 && pRow < rows && pCol >= 0 && pCol < cols) {
                    if (gridArray[pRow][pCol].isAlive()) {
                        a++;
                    }
                }
            }
        }
        this.numLivingNeighbors = a;
        decideNextStatus();
    }

    private void decideNextStatus() {
        if (this.alive) {
            this.isAliveNextGen = (numLivingNeighbors == 2 || numLivingNeighbors == 3);
        } else {
            this.isAliveNextGen = (numLivingNeighbors == 3);
        }
    }

    public int getIndexRow() { 
    	return indexRow; 
    }
    public void setIndexRow(int indexRow) {
    	this.indexRow = indexRow; 
    }
    public int getIndexCol() { 
    	return indexCol; 
    }
    public void setIndexCol(int indexCol) { 
    	this.indexCol = indexCol; 
    }
    public boolean isAlive() { 
    	return alive; 
    }
    public void setAlive(boolean alive) { 
    	this.alive = alive; 
    }
    public int getNumLivingNeighbors() { 
    	return numLivingNeighbors; 
    }
    public void setNumLivingNeighbors(int numLivingNeighbors) { 
    	this.numLivingNeighbors = numLivingNeighbors; 
    }
    public boolean isAliveNextGen() { 
    	return isAliveNextGen; 
    }
    public void setAliveNextGen(boolean aliveNextGen) { 
    	isAliveNextGen = aliveNextGen; 
    }
}
