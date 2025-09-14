package war.simulatore;


import java.util.*;

import war.Campo;
import war.Fortino;
import war.Proiettile;
import war.tank.Factory;
import war.tank.Factory.Fazione;
import war.tank.Tank;

public class Statistiche {

	synchronized public void stampaStatisticheFinali(Campo campo) {

		/* tutti i proiettili, di qualsiasi provenienza */
		final Set<Proiettile> proiettili = new HashSet<>();

		/* ELABORA STATISTICHE RAGGRUPPATE PER FORTINO */

		for(Fortino fortino : campo.getFortini()) {
			final Set<Proiettile> daQuestoFortino = fortino.getProiettili();
			proiettili.addAll(daQuestoFortino);
			System.out.println("******** "+fortino.getTipo().getSimpleName()+" *******");
			System.out.println("Proiettili sparati da "+fortino.getTipo().getSimpleName()+": " + daQuestoFortino.size());
			System.out.println();

			// (VEDI DOMANDE)
			System.out.println("Distrutti da tank proveniente da questo fortino:");
			final Map<Tank,Integer> tank2quantita = distruttiPerTank(daQuestoFortino);
			stampaDistruttiPerTank(tank2quantita);
			System.out.println();

			// (VEDI DOMANDE)
			System.out.println("Vulnerabilita' per fazione ai proiettili da questo fortino:");
			final Map<Fazione,Set<Proiettile>> tipo2vulnerabilita = vulnerabilitaPerTipo(daQuestoFortino);
			stampaProiettiliPerTipo(tipo2vulnerabilita);
			System.out.println();

			// (VEDI DOMANDE)
			System.out.println("Classifica delle fazioni per vulnerabilita' ai proiettili da questo fortino:");
			final List<Fazione> classificaVulnerabilita = ordinaStrategieDiCombattimento(tipo2vulnerabilita);
			stampaClassificaStrategie(classificaVulnerabilita,tipo2vulnerabilita);
			System.out.println();

		}
		System.out.println();
		System.out.println("*****************************");		

		/* ELABORA STATISTICHE COMPLESSIVE (TUTTI I FORTINI) */

		// (VEDI DOMANDE)
		System.out.println("Vulnerabilita' (tutti i proiettili) per tipologia:");
		final Map<Fazione,Set<Proiettile>> tipo2vulnerabilita = vulnerabilitaPerTipo(proiettili);
		stampaProiettiliPerTipo(tipo2vulnerabilita);
		System.out.println();

		// (VEDI DOMANDE)
		System.out.println("Classifica finale per vulnerabilita':");
		final List<Fazione> classificaVulnerabilita = ordinaStrategieDiCombattimento(tipo2vulnerabilita);
		stampaClassificaStrategie(classificaVulnerabilita,tipo2vulnerabilita);
		System.out.println("-----------------------------");
		System.out.println();

	}


	/**
	 * @param letali - insieme di proiettili che hanno distrutto unita' nemiche
	 * @return una mappa che conti per ogni tank quante unita' nemiche ha distrutto
	 */
	public Map<Tank, Integer> distruttiPerTank(Set<Proiettile> letali) 
	{
		// DA COMPLETARE VEDI DOMANDA 3
		Map<Tank, Integer> mappa = new HashMap<>();

		for(Proiettile p : letali)
		{
			if( p.getDistrutto() != null )
			{
				if(mappa.containsKey(p.getLanciatore()))
					mappa.put(p.getLanciatore(), mappa.get(p.getLanciatore())+1);
				else
					mappa.put(p.getLanciatore(), 1);
			}
		}
		return mappa;
	}


	/**
	 *  <EM>N.B. UTILE PER STAMPARE RISULTATI</EM>
	 * @param tank2numero
	 */
	private void stampaDistruttiPerTank(final Map<Tank, Integer> tank2numero) {
		for(Object tank : tank2numero.keySet()) {
			Integer numero = tank2numero.get(tank);
			if (numero==null)
				numero = 0;
			System.out.println("Il tank "+tank+" ha distrutto "+numero+" tank");
		}
	}

	/**
	 * @param letali - l'insieme di proiettili esplosi
	 * @return una mappa che riporta per ciascuna tipologia di tank 
	 *         quali proiettili li hanno colpiti
	 */
	public Map<Fazione, Set<Proiettile>> vulnerabilitaPerTipo(Set<Proiettile> letali) 
	{
		// DA COMPLETARE VEDI DOMANDA 4
		Map<Fazione, Set<Proiettile>> mappa = new HashMap<>();

		for(Proiettile p : letali)
		{
			Fazione f = Factory.getFazione(p.getLanciatore().getClass());

			if(p.getDistrutto()!=null)
			{
				if(!mappa.containsKey(f))
					mappa.put(f, new HashSet<Proiettile>());

				mappa.get(f).add(p);
			}
		}

		return mappa;
	}

	/**
	 *  <EM>N.B. UTILE PER STAMPARE RISULTATI</EM>
	 * @param tipo2proiettili
	 */
	private void stampaProiettiliPerTipo(final Map<Fazione, Set<Proiettile>> tipo2proiettili) {
		if (tipo2proiettili==null) return;

		for(Fazione fazione : tipo2proiettili.keySet()) {
			Set<Proiettile> proiettili = tipo2proiettili.get(fazione);
			System.out.println("Tank "+fazione+" -- "+proiettili.size());
		}
	}

	/**
	 * @param c2p una mappa che per ogni tipologia di tank riporta i proiettili che li hanno colpiti
	 * @return una lista ordinata degli oggetti {@link Class} associati ai diversi tipi di {@link Tank}
	 */
	public List<Fazione> ordinaStrategieDiCombattimento(final Map<Fazione, Set<Proiettile>> c2p) 
	{
		// DA COMPLETARE VEDI DOMANDA 5
		Map<Fazione, Integer> mappa = new HashMap<>();
		
		for(Fazione f : c2p.keySet())
		{
			for(Proiettile p : c2p.get(f))
			{
				Fazione F = Factory.getFazione(p.getLanciatore().getClass());
				if(mappa.containsKey(F))
					mappa.put(F, mappa.get(F)+1);

				else mappa.put(F, 1);
			}
		}

		Map<Fazione, Integer> classifica = new TreeMap<>(new Comparator<Fazione>()
		{
			@Override
			public int compare(Fazione f1, Fazione f2)
			{
				int cmp = mappa.get(f2).compareTo(mappa.get(f1));
				
				if(cmp == 0)
					cmp = f1.toString().compareTo(f2.toString());
				
				return cmp;
			}
		});

		classifica.putAll(mappa);
		
		return new ArrayList<Fazione>(classifica.keySet());
	}

	/**
	 * <EM>N.B. UTILE PER STAMPARE RISULTATI</EM>
	 * @param classifica
	 * @param tipo2proiettili
	 */
	private void stampaClassificaStrategie(List<Fazione> classifica, Map<Fazione, Set<Proiettile>> tipo2proiettili) {
		if (classifica==null) return;

		for(int i=1; i<classifica.size()+1; i++) {
			final Fazione fazione = classifica.get(i-1);
			final Set<Proiettile> set = tipo2proiettili.get(fazione);
			final int size = ( set==null ? 0 : set.size() );
			System.out.println(i+") "+fazione+" -- "+size);
		}
	}
}
