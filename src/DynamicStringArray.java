public interface DynamicStringArray {
    public int size();
    public boolean isEmpty();
    public void add(String value);
    public void add(int index, String value);
    public String get(int index);
    public String set(int index, String value);
    public String remove(int index);
    public boolean remove(String value);
    public void clear();
    public int indexOf(String value);
}
