public class King extends Piece {
    public final int Pval = 999;
    public final double maxDist = 1;
    public final int diagCap = 1;
    public final int horCap = 1;
    public final int vertCap = 1;
    public final boolean canHor = true;
    public final boolean canVert = true;
    public final boolean canDiag = true;
    public int startPOS = Board.manip[0][0]; // work with this for now. 
    @Override
    public void move(int startX, int startY, int endX, int endY, double maxDist, boolean willCheckMe, int diagCap, int horCap, int vertCap, boolean canHor, boolean canVert, boolean canDiag) {
        super.move(startX, startY, endX, endY, maxDist, willCheckMe, diagCap, horCap, vertCap, canHor, canVert, canDiag);
        System.out.println("test");
    } 
}
