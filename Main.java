public class Main {
    public static void main(String[] args) {
        Knight knight = new Knight();
        System.out.println(knight.maxDist); 
        Rook rook = new Rook();
        rook.move(Board.startX, Board.startY, Board.endX, Board.endY, rook.maxDist, rook.willCheckMe, rook.diagCap, rook.horCap, rook.vertCap, rook.canHor, rook.canVert, rook.canDiag);
    }
}
