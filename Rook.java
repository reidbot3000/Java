public class Rook extends Piece {
    public final int Pval = 5;
    public final double maxDist = 8;
    public final int diagCap = 0;
    public final int horCap = 8;
    public final int vertCap = 8;
    public final boolean canHor = true;
    public final boolean canVert = true;
    public final boolean canDiag = false;
    @Override
    public void move(int startX, int startY, int endX, int endY, double maxDist, boolean willCheckMe, int diagCap, int horCap, int vertCap, boolean canHor, boolean canVert, boolean canDiag) {
        super.move(startX, startY, endX, endY, maxDist, willCheckMe, diagCap, horCap, vertCap, canHor, canVert, canDiag);
        System.out.println("test");
    } 
} // Im pretty sure that this works fine at the moment, but this is always here for me to pick up if need be.


// (int startX, int startY, int endX, int endY, /*boolean isCapturing,*/ double maxDist, /*boolean willCheckThem,*/ boolean willCheckMe, int diagCap, int horCap, int vertCap)