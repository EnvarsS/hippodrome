import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HippodromeTest {
    @Test
    public void constructor_throwsIllegalArgumentException_onNullArgument(){
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
        assertEquals("Horses cannot be null.", exception.getMessage());
    }
    @Test
    public void constructor_throwsIllegalArgumentException_onEmptyList(){
        List emptyHorseList;
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(new ArrayList<>()));
        assertEquals("Horses cannot be empty.", exception.getMessage());
    }
    @Test
    public void shouldReturnSameListInSameOrder_whenCalledAfterConstructedWithListOf30Horses(){
        ArrayList<Horse> listOfHorses = new ArrayList();
        String horseName = "Horse";
        for(int i = 0; i < 30; i++){
            listOfHorses.add(new Horse(horseName + i, i, i ));
        }
        Hippodrome hippodrome = new Hippodrome(listOfHorses);
        assertArrayEquals(listOfHorses.toArray(), hippodrome.getHorses().toArray());
    }
    @Test
    public void shouldCallMoveOnAllHorses_whenMoveIsCalled(){
        Horse mockedHorse = Mockito.mock(Horse.class);
        List<Horse> listOfHorses = Collections.nCopies(30, mockedHorse);
        Hippodrome hippodrome = new Hippodrome(listOfHorses);

        hippodrome.move();

        Mockito.verify(mockedHorse, Mockito.times(30)).move();
    }
    @Test
    public void shouldReturnHorseWithMaxDistance_whenGetWinnerIsCalled(){
        Hippodrome hippodrome = new Hippodrome(List.of(
                new Horse("Horse1", 2, 10),
                new Horse("Horse2", 2, 20),
                new Horse("Horse3", 2, 30)
        ));
        assertEquals("Horse3", hippodrome.getWinner().getName());
    }


}