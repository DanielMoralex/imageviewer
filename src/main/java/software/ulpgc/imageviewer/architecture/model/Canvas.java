package software.ulpgc.imageviewer.architecture.model;

public record Canvas(int width, int height){
    public static Canvas ofSize(int width, int height){
        return new Canvas(width, height);
    }


}
