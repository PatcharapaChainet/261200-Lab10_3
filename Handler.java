public interface Handler {

    void setNext(Handler handler);

    void process(File file);
}