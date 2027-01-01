package Unit7;
class Box<T>{
    private T item;
    public void put (T item){this.item=item;}
    public T get(){return item;}
}
public class GenericDemo {
    static<E>void printArray(E[] arr){
        for (E e : arr) System.out.print(e+ " ");
        System.out.println();
    }

    static void main(String[] args) {
        Box<String>box=new Box<>();
        System.out.println("Suraj Gupta");
        box.put("hello generic");
        System.out.println(box.get());

        Integer[]nums={1,2,3,4};
        String[]strs={"A","B","C"};
        printArray(nums);
        printArray(strs);

    }
}
