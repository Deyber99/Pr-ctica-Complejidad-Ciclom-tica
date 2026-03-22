import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final InputStream standardIn = System.in;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
        System.setIn(standardIn);
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    private String getOutput() {
        return outputStreamCaptor.toString();
    }
    @Test
    void testNotaNoValida() {
        // test: examen < 0
        provideInput("11\n10\n10\n100\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("Error: nota no válida"));
    }
    @Test
    void testAsistenciaNoValida() {
        // test: asistencia > 100
        provideInput("10\n10\n10\n101\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("Error: asistencia no válida"));
    }
    @Test
    void testNoAptoPorFaltas() {
        // test: asistencia < 75
        provideInput("10\n10\n10\n74\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("No apto por faltas"));
    }
    @Test
    void testSuspenso() {
        // test: notaFinal < 5
        provideInput("4\n4\n4\n90\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("Suspenso"));
    }
    @Test
    void testAprobado() {
        // test: 5 <= notaFinal < 9
        provideInput("7\n7\n7\n90\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("Aprobado"));
    }
    @Test
    void testSobresaliente() {
        // test: notaFinal >= 9
        provideInput("10\n10\n10\n100\n");
        Main.main(new String[]{});
        assertTrue(getOutput().contains("Sobresaliente"));
    }
}