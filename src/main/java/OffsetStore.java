import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;

public class OffsetStore {
    private Path path;

    public OffsetStore(String filename){
        path = Path.of(filename);
    }

    public void save(long offset) throws IOException{
        String content = String.valueOf(offset);
        Files.writeString(path, content);
    }

    public long load() throws IOException{
        if(! Files.exists(path)){
            return 0;
        }
        String content = Files.readString(path);
        // trim()去除字符串首尾的空白字符
        // Long.parseLong()将字符串解析为long类型的整数
        return Long.parseLong(content.trim());
    }

    public static void main(String[] args) throws IOException {
        OffsetStore offsetStore = new OffsetStore("consumerA.offset");
        System.out.println(offsetStore.load());
        offsetStore.save(5);
        System.out.println(offsetStore.load());
    }
}
