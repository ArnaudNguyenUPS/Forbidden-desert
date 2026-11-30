public class Couple<T1,T2> {
    private T1 obj1;
    private T2 obj2;

    public Couple(T1 obj1, T2 obj2){
        this.obj1 = obj1;
        this.obj2 = obj2;
    }

    public T1 get_obj1(){ return this.obj1;}
    public T2 get_obj2(){ return this.obj2;}
}
