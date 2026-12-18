package Tema5;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListEspecial<E> extends ArrayList<E> {
    
	/**
	 * 
	 */
	private static final long serialVersionUID = 5884462423681604084L;

	public int indexOf(int pos,Object o) {
		return -1;
	}
	
	public boolean removeAll(Object o) {
		return false;
	}
	
	
	public ArrayListEspecial() {
		// TODO Auto-generated constructor stub
	}

	public ArrayListEspecial(int initialCapacity) {
		super(initialCapacity);
		// TODO Auto-generated constructor stub
	}

	public ArrayListEspecial(Collection c) {
		super(c);
		// TODO Auto-generated constructor stub
	}

}
