package singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class genericsingleton<T> {
    private static final Map<Class<?>,genericsingleton<?>> instances=new ConcurrentHashMap<>();
    private static final genericsingleton<?> instances1=null;
    private T db;
    private T apikey;
    private genericsingleton(Class<T> type){
        if (type==String.class){
            db= type.cast("url:jdbcohgsfsijdsj");
            apikey= type.cast("1243454565655");
        }
    }
    public static <T> genericsingleton<T> getInstance(Class<T> type){
        return (genericsingleton<T>) instances.computeIfAbsent(type,key-> new genericsingleton<>(type));
    }
    public T getDatabase() {
        return db;
    }

    public T getApiKey() {
        return apikey;
    }


}
