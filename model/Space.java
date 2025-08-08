package Sudoku.model;

public class Space {
    private Integer actual;
    private final int expecetd;
    private final boolean fixed;


    public Space(int expecetd, boolean fixed) {
        this.expecetd = expecetd;
        this.fixed = fixed;
        if(fixed){
            actual = expecetd;
        }
    }


    public Integer getActual() {
        return actual;
    }

    public void setActual(Integer actual) {
        if(fixed) return;
        this.actual = actual;
    }

    public void clearSpace(){
        setActual(null);
    }


    public int getExpecetd() {
        return expecetd;
    }


    public boolean isFixed() {
        return fixed;
    }


    

    
}
