public class DynamicStringArrayImpl implements DynamicStringArray{
    private static final int INITIAL_CAPACITY = 10;
    private String[] data;
    private int size;

    public DynamicStringArrayImpl(){
        this.data = new String[INITIAL_CAPACITY];
        this.size = 0;
    }

    public DynamicStringArrayImpl(int capacity){
        this.data = new String[capacity];
        this.size = 0;
    }

    public void ensureCapacity(int minCapacity){
        if(minCapacity > data.length){
            String[] newArr = new String[minCapacity];
            System.arraycopy(data,0,newArr,0,size);
            data = newArr;
        }
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public void add(String value){
        if (value == null) {
            throw new IllegalArgumentException("Null запрещён как значение!");
        }
        if(size<data.length){
            data[size]=value;
            size++;
        }else{
            ensureCapacity(data.length*2);
            data[size]=value;
            size++;
        }
    }

    public void add(int index, String value){
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Недопустимый индекс: " + index);
        }
        if (value == null) {
            throw new IllegalArgumentException("Null запрещён как значение!");
        }
        if(size == data.length){
            ensureCapacity(data.length * 2);
        }
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = value;
        size++;
    }
    public String get(int index){
        if(index>=0 && index<size){
            return data[index];
        }else{
            throw new  IndexOutOfBoundsException("Недопустимый индекс: " + index);
        }
    }
    public String set(int index, String value){
        if(index>=0 && index<size){
            String oldValue = data[index];
            data[index]=value;
            return oldValue;
        }else{
            throw new  IndexOutOfBoundsException("Недопустимый индекс: " + index);
        }
    }
    public String remove(int index){
        if(index>=0 && index<size){
            String oldValue = data[index];
            System.arraycopy(data, index+1, data, index, size - index - 1);
            data[size-1]=null;
            size--;
            return oldValue;
        }else{
            throw new  IndexOutOfBoundsException("Недопустимый индекс: " + index);
        }
    }
    public boolean remove(String value){
        if (value == null) {
            throw new IllegalArgumentException("Null запрещён как значение!");
        }
        for (int i = 0; i < size; i++) {
            if (value.equals(data[i])) {
                remove(i);
                return true;
            }
        }
        return false;
    }
    public void clear(){
        data = new String[INITIAL_CAPACITY];
        size = 0;
    }
    public int indexOf(String value){
        if (value == null) {
            throw new IllegalArgumentException("Null запрещён как значение!");
        }
        for (int i = 0; i < size; i++) {
            if (value.equals(data[i])) {
                return i;
            }
        }
        return -1;
    }
}

