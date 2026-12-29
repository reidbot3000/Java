public class Bishop extends Piece{
    public final int Pval = 3;
    public final double maxDist = 8;
    public final int diagCap = 8;
    public final int horCap = 0;
    public final int vertCap = 0;
    public final boolean canHor = false;
    public final boolean canVert = false;
    public final boolean canDiag = true;
    @Override
    public void move(int startX, int startY, int endX, int endY, double maxDist, boolean willCheckMe, int diagCap, int horCap, int vertCap, boolean canHor, boolean canVert, boolean canDiag) {
        super.move(startX, startY, endX, endY, maxDist, willCheckMe, diagCap, horCap, vertCap, canHor, canVert, canDiag);
        System.out.println("test");
    } 
}
