package singleton;

public class singleton {
    private  static singleton instance;
    private String database;
    private String apikey;
    private singleton(){
        database="url:jdbcohgsfsijdsj";
        apikey="1243454565655";
    }
    public  static singleton  getInstance(){
        if(instance==null){
            instance=new singleton();
        }
        return instance;
    }
    public String getDatabase(){
        System.out.println(database);
        return database;
    }

}
