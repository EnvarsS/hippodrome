import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class HorseTest {
    @Test
    public void constructor_nullFirstArgument_throwsIllegalArgumentException() {
        String errorMessage = "Name cannot be null.";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, 4, 2));
        assertEquals(errorMessage, exception.getMessage());
    }
    @ParameterizedTest
    @ValueSource(strings = {"\t", "   ", "\t\n", " \t \n"})
    public void should_ContainProperMessage_when_FirstConstructorArgumentIsBlankOrWhitespace(String name){
        String errorMessage = "Name cannot be blank.";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, 4, 2));
        assertEquals(errorMessage, exception.getMessage());
    }
    @Test
    public void constructor_throwsIllegalArgumentException_onNegativeSpeed(){
        String errorMessage = "Speed cannot be negative.";
        String name = "testHorseName";
        double speed = -5;
        double distance = 5;
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        assertEquals(errorMessage, exception.getMessage());
    }
    @Test
    public void constructor_throwsIllegalArgumentException_onNegativeDistance(){
        String errorMessage = "Distance cannot be negative.";
        String name = "testHorseName";
        double speed = 5;
        double distance = -5;
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        assertEquals(errorMessage, exception.getMessage());
    }
    @Test
    public void shouldReturnName_whenGetNameIsCalled(){
        String name = "testHorseName";
        Horse horse = new Horse(name, 4, 2);
        assertEquals(name, horse.getName());
    }
    @Test
    public void shouldReturnSpeed_whenGetSpeedIsCalled(){
        String name = "testHorseName";
        double speed = 5;
        double distance = 5;
        Horse horse = new Horse(name, speed, distance);
        assertEquals(speed, horse.getSpeed());
    }
    @Test
    public void shouldReturnDistance_whenGetDistanceIsCalled(){
        String name = "testHorseName";
        double speed = 5;
        double distance = 5;
        Horse horse = new Horse(name, speed, distance);
        assertEquals(distance, horse.getDistance());
    }
    @Test
    public void shouldReturnZeroDistance_whenConstructedWithTwoParameters(){
        String name = "testHorseName";
        double speed = 5;
        Horse horse = new Horse(name, speed);
        assertEquals(0, horse.getDistance());
    }
    @Test
    public void shouldCallGetRandomDoubleWithRange_whenMoveIsInvoked(){
        try (MockedStatic<Horse> mockedHorse = Mockito.mockStatic(Horse.class)) {
            Horse horse = new Horse("Horse", 4, 2);
            horse.move();

            mockedHorse.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }
    @ParameterizedTest
    @ValueSource(doubles = {0.3, 0.5, 0.7, 0.8, 0.555})
    public void shouldUpdateDistanceCorrectly_whenRandomDoubleIsMocked(double fakeRandomValue){
        double min = 0.2;
        double max = 0.9;
        String name = "testHorseName";
        double speed = 5;
        double distance = 10;
        Horse horse = new Horse(name, speed, distance);
        double expectedDistance = distance + speed * fakeRandomValue;

        try(MockedStatic<Horse> mockedHorse = Mockito.mockStatic(Horse.class)) {
            mockedHorse.when(() -> Horse.getRandomDouble(min, max)).thenReturn(fakeRandomValue);

            horse.move();

            assertEquals(expectedDistance, horse.getDistance());
        }

    }


}