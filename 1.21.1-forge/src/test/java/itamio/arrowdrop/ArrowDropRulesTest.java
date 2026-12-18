package itamio.arrowdrop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrowDropRulesTest {

    @Test
    void dropsNothingWithoutStuckArrows() {
        assertEquals(0, ArrowDropRules.dropsFor(0, 64, false, true));
        assertEquals(0, ArrowDropRules.dropsFor(-2, 64, false, true));
    }

    @Test
    void dropsStuckArrowsCappedByMax() {
        assertEquals(3, ArrowDropRules.dropsFor(3, 64, false, true));
        assertEquals(5, ArrowDropRules.dropsFor(9, 5, false, true));
        assertEquals(0, ArrowDropRules.dropsFor(9, 0, false, true));
    }

    @Test
    void playersCanBeExcluded() {
        assertEquals(4, ArrowDropRules.dropsFor(4, 64, true, true));
        assertEquals(0, ArrowDropRules.dropsFor(4, 64, true, false));
        assertEquals(4, ArrowDropRules.dropsFor(4, 64, false, false));
    }
}
