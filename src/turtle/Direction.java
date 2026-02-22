package turtle;

public enum Direction {
    NORTH("EAST", "WEST"),
    EAST("SOUTH", "NORTH"),
    SOUTH("WEST","EAST"),
    WEST("NORTH","SOUTH");

    private final  String right;
    private String left;

      Direction(String right, String left){
        this.right = right;
        this.left = left;
    }
    //public void moves(String rightTurn,String leftTurn){
       //if (rightTurn = 'NORTH')

    //}

//    public static Direction turnRight() {
//
//          return valueOf()
//    }

    public  Direction turnLeft(){
          return Direction.valueOf(left);
    }

    public Direction turnRight() {
        return Direction.valueOf(right);
    }

//    public static void turnRight(Direction direction) {
//    }


//    private  String getRight() {
//          return right;
//    }
}
