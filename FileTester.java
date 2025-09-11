public class FileTester {
    public static void main(String[] args) {

        MyFileWriter.hiddenFileCreator("password!");

        MyFileWriter.fileInHidden("regularFile.txt", "data", ".classified");
    }
} 
