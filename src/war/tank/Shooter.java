package war.tank;

import static war.costanti.CostantiSimulazione.PROBABILITA_CAMBIO_DIREZIONE;
import static war.simulatore.GeneratoreCasuale.siVerificaEventoDiProbabilita;

import java.util.Set;

import war.Campo;
import war.Direzione;

public class Shooter extends Tank
{
	
	private int tracciaMax = 0;

	public Shooter(Campo campo) 
	{
		super(campo);
	}
	
	public Direzione cambioDirezione(Set<Direzione> possibili) 
	{
		
		Direzione traccia = Direzione.scegliAcasoTra(possibili);
		tracciaMax = 0;
		
		for(Direzione d : possibili)
		{
			
			if(d.getDx()+this.getDirezione().getDx() == 0 && d.getDy()+this.getDirezione().getDy() == 0)
				continue;
			
			if( this.getCampo().rilevaTracciaVerso(getPosizione(), d) > tracciaMax )
			{
				tracciaMax = this.getCampo().rilevaTracciaVerso(getPosizione(), d);
				traccia = d;
			}
		}
		
		return traccia;
	}
	
	public boolean decideDiCambiareDirezione(int passo) 
	{	
		if(tracciaMax != 0)
			return true;
		
		return (siVerificaEventoDiProbabilita(PROBABILITA_CAMBIO_DIREZIONE) ) ;
	}

}
