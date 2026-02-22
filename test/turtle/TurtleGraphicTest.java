package turtle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class TurtleGraphicTest {

    @Test
    public void test_that_penIsUp(){
        Turtle tortise = new Turtle();
        assertTrue(tortise.penIsUp());
    }

    @Test
    public void test_that_pen_movesDown(){
        Turtle tortise = new Turtle();
        tortise.movePen();
        assertFalse(tortise.penIsDown());
    }
    @Test
    public void test_that_pen_movesUp(){
        Turtle tortise = new Turtle();
        tortise.movePen();
      assertTrue(tortise.penIsUp());
    }
    @Test
    public void test_that_it_turns_right_from_north(){
        Turtle tortise = new Turtle();
        //Direction.turnRight(Direction.EAST);
        assertEquals(Direction.NORTH, tortise.getCurrentDirection());
//        Direction.turnRight(Direction.EAST);

    }
    @Test
    public void test_that_it_turns_left_from_north(){
        Turtle tortise = new Turtle();

        assertEquals(Direction.NORTH,tortise.getCurrentDirection());

        tortise.turnRight();
        tortise.turnRight();
        tortise.turnRight();
        assertEquals(Direction.WEST, tortise.getCurrentDirection());
        
    }
    @Test
    public void test_that_it_turns_left_from_south(){
        Turtle tortise = new Turtle();

        assertEquals(Direction.NORTH,tortise.getCurrentDirection());

        tortise.turnLeft();
        tortise.turnLeft();
        tortise.turnLeft();
        assertEquals(Direction.EAST, tortise.getCurrentDirection());


    }


}
