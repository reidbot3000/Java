public class Board {
    public static int[][] manip = new int[8][8]; // doesnt start at 0 for some damn reason
    public static boolean[][] oGrid = new boolean[8][8]; // to see if a given square has peices on it or not. oGrid means Occupancy Grid
    static int startX = 1;
    static int startY = 7;
    static int endX = 0;
    static int endY = 0;
    static int move = 1;
    public class setup {
        Rook lwRook = new Rook();
        Rook rwRook = new Rook();
        Knight lwKnight = new Knight();
        Knight rwKnight = new Knight();
        Bishop lwBishop = new Bishop();
        Bishop rwBishop = new Bishop();
        Queen wQueen = new Queen();
        King wKing = new King();

        Rook lbRook = new Rook();
        Rook rbRook = new Rook();
        Knight lbKnight = new Knight();
        Knight rbKnight = new Knight();
        Bishop lbBishop = new Bishop();
        Bishop rbBishop = new Bishop();
        Queen bQueen = new Queen();
        King bKing = new King();
    }
}
// this commment is to ensure that stuff appears on gitdoc!
// this is the actual comment for making sure things appear on gitdoc!