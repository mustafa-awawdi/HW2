package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	Collectible[] collectibles; // an array of Collectibles
		int count; //

	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (collectible == null) {
			return;
		}
		if (count >= collectibles.length) {
			Collectible[] newcollectibles = new Collectible[2*this.collectibles.length];
			int i=0;
			while (i<collectibles.length) {
				newcollectibles[i] = collectibles[i];
				i++;
			}
			newcollectibles[i] = collectible;
			collectibles = newcollectibles;
		}
		else {
			collectibles[count] = collectible;
		}
		count++;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		for (int i = 0; i < count; i++) {
			weight += collectibles[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
