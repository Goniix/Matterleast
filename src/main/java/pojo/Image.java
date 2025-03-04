package pojo;

public class Image {
    private byte[] data;

    public Image() {
    }

    public Image(byte[] data) {
        this.data = data;
    }

    // Getters and setters
    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

}