package proxypattern;

public class proxy implements image{
    private String filename;
    private RealImage realImage;
    public proxy(String filename){
        this.filename=filename;

    }

    @Override
    public void display() {
        if(realImage==null){
            realImage=new RealImage(filename);
            System.out.println("new");
        }

        System.out.println("not new");
        realImage.display();
    }
}
