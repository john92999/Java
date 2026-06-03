class ParentUC {}
class ChildUC extends ParentUC {}

public class twentyeight_upcasting_downcasting {
    public static void main(String[] args){
        ParentUC p = new ChildUC(); // upcasting
        ChildUC c = (ChildUC)p;     // downcasting
    }
}
