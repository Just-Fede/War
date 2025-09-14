package war.tank;

import war.Campo;

public class Gunner extends Tank
{

	public Gunner(Campo campo) 
	{
		super(campo);
	}
	
	public boolean decideDiSparare(int passo) 
	{
		for(Tank t : this.getCampo().getTank())
		{
			if(Factory.getFazione(t.getClass()) == Factory.getFazione(this.getClass()))
				continue;
			
			if(this.getDirezione().getDx() == 1 && this.getPosizione().getX() > t.getPosizione().getX() && this.getPosizione().getY() == t.getPosizione().getY())
				return true;
			
			if(this.getDirezione().getDx() == -1 && this.getPosizione().getX() < t.getPosizione().getX() && this.getPosizione().getY() == t.getPosizione().getY())
				return true;
			
			if(this.getDirezione().getDy() == 1 && this.getPosizione().getY() < t.getPosizione().getY() && this.getPosizione().getX() == t.getPosizione().getX())
				return true;
			
			if(this.getDirezione().getDx() == -1 && this.getPosizione().getY() > t.getPosizione().getY() && this.getPosizione().getX() == t.getPosizione().getX())
				return true;
		}
		
		return false;
	}
}
