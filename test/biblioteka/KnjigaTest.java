package biblioteka;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class KnjigaTest {
	
	Knjiga k;

	@BeforeEach
	void setUp() throws Exception {
		k = new Knjiga();
	}

	@AfterEach
	void tearDown() throws Exception {
		k = null;
	}

	@Test
	void testSetNaslov() {
		k.setNaslov("Knjiga o dzungli");
		
		assertEquals("Knjiga o dzungli", k.getNaslov());
	}
	
	@Test
	void testSetNaslovNull() {
		assertThrows(java.lang.NullPointerException.class, () -> k.setNaslov(null));
	}
	
	@Test
	void testSetNaslovPrazan() {
		Exception e = assertThrows(java.lang.IllegalArgumentException.class, () -> k.setNaslov(""));
		assertEquals("Naslov ne sme biti prazan", e.getMessage());
	}
	
	@Test
	void testSetIsbn() {
		k.setIsbn(12345L);
		
		assertEquals(12345L, k.getIsbn());
	}
	
	@Test
	void testSetIsbnNulaIliManje() {
		assertThrows(java.lang.IllegalArgumentException.class, () -> k.setIsbn(0));
		assertThrows(java.lang.IllegalArgumentException.class, () -> k.setIsbn(-1));
	}

	@Test
	void testSetIzdavac() {
		k.setIzdavac("Laguna");
		
		assertEquals("Laguna", k.getIzdavac());
	}
	
	@Test
	void testSetIzdavacNull() {
		assertThrows(java.lang.NullPointerException.class, () -> k.setIzdavac(null));
	}
	
	@Test
	void testSetIzdavacPrazno() {
		assertThrows(java.lang.IllegalArgumentException.class, () -> k.setIzdavac(""));
	}

	@Test
	void testSetIzdanje() {
		k.setIzdanje(2);
		
		assertEquals(2, k.getIzdanje());
	}
	
	@Test
	void testSetIzdanjeNulaIliManje() {
		assertThrows(java.lang.IllegalArgumentException.class, () -> k.setIzdanje(0));
		assertThrows(java.lang.IllegalArgumentException.class, () -> k.setIzdanje(-1));
	}
	
	@Test
	void testSetAutori() {
		List<Autor> autori = new ArrayList<>();
		
		Autor a1 = new Autor("Mika", "Mikic");
		Autor a2 = new Autor("Pera", "Peric");
		
		autori.add(a1);
		autori.add(a2);
		
		k.setAutori(autori);
		
		assertEquals(autori, k.getAutori());
		assertEquals(2, k.getAutori().size());
		assertTrue(k.getAutori().contains(a1));
		assertTrue(k.getAutori().contains(a2));
	}

	@Test
	void testToString() {
		k.setNaslov("Knjiga o dzungli");
		k.setIzdavac("Laguna");
		k.setIzdanje(2);
		k.setIsbn(123L);
		
		List<Autor> autori = new ArrayList<>();
		Autor a1 = new Autor("Mika", "Mikic");
		autori.add(a1);
		
		k.setAutori(autori);
		
		String s = k.toString();
		
		assertTrue(s.contains("Knjiga o dzungli"));
		assertTrue(s.contains("Laguna"));
		assertTrue(s.contains("2"));
		assertTrue(s.contains("123"));
		assertTrue(s.contains("Mika"));
		assertTrue(s.contains("Mikic"));
	}

	@Test
	void testHashCode() {
		k.setIsbn(123L);
		
		Knjiga k2 = new Knjiga();
		k2.setIsbn(123L);
		
		Knjiga k3 = new Knjiga();
		k3.setIsbn(456L);
		
		assertEquals(k.hashCode(), k2.hashCode());
		assertNotEquals(k.hashCode(), k3.hashCode());
	}
	
	@Test
	void testEqualsObjectNull() {
		assertFalse(k.equals(null));
	}
	
	@Test
	void testEqualsObjectDrugaKlasa() {
		assertFalse(k.equals(new String()));
	}
	
	
	@ParameterizedTest
	@DisplayName("Testovi za equals metodu")
	@CsvSource({
		"123,123,true",
		"123,456, false"
	})
	void testEqualsObject(long isbn1, long isbn2, boolean jednako) {
		k.setIsbn(isbn1);
		
		Knjiga k2 = new Knjiga();
		k2.setIsbn(isbn2);
		
		assertEquals(jednako, k.equals(k2));
	}

}
