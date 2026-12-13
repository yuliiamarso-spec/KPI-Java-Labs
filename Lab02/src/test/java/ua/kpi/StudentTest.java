package ua.kpi;

import org.junit.jupiter.api.Test;
import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;

public class StudentTest {

    @Test
    void testEquals() {
        EqualsVerifier.forClass(Student.class).usingGetClass().suppress(Warning.NONFINAL_FIELDS).verify();
    }
}
