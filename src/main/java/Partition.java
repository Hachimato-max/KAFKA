import java.util.ArrayList;

public class Partition{
    private:
        ArrayList<String> messages = new ArrayList<>();

    public long getLogEndOffset(){
        return Partition.messages.size();
    }

    public long append(String message){
        long offset = getLogEndOffset(Partition.messages);
        Partition.messages.add(message);
        return offset;
    }

    public static void main(String[] args) {
        Partition partition = new Partition();
        System.out.println(partition.getLogEndOffset())
    }
}