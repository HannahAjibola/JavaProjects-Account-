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
        tortise.movePenDown();
        assertFalse(tortise.penIsDown());
    }
    @Test
    public void test_that_pen_monorthvesUp(){
        Turtle tortise = new Turtle();
        tortise.movePenDown();
      assertTrue(tortise.penIsUp());
    }
    @Test
    public void test_that_it_turns_right_from_north(){
        Turtle tortise = new Turtle();
       // Direction.turnRight();
        //assertEquals(Direction.EAST, tortise.getCurrentDirection());
        System.out.println("hello world ");
    }
}
