package zad9;

public class RPG extends Game{
    @Override
    public void start(){
        System.out.println("RPG Game Started");
    }

//    @Override
//    public void initialize(){
//        System.out.println("RPG Game initialized");
//    }
    // 'initialize()' cannot override 'initialize()' in 'zad9.Game'; overridden method is final
}
