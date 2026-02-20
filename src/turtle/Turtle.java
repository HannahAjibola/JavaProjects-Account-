package turtle;

public class Turtle {
    private boolean penIsUp = true;
    private Direction currentDirection = Direction.NORTH;

    public boolean penIsUp(){
        return penIsUp;
    }

    public void movePenDown() {
        penIsUp = false;
    }

    public boolean penIsDown() {
        return penIsUp = false;
    }

    public void movePenUp() {
        penIsUp = true;
    }
    public Direction getCurrentDirection(){
        return currentDirection;
    }
}
