import java.util.ArrayList;

public class Partition{
    private ArrayList<String> messages = new ArrayList<>();

    public long getLogEndOffset(){
        return messages.size();
    }

    public long append(String message){
        long offset = getLogEndOffset();
        messages.add(message);
        return offset;
    }

    public String read(long offset){
        if (offset < 0 || offset >= getLogEndOffset()){
            return null;
        }
        return messages.get((int) offset);
    }

    public static void main(String[] args) {
        Partition partition = new Partition();
        System.out.println(partition.getLogEndOffset());
        System.out.println(partition.append("Apple"));
        System.out.println(partition.append("Banana"));
        System.out.println(partition.append("Orange"));
        System.out.println(partition.getLogEndOffset());
        System.out.println(partition.append("Watermelon"));
        System.out.println(partition.getLogEndOffset());
        System.out.println(partition.read(0));
        System.out.println(partition.read(1));
        System.out.println(partition.read(1));
        System.out.println(partition.read(3));
        System.out.println(partition.read(4));
        System.out.println(partition.read(-1));
        System.out.println(partition.read(4294967296L));
        System.out.println(partition.getLogEndOffset());
    }
}