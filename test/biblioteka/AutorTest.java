package biblioteka;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AutorTest {

	Autor a;
	
	@BeforeEach
	void setUp() throws Exception {
		a = new Autor();
	}

	@AfterEach
	void tearDown() throws Exception {
		a = null;
	}

	@Test
	void testAutor() {
		assertNotNull(a);
	}

	@Test
	void testAutorStringString() {
		a = new Autor("Mika", "Mikic");
		
		assertNotNull(a);
		assertEquals("Mika", a.getIme());
		assertEquals("Mikic", a.getPrezime());
	}

	@Test
	void testSetIme() {
		a.setIme("Mika");
		
		assertEquals("Mika", a.getIme());
	}
	
	@Test
	void testSetImeNull() {
		assertThrows(java.lang.NullPointerException.class, () -> a.setIme(null));
	}
	
	@Test
	void testSetImePrazno() {
		assertThrows(java.lang.IllegalArgumentException.class, () -> a.setIme(""));
	}

	@Test
	void testSetPrezime() {
		a.setPrezime("Mikic");
		
		assertEquals("Mikic", a.getPrezime());
	}
	
	@Test
	void testSetPrezimeNull() {
		assertThrows(java.lang.NullPointerException.class, ()->a.setPrezime(null));
	}
	
	@Test
	void testSetPrezimePrazno() {
		assertThrows(java.lang.IllegalArgumentException.class, ()->a.setPrezime(""));
	}

	@Test
	void testToString() {
		a.setIme("Pera");
		a.setPrezime("Peric");
		
		String s = a.toString();
		
		assertTrue(s.contains("Pera"));
		assertTrue(s.contains("Peric"));
	}
	
	@Test
	void testHashCode() {
		a.setIme("Mika");
		a.setPrezime("Mikic");
		
		Autor a2 = new Autor("Pera", "Peric");
		Autor a3 = new Autor("Mika", "Mikic");
		
		assertEquals(a.hashCode(), a3.hashCode());
		assertNotEquals(a.hashCode(), a2.hashCode());
	}
	
	@Test
	void testEqualsObjectNull() {
		assertFalse(a.equals(null));
	}
	
	@Test
	void testEqualsObjectDrugaKlasa() {
		assertFalse(a.equals(new String()));
	}
	
	
	@ParameterizedTest
	@DisplayName("Testovi za equals metodu")
	@CsvSource({
		"Mika, Mikic, Mika, Mikic, true",
		"Mika, Mikic, Pera, Mikic, false",
		"Mika, Mikic, Mika, Peric, false",
		"Mika, Mikic, Pera, Peric, false"
	})
	void testEqualsObject(String ime1, String prezime1, String ime2, String prezime2, boolean jednako) {
		a.setIme(ime1);
		a.setPrezime(prezime1);
		
		Autor a2 = new Autor(ime2, prezime2);
		
		assertEquals(jednako, a.equals(a2));
	}
	
	

}
