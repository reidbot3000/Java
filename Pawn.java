public class Pawn extends Piece {
    public final int Pval = 1;
    public double maxDist = 2;
    public final int diagCap = 1;
    public final int horCap = 0;
    public int vertCap = 2;
    public final boolean canHor = false;
    public final boolean canVert = true;
    public final boolean canDiag = true; // this is going to be the hard one. // come back to this one for sure because it is very broken.
    public boolean hasMoved = false;
    @Override
    public void move(int startX, int startY, int endX, int endY, double maxDist, boolean willCheckMe, int diagCap, int horCap, int vertCap, boolean canHor, boolean canVert, boolean canDiag) {
        if (hasMoved == true) {
            hasMoved = false; 
            vertCap = 1; 
            maxDist = 1;
        }
        else {
            hasMoved = true;
            vertCap = 2;
            maxDist = 2;
        }
        super.move(startX, startY, endX, endY, maxDist, willCheckMe, diagCap, horCap, vertCap, canHor, canVert, canDiag);
        System.out.println("test");
    } 
}
// gitdoc test comment. 