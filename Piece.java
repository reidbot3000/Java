
public class Piece {

    static private boolean test = false;
    /*int startX = 0;
    int startY = 0;
    int endX = 0;
    int endY = 0; */
    boolean willCheckMe = false; // find out what to do with this. I think I want the whole does it check? thing to be in either board class or the move method. Same deal with bool isCapturing and bool willCheckThem
    // put bool isCapturing and bool willCheckThem in Board.java. 
    public void move(int startX, int startY, int endX, int endY, double maxDist, boolean willCheckMe, int diagCap, int horCap, int vertCap, boolean canHor, boolean canVert, boolean canDiag) {
        int xDiff = 0;
        int yDiff = 0;

        int PreXDiff = startX - endX;
        if (startX < endX) {
            xDiff = PreXDiff*-1;
        }
        else {
            xDiff = PreXDiff; // gets a positive integer for the absv of the difference between startX and endX. Ends up defining xDiff
        }

        int PreYDiff = startY - endY;
        if (startY < endY) {
            yDiff = PreYDiff*-1;
        }
        else {
            yDiff = PreYDiff; // same thing here as up there with start and end x. I guarentee you there is a built-in absv function but im just going to do this instead for now
        } // There is one. I just saw it. I even used it! Idk. I just know that this doesnt make it noticable slower and hasent broken yet, so if it's not broken, you dont fix it, you know?

        if (willCheckMe == true) {
            System.out.println("Invalid move. Try again");
        }

        if ((xDiff > 0 && yDiff == 0 && canHor != true) || (yDiff > 0 && xDiff == 0 && canVert != true) || (xDiff == yDiff && canDiag != true) || (canHor == false && canVert == false && canDiag == false && maxDist != Math.sqrt(5)) || (xDiff > 0 && yDiff > 0 && xDiff != yDiff && maxDist != Math.sqrt(5))) {
            System.out.println("invalid move. Try again");   //above code invalidates moves if people try to move horizontally or vertically or diagonally without canVert/canHor/canDiag capabilities. it also checks to allow knight moves if all of the the Can-series commands are false. It also doesnt allow them to move their piece to a place that it already occupies.
        }
        else {
            System.out.println("Tests 1 and 2 passed.");
        }

        if (xDiff <= horCap && yDiff <= vertCap || Math.sqrt(Math.pow(xDiff, 2) + Math.pow(yDiff, 2)) <= maxDist) { // making sure they stay within their own move capabilities
            System.out.println("Test 3 passed."); // All of the math stuff up there might cause some problems later. I might need to save that in a seperate method and link them in the future, or add any special capibilities with those new-fangled super-method things
            test = true;
        }

        if (test == true) {
            System.out.println("test 1 yeah"); // this is where you return the things, I think. Check me on that. It may change when you add in the inheretence and super. and polymorphism and all that stuff
        }
    }  
}
