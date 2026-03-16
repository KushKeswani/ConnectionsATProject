package Sets.LAB;

import java.util.ArrayList;

public class MySet<T>
{
	private ArrayList<T> data;

	public MySet()
	{
		data = new ArrayList<>();
	}

	public MySet(MySet<T> other)
	{
		data = new ArrayList<>();
		for (int i = 0; i < other.size(); i++)
			data.add(other.get(i));
	}

	public boolean add(T item)
	{
		if (contains(item))
			return false;
		data.add(item);
		return true;
	}

	public boolean contains(Object item)
	{
		return data.contains(item);
	}

	public void addAll(MySet<T> other)
	{
		for (int i = 0; i < other.size(); i++)
			add(other.get(i));
	}

	public void removeAll(MySet<T> other)
	{
		for (int i = 0; i < other.size(); i++)
			data.remove(other.get(i));
	}

	public void retainAll(MySet<T> other)
	{
		ArrayList<T> toRemove = new ArrayList<>();
		for (int i = 0; i < data.size(); i++)
		{
			if (!other.contains(data.get(i)))
				toRemove.add(data.get(i));
		}
		data.removeAll(toRemove);
	}

	public int size()
	{
		return data.size();
	}

	public T get(int index)
	{
		return data.get(index);
	}

	public void clear()
	{
		data.clear();
	}

	public String toString()
	{
		return data.toString();
	}
}
