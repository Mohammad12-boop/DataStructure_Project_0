package project0;


public class MyList <T extends Comparable<T>> implements Listable<T> {
	
	T[] list;
	int count=0;
	
	public MyList(int size) {
		
		list=(T[]) new Comparable[size];
	}

	@Override
	public boolean isEmpty() {
		
		return count==0;
	}

	@Override
	public void add(T data) {
		
		if (count==list.length) {
			
			resize();
			list[count++]=data;
		}else {
			
			list[count]=data;
			count++;
		}
		
	}

	@Override
	public boolean delete(T data) {
		
		int index =find(data);
		
		if(index==-1) {
			
			System.out.println("Error: the data not exist to delete");
			return false;
		}
		
		list[index]=null;
		for (int i=index+1;i<count;i++) {
			
			list[i-1]=list[i];
			
		}
		
		count--;
		return true;
	}

	@Override
	public boolean delete(int index) {
		
		if(index==-1) {
			
			System.out.println("Error: the data not exist to delete");
			return false;
		}
		
		list[index]=null;
		for (int i=index+1;i<count;i++) {
			
			list[i-1]=list[i];
			
		}
		
		count--;
		return true;
	}

	@Override
	public int find(T data) {
		
		for (int i=0;i<count;i++) {
			
			if(list[i].compareTo(data)==0) {
				
				return i;
			}
		}
		
		return -1;
	}

	@Override
	public T get(int index) {
		
		if (index > count && index<0) {
			
			System.out.println("Error: not exist");
			return null;
		}
		
		return list[index];
	}

	@Override
	public void traverse() {
		
		System.out.println("Index\t\t\tData");
		System.out.println("=======================================================");
		for (int i=0;i<count;i++) {
			
			System.out.println(i+ "\t" +list[i]);
		}
	}

	@Override
	public void clear() {
		
		count=0;
	}

	public void resize() {
		
		T[] newList=(T[]) new Comparable[list.length*2];
		System.arraycopy(list, 0, newList, 0, list.length);
		list=newList;
	}
	
	@Override
	public int compareTo(T o) {
		
		// TODO Auto-generated method stub
		return 0;
	}

}
