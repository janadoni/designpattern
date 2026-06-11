package proxypattern;

public class RealImage implements image{
    private String filename;
    public RealImage(String filename){
        this.filename=filename;

    }

    private void loadImage() {
        System.out.println("image loading "+filename);
    }


    @Override
    public void display() {
        loadImage();
    }
}
