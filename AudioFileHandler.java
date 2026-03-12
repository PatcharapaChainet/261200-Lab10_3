public class AudioFileHandler implements Handler {
    private Handler nextHandler;
    private String handlerName = "AudioFileHandler";

    @Override
    public void setNext(Handler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void process(File file) {
        if ("audio".equalsIgnoreCase(file.getType())) {
            System.out.println(handlerName + " successfully processed: " + file.getName());
        } else if (nextHandler != null) {
            System.out.println(handlerName + " forwarding request...");
            nextHandler.process(file);
        } else {
            System.out.println("End of chain reached. Unsupported file: " + file.getName());
        }
    }
}