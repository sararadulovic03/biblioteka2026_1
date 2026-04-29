package biblioteka.interfejs;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import biblioteka.Knjiga;

public abstract class BibliotekaInterfaceTest {
	
	public abstract BibliotekaInterface getInstance();
	
	BibliotekaInterface b;
	
	Knjiga k1,k2,k3;

	@BeforeEach
	void setUp() throws Exception {
		b = getInstance();
		
		k1 = new Knjiga();
		k1.setIsbn(123);
		
		k2 = new Knjiga();
		k2.setIsbn(456);
		
		k3 = new Knjiga();
		k3.setIsbn(789);
	}

	@AfterEach
	void tearDown() throws Exception {
		b = null;
	}

	@Test
	void testDodajKnjigu() {
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		
		List<Knjiga> knjige = b.VratiSveKnjige();
		
		assertEquals(2, knjige.size());
		assertTrue(knjige.contains(k1));
		assertTrue(knjige.contains(k2));
		
	}
	
	@Test
	void testDodajKnjiguNull() {
		assertThrows(java.lang.NullPointerException.class, () -> b.dodajKnjigu(null));
	}
	
	@Test
	void testDodajKnjiguVecPostoji() {
		b.dodajKnjigu(k1);
		assertThrows(java.lang.IllegalArgumentException.class, () -> b.dodajKnjigu(k1));
	}

	@Test
	void testObrisiKnjigu() {
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		b.dodajKnjigu(k3);
		
		b.obrisiKnjigu(k2);
		
		List<Knjiga> knjige = b.VratiSveKnjige();
		
		assertEquals(2, knjige.size());
		assertTrue(knjige.contains(k1));
		assertTrue(knjige.contains(k3));
	}
	
	@Test
	void testObrisiKnjiguNull() {
		assertThrows(java.lang.NullPointerException.class, () -> b.obrisiKnjigu(null));
	}
	
	@Test
	void testObrisiKnjiguNePostoji() {
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k3);
		assertThrows(java.lang.IllegalArgumentException.class, () -> b.obrisiKnjigu(k2));
	}

	@Test
	void testVratiSveKnjige() {
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		
		List<Knjiga> knjige = b.VratiSveKnjige();
		
		assertEquals(2, knjige.size());
		assertTrue(knjige.contains(k1));
		assertTrue(knjige.contains(k2));
	}

	@Test
	void testPronadjiKnjiguViseKnjiga() {
		k1.setNaslov("Knjiga o dzungli");
		k2.setNaslov("KNJIGA o Dzungli");
		k3.setNaslov("Price");
		
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		b.dodajKnjigu(k3);
		
		List<Knjiga> knjige = b.pronadjiKnjigu(null, 0, "knjiga", null);
		
		assertEquals(2, knjige.size());
		assertTrue(knjige.contains(k1));
		assertTrue(knjige.contains(k2));
	}
	
	@Test
	void testPronadjiKnjiguJendaKnjiga() {
		k1.setNaslov("Knjiga o dzungli");
		k2.setNaslov("Bajke");
		k3.setNaslov("Price");
		
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		b.dodajKnjigu(k3);
		
		List<Knjiga> knjige = b.pronadjiKnjigu(null, 0, "knjiga", null);
		
		assertEquals(1, knjige.size());
		assertTrue(knjige.contains(k1));
	}
	
	@Test
	void testPronadjiKnjiguPrazno() {
		k1.setNaslov("Knjiga o dzungli");
		k2.setNaslov("Bajke");
		k3.setNaslov("Price");
		
		b.dodajKnjigu(k1);
		b.dodajKnjigu(k2);
		b.dodajKnjigu(k3);
		
		List<Knjiga> knjige = b.pronadjiKnjigu(null, 0, "lepotica", null);
		
		assertEquals(0, knjige.size());
	}
	
	@Test
	void testPronadjiKnjiguSveNull() {
		assertThrows(java.lang.IllegalArgumentException.class, () -> b.pronadjiKnjigu(null, 0, null, null));
	}

}
