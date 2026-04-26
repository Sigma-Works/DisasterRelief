import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Testing {

    @Test
    @DisplayName("STUDENT TEST - Case #1")
    public void firstTestCase() {
        // TODO: Implement this test

        List<Region> result = new ArrayList<>();
        result.add(new Region("Region #1", 50, 1000));
        result.add(new Region("Region #2", 100, 1250));
        result.add(new Region("Region #3", 150, 750));
        result.add(new Region("Region #4", 200, 500));
        result.add(new Region("Region #5", 250, 250));
        Allocation reliefAllocated = Client.allocateRelief(10000, result);

        assertEquals(750, reliefAllocated.totalPeople());
        assertEquals(3750, reliefAllocated.totalCost());
    }

    @Test
    @DisplayName("STUDENT TEST - Case #2")
    public void secondTestCase() {
        // TODO: Implement this test

        List<Region> result = new ArrayList<>();
        result.add(new Region("Region #1", 50, 1000));
        result.add(new Region("Region #2", 100, 1250));
        result.add(new Region("Region #3", 150, 750));
        result.add(new Region("Region #4", 200, 500));
        result.add(new Region("Region #5", 250, 250));
        Allocation reliefAllocated = Client.allocateRelief(0, result);

        assertEquals(0, reliefAllocated.totalPeople());
        assertEquals(0, reliefAllocated.totalCost());
    }

    @Test
    @DisplayName("STUDENT TEST - Case #3")
    public void thirdTestCase() {
        // TODO: Implement this test

        List<Region> result = new ArrayList<>();
        result.add(new Region("Region #1", 50, 1000));
        result.add(new Region("Region #2", 100, 1250));
        result.add(new Region("Region #3", 150, 750));
        result.add(new Region("Region #4", 200, 500));
        result.add(new Region("Region #5", 250, 250));
        Allocation reliefAllocated = Client.allocateRelief(3000, result);

        assertEquals(700, reliefAllocated.totalPeople());
        assertEquals(2750, reliefAllocated.totalCost());
    }
}
