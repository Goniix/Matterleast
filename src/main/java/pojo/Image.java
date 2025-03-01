package pojo;

public class Image {
    private byte[] data;
    private String contentType;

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

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
}