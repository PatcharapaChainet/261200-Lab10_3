public class Main {
    public static void main(String[] args) {

        // 1. สร้าง Instance ของ Handlers
        Handler textHandler = new TextFileHandler();
        Handler docHandler = new DocumentFileHandler();
        Handler imageHandler = new ImageFileHandler();
        Handler audioHandler = new AudioFileHandler();

        // 2. ตั้งค่า Chain of Responsibility (ลำดับ: Text, Document, Image)
        textHandler.setNext(docHandler);
        docHandler.setNext(imageHandler);
        imageHandler.setNext(audioHandler);

        // 3. สร้างไฟล์จำลองเพื่อใช้ทดสอบ
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

        // 4. ทดสอบประมวลผลไฟล์
        System.out.println("--- Processing text file ---");
        textHandler.process(textFile);

        System.out.println("\n--- Processing document file ---");
        textHandler.process(docFile);

        System.out.println("\n--- Processing image file ---");
        textHandler.process(imageFile);

        System.out.println("\n--- Processing audio file ---");
        textHandler.process(audioFile);
    }
}