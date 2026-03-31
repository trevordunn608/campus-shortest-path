import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedList;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

public class HashtableMap<KeyType, ValueType> implements MapADT<KeyType, ValueType> {

	protected class Pair {
	    public KeyType key;
	    public ValueType value;
	    public Pair(KeyType key, ValueType value) {
	        this.key = key;
	        this.value = value;
	    }
	}
	
	protected LinkedList<Pair>[] table;
	
	private int size;
	
	
	
	public HashtableMap(int capacity) {
		this.table = (LinkedList<Pair>[]) new LinkedList[capacity];
	    this.size = 0; // initially empty
	}
	
	public HashtableMap() {
		this(64);
	}
	/**
     * Adds a new key,value pair/mapping to this collection.It is ok that the value is null.
     * @param key the key of the key,value pair
     * @param value the value that key maps to
     * @throws IllegalArgumentException if key already maps to a value
     * @throws NullPointerException if key is null
     */
	@Override
	public void put(KeyType key, ValueType value) throws IllegalArgumentException {
		//if the key is null we throw an IllegalArgumentException
		if(key == null) {
			throw new IllegalArgumentException("key cannot be null");
		}
		//if the key is already in we throw an IllegalArgumentException
		if(containsKey(key)) {
			throw new IllegalArgumentException("key is already in the table");
		}
		//if the size divided by length is greater than 80% we rehash
		if ((double) size / table.length >= 0.8) {
			rehash();
		}
		//here we calculate the index on the table we want a new linked list in
		int index = Math.abs(key.hashCode()) % table.length;
		if(table[index] == null) {
			this.table[index] = new LinkedList<>();
		}
		//we then add the key value pair in that index
		table[index].add(new Pair(key, value));
		//we increase the size by 1
		size++;
	}
	/**
     * Checks whether a key maps to a value in this collection.
     * @param key the key to check
     * @return true if the key maps to a value, and false is the
     *         key doesn't map to a value
     */
	@Override
	public boolean containsKey(KeyType key) {
		//the hash code method gives the same hashcode as the integer if key is an integer
		int index = Math.abs(key.hashCode()) % table.length;
		if(table[index] == null) {
			return false;
		}
		//we go to the specific slot at the table loop through
		//and if the key is there we return true
		for(int i = 0; i < table[index].size();i++) {
			if(table[index].get(i).key.equals(key)) {
				return true;
			}
		}
		//if its not in we return false
		return false;
	}
	/**
     * Retrieves the specific value that a key maps to.
     * @param key the key to look up
     * @return the value that key maps to
     * @throws NoSuchElementException when key is not stored in this
     *         collection
     */
	@Override
	public ValueType get(KeyType key) throws NoSuchElementException {
		//we calculate the index of the key
		int index = Math.abs(key.hashCode()) % table.length;
		//if null we throw an exception
		if(table[index] == null) {
			throw new NoSuchElementException("index is null");
		}
		//we loop through the slot and if we find the key
		//we return it
		for(int i = 0; i < table[index].size(); i++) {
			if(table[index].get(i).key.equals(key)) {
				return table[index].get(i).value;
			}
		}
		//if we never find it we throw an exception
		throw new NoSuchElementException("key is not in table");
		
	}
	/**
     * Remove the mapping for a key from this collection.
     * @param key the key whose mapping to remove
     * @return the value that the removed key mapped to
     * @throws NoSuchElementException when key is not stored in this
     *         collection
     */
	@Override
	public ValueType remove(KeyType key) throws NoSuchElementException {
		//we find the index of the key
		int index = Math.abs(key.hashCode()) % table.length;
		//if it is null we throw an exception
		if(table[index] == null) {
			throw new NoSuchElementException("index is null");
		}
		//we than loop through the table
		for(int i = 0; i < table[index].size(); i++) {
			//if we find the key at that index we then remove it 
			if(table[index].get(i).key.equals(key)) {
				ValueType value = table[index].get(i).value;
				table[index].remove(i);
				//we reduce the size by 1 after removing
				size--;
				//we then return the value
				return value;
			}
		}
		//if the key is never found we throw an exception
		throw new NoSuchElementException("key not found in table");
	}
	/**
     * Removes all key,value pairs from this collection.
     */
	@Override
	public void clear() {
		//we loop through every slot in the table
		for (int i = 0; i < table.length; i++) {
			//if it is not already null we clear the slot
	        if (table[i] != null) {
	            table[i].clear(); 
	        }
	    }
		//we set the size to zero
	    size = 0;
	}
	/**
     * Retrieves the number of keys stored in this collection.
     * @return the number of keys stored in this collection
     */
	@Override
	public int getSize() {
		//we return the size
		return size;
	}
	/**
     * Retrieves this collection's capacity.
     * @return the size of te underlying array for this collection
     */
	@Override
	public int getCapacity() {
		//we return the table length
		return this.table.length;
	}
	//this is our protected rehash function that doubles the size of the table
	protected void rehash() {
		//we store the previous table in prevTable
		LinkedList<Pair>[] prevTable = this.table;
		//then we set the table to a new table with twice the length
		table = (LinkedList<Pair>[]) new LinkedList[2 * prevTable.length];
		//we then set the size to zero
		size = 0;
		//then we loop through and make sure that are previous key
		//value pairs are added in
		for(LinkedList<Pair> current: prevTable) {
			if(current != null) {
				for(Pair pair: current) {
					this.put(pair.key, pair.value);
				}
			}
		}
	}
	
	//here we make sure that the put and get methods function properly
	@Test
	public void testPutAndGet() {
		//we make an instance of a map
	    HashtableMap<String, Integer> map = new HashtableMap<>();
	    //we insert a key value pair with the put method
	    map.put("apple", 1);
	    //we then make sure the get method returns the correct value
	    assertEquals(1, map.get("apple"));
	}
	//here we make sure that the map contains a key
	@Test
	public void testContainsKey() {
		//we make an instance of a map
	    HashtableMap<String, String> map = new HashtableMap<>();
	    //we insert a key value pair with the put method
	    map.put("key1", "value1");
	    //we then make sure it contains what its supposed to
	    assertTrue(map.containsKey("key1"));
	    //we then make sure it does not contain what its not supposed to
	    assertFalse(map.containsKey("key2"));
	}
	//here we make sure a duplicate key is not allowed in
	@Test
	public void testDuplicateKeyThrowsException() {
		//we make an instance of a map
	    HashtableMap<Integer, String> map = new HashtableMap<>();
	    //we then insert a key value pair
	    map.put(42, "first");
	    //we assert an exception is thrown when the same one is added
	    assertThrows(IllegalArgumentException.class, () -> map.put(42, "second"));
	}
	//here we make sure the key is correctly removed
	@Test
	public void testRemoveKey() {
	    HashtableMap<String, String> map = new HashtableMap<>();
	    //we insert a key value pair with the put method
	    map.put("delete", "me");
	    //here we have our assert statement making sure the key we delete returns the right value
	    assertEquals("me", map.remove("delete"));
	    //then we make sure the key is no longer in
	    assertFalse(map.containsKey("delete"));
	    //then we make sure the size is properly updated
	    assertEquals(0, map.getSize());
	}
	//here we make sure that the table rehashes when expected
	@Test
	public void testRehashing() {
	    HashtableMap<Integer, String> map = new HashtableMap<>(2);
	    //we insert three key value pairs with the put method
	    map.put(1, "a");
	    map.put(2, "b");
	    map.put(3, "c");
	    //we then make sure the proper values are returned
	    assertEquals("a", map.get(1));
	    assertEquals("b", map.get(2));
	    assertEquals("c", map.get(3));
	    //then we make sure that the capacity grew
	    assertTrue(map.getCapacity() >= 4); 
	}
	//here we make sure the values are in the correct index
	@Test
	public void testIndexing() {
		//we make an instance of a map
	    HashtableMap<Integer, String> map = new HashtableMap<>(10); 
	    //we insert our key value pairs
	    map.put(21, "a"); 
	    map.put(32, "b"); 
	    map.put(43, "c"); 
	    //here are our assert statements asserting that the values and
	    //keys are in the proper index
	    assertEquals(21, map.table[1].get(0).key);
	    assertEquals("a", map.table[1].get(0).value);
	    assertEquals(32, map.table[2].get(0).key);
	    assertEquals("b", map.table[2].get(0).value);
	    assertEquals(43, map.table[3].get(0).key);
	    assertEquals("c", map.table[3].get(0).value);
	}



}
