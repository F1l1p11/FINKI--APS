@SuppressWarnings("unchecked")

public class Array<E> {
    private E[] data;
    private int size;

    public Array(int capacity) {
        this.data = (E[]) new Object[capacity];
        this.size = 0;
    }

    //insert element in the last position of the array
    public void insertLast(E o) {
        if (size + 1 > data.length) {
            this.resize();
        }
        this.data[size++] = o;
    }

    //insert element in any position that is within range
    public void insert(int position, E o) {
        if (position > 0 && position <= size) {
            if (size + 1 > data.length) {
                this.resize();
            }
            for (int i = size; i > position; i--) {
                this.data[i] = this.data[i - 1];
            }
            this.data[position] = o;
            size++;
        } else {
            System.out.println("Ne moze da se vmetne element na taja pozicija");
        }
    }

    //change the value of a element of the array
    public void set(int position, E o) {
        if (position > 0 && position < size) {
            data[position] = o;
        } else {
            System.out.println("Ne moze da se vmetne element na taja pozicija");
        }
    }

    //return the element in that position
    public E get(int position) {
        if (position >= 0 && position < size) {
            return this.data[position];
        } else {
            System.out.println("Ne e validna dadenata pozicija");
            return null;
        }
    }

    //find if there is such element in the array
    public int find(E o) {
        for (int i = 0; i < size; i++) {
            if (o.equals(this.data[i])) {
                return i;
            }
        }
        return -1;
    }

    //return the size of the array
    public int getSize() {
        return size;
    }

    //delete the element in some position
    public void delete(int position) {
        if (position >= 0 && position < size) {
            for (int i = position; i < size - 1; i++) {
                this.data[i] = this.data[i + 1];
            }
            data[size - 1] = null;
            size--;
        }
    }

    //double the size of the array
    public void resize() {
        E[] newData = (E[]) new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        this.data = newData;
    }

    //override method for printing
    @Override
    public String toString() {
        String ret = new String();
        if(size>0) {
            ret = "{";
            ret += data[0];
            for(int i=1;i<size;i++) {
                ret += "," + data[i];
            }
            ret+="}";
            return ret;
        }
        else {
            ret = "Prazna niza!";
        }
        return ret;
    }

    public void print ()
    {
        if (size != 0)
        {
            System.out.print("{");
            for (int i = 0; i < size; i++) {
                if (i != size - 1)
                {
                    System.out.print(data[i] + ",");
                }
                else {
                    System.out.print(data[i]);
                }
            }
            System.out.println("}");
        }
        else {
            System.out.println("Prazna niza!");
        }
    }
}