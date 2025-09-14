package war.tank;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import war.Campo;

/** 
 * Controllare che questi test abbiano successo sia
 * prima che dopo aver operato le modifiche suggerite<BR/>
 */
public class TankTest {

	private Campo campo;

	@Before
	public void setUp() throws Exception {
		this.campo = new Campo();
		Factory.reset();
	}

	@After
	public void tearDown() throws Exception{
		Factory.reset();
	}

	@Test
	public void testIdProgressiviPerIlPrimoTipoDinamico() 
	{
		Factory.getFazione(new Explorer(this.campo).getClass()).resetId();
		
		assertEquals(0,new Explorer(this.campo).getId());
		assertEquals(1,new Explorer(this.campo).getId());
		assertEquals(2,new Explorer(this.campo).getId());
	}

	@Test
	public void testIdProgressiviPerAltroTipoDinamico() 
	{
		Factory.getFazione(new Shooter(this.campo).getClass()).resetId();
		Factory.getFazione(new Explorer(this.campo).getClass()).resetId();
		
		assertEquals(0,new Explorer(this.campo).getId());
		assertEquals(1,new Explorer(this.campo).getId());
		assertEquals(2,new Explorer(this.campo).getId());
		
		assertEquals(0,new Shooter(this.campo).getId());
		assertEquals(1,new Shooter(this.campo).getId());
		assertEquals(2,new Shooter(this.campo).getId());
	}

}
