import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class MessageCodec {
    public static byte[] encode(String message){
        byte[] data = message.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buffer = ByteBuffer.allocate(4 + data.length);
        buffer.putInt(data.length);
        buffer.put(data);
        return buffer.array();
    }

    public static void main(String[] args){
        System.out.println(Arrays.toString(MessageCodec.encode("A")));
        System.out.println(Arrays.toString(MessageCodec.encode("ABC")));
        System.out.println(Arrays.toString(MessageCodec.encode("Apple")));
        System.out.println(Arrays.toString(MessageCodec.encode("你好")));
        System.out.println(Arrays.toString(MessageCodec.encode("Hello\\nWorld")));
        System.out.println(Arrays.toString(MessageCodec.encode("")));
        System.out.println(Arrays.toString(MessageCodec.encode("\uD83D\uDE80")));
    }
}
