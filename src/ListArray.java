
import java.util.Arrays;
import java.util.EmptyStackException;

public class ListArray<i> {
    private static final int ArraySize = 2;
    private int index;
    private i[] array;

    ListArray() {
        this(ArraySize);
    }
    ListArray(int Size) {
        index = 0;
        array = (i[]) (new Object[Size]);
    }

    public int size() {
        return index;
    }


    public void pushElement(i item) {
        if (size() == array.length)
            Expand();
        array[index] = item;
        index++;
    }


    public i PopElement() {
        if (CheckEmpty())
            throw new EmptyStackException();
        else {
            index--;
            i Result = array[index];
            array[index] = null;
            return Result;
        }
    }

    public i PeekElement(){
        if (CheckEmpty())
            throw new EmptyStackException();
        else
            return array[index-1];
    }


    public boolean CheckEmpty(){
        return index ==0;
    }


    public void Expand(){
        array = Arrays.copyOf(array,array.length*2);
    }

    public void displayElements(){
        if (CheckEmpty())
            throw new EmptyStackException();
        else
            System.out.println("Elements of an array: ");
        for (int i = 0; i<index;i++)
            System.out.println(array[i] + "  ");
    }
}