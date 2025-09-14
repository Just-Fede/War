package war;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import war.tank.*;

public class CampoTest {
	
	private Campo campo;
	
	@Before
	public void setUp() throws Exception {
		this.campo = new Campo(3);
	}

	@Test
	public void testRilevaTracciaVerso() 
	{
		assertEquals(0,this.campo.rilevaTracciaVerso(new Coordinate(0,0), new Direzione(0,0)));
		
		Tank t1 = new Explorer(this.campo);
		t1.setPosizione(new Coordinate(1,1));
		
		this.campo.lasciaTraccia(t1);
		assertEquals(war.costanti.CostantiSimulazione.DELTA_TRACCIA,this.campo.rilevaTracciaVerso(new Coordinate(1,1), new Direzione(0,0)));
		
		this.campo.dissipazioneTracce();
		assertEquals(war.costanti.CostantiSimulazione.DELTA_TRACCIA-1,this.campo.rilevaTracciaVerso(new Coordinate(1,1), new Direzione(0,0)));
	}

}
