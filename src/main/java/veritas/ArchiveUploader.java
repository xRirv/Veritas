package veritas;
import java.util.List;
import java.io.*;
import java.nio.*;
import java.nio.file.Path;
public class ArchiveUploader{
    public static String upload(Path pdf, Book book, String id) throws IOException{
        return "https://archive.org/download/" + id + "/" + pdf.getFileName();
    }
}