package factorypattern;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class factoryclass {
    private static final Map<String, Supplier<FactroyInter>> fact=new HashMap<>();
    static {
        fact.put("car",car::new);
        fact.put("bike",bike::new);
    }

    public static FactroyInter register(String type){
        Supplier<FactroyInter> f=fact.get(type);
        if(f!=null){
            return f.get();
        }
        throw new IllegalArgumentException("invalid service type");
    }

}
